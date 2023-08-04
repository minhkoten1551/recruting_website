package com.internship.jobportal.service.impl;

import com.internship.jobportal.dto.template.ResponseTemplate;
import com.internship.jobportal.dto.report.ReportDto;
import com.internship.jobportal.model.contanst.ApplicationStatus;
import com.internship.jobportal.model.cv.Application;
import com.internship.jobportal.model.post.JobPost;
import com.internship.jobportal.repository.ApplicationRepository;
import com.internship.jobportal.repository.JobPostRepository;
import com.internship.jobportal.service.ReportService;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

	private final ApplicationRepository applicationRepository;
	private final JobPostRepository jobPostRepository;

	public ResponseTemplate<ReportDto> generateOverviewReport() {
		ReportDto reportDto = new ReportDto();

		Map<String, Map<ApplicationStatus, Integer>> dayOfWeekApplicationStatusChart = calculateApplicationStatusForLast7Days();
		reportDto.setApplicationStatusInLast7DaysChart(dayOfWeekApplicationStatusChart);

		Map<String, Map<ApplicationStatus, Integer>> jobPostStatusChart = calculateApplicationStatusForJobPost();
		reportDto.setJobPostStatusChart(jobPostStatusChart);

		Map<String, Integer> hourlyApplicationChart = calculateHourlyApplicationChart();
		reportDto.setHourlyApplicationChart(hourlyApplicationChart);

		Map<String, Map<ApplicationStatus, Integer>> monthlyApplicationStatusChart = calculateMonthlyApplicationStatusChart();
		reportDto.setMonthlyApplicationStatusChart(monthlyApplicationStatusChart);

		return ResponseTemplate.<ReportDto>builder()
			.code(HttpStatus.OK.value())
			.messages("Report generated successfully")
			.data(reportDto)
			.build();
	}

	/**
	 * This method is used to populate the data for the application status for the last 7 days
	 *
	 * @return A map with the key as the day name and the value as the status map
	 * Example: {'02/02/2021': {APPLIED: 10, REJECTED: 5, ...}, ...
	 */
	private Map<String, Map<ApplicationStatus, Integer>> calculateApplicationStatusForLast7Days() {
		Map<String, Map<ApplicationStatus, Integer>> applicationStatistic = new LinkedHashMap<>();
		List<Application> allApplications = applicationRepository.findAll();

		// Get the date of the last 7 days
		LocalDateTime currentDateTime = LocalDateTime.now();
		LocalDateTime startDate = currentDateTime.minusDays(6);

		DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		List<String> dayNames = new ArrayList<>();
		for (int i = 0; i < 7; i++) {
			String formattedDate = startDate.plusDays(i).format(dateFormatter);
			dayNames.add(formattedDate);
		}

		// Set all days with empty status map
		for (String dayName : dayNames) {
			applicationStatistic.put(dayName, createEmptyStatusMap());
		}

		// Populate the status count for each day
		for (Application application : allApplications) {
			LocalDateTime createdAt = application.getCreatedAt();
			if (createdAt.isAfter(startDate.minusDays(1))) {
				String formattedDate = createdAt.format(dateFormatter);
				Map<ApplicationStatus, Integer> statusMap = applicationStatistic.get(formattedDate);
				statusMap.put(application.getStatus(),
					statusMap.getOrDefault(application.getStatus(), 0) + 1);
			}
		}

		return applicationStatistic;
	}

	/**
	 * This method is used to populate the data for the application status for the last 30 days
	 *
	 * @return A map with the key as the job post title and the value as the status map
	 * Example:{Job post title: {APPLIED: 10, REJECTED: 5, ...}, ...}
	 */
	private Map<String, Map<ApplicationStatus, Integer>> calculateApplicationStatusForJobPost() {
		Map<String, Map<ApplicationStatus, Integer>> jobPostStatistic = new HashMap<>();
		List<Application> allApplications = applicationRepository.findAll();

		List<JobPost> allJobPosts = jobPostRepository.findAll();
		for (JobPost jobPost : allJobPosts) {
			String jobPostTitle = jobPost.getJobTitle();
			jobPostStatistic.put(jobPostTitle, createEmptyStatusMap());
		}

		// Populate the status count for each job post
		for (Application application : allApplications) {
			String jobPostTitle = application.getJobPost().getJobTitle();
			Map<ApplicationStatus, Integer> statusMap = jobPostStatistic.get(jobPostTitle);
			statusMap.put(application.getStatus(),
				statusMap.getOrDefault(application.getStatus(), 0) + 1);
		}

		return jobPostStatistic;
	}

	/**
	 * This method is used to populate the data for the hourly new applications for today
	 *
	 * @return A map with the key as the hour and the value as the number of applications.
	 * Example:{00:00: 10, 01:00: 5,...}
	 */
	private Map<String, Integer> calculateHourlyApplicationChart() {
		Map<String, Integer> newApplication = new LinkedHashMap<>();
		for (int i = 0; i < 24; i++) {
			newApplication.put(String.format("%02d:00", i), 0);
		}

		List<Application> applicationsToday = applicationRepository.findAllByCreatedAtIsAfter(
			LocalDateTime.now().withHour(0).withMinute(0).withSecond(0));
		for (Application application : applicationsToday) {
			int hour = application.getCreatedAt().getHour();
			newApplication.put(String.format("%02d:00", hour),
				newApplication.get(String.format("%02d:00", hour)) + 1);
		}

		return newApplication;
	}

	/**
	 * This method is used to populate the data for the monthly application status chart
	 *
	 * @return A map with the key as the month name and the value as the status map.
	 * Example:{lastMonth: {NEW: 10, REJECTED: 5,...}, currentMonth: {NEW: 10, REJECTED: 5,...}}
	 */
	private Map<String, Map<ApplicationStatus, Integer>> calculateMonthlyApplicationStatusChart() {
		Map<String, Map<ApplicationStatus, Integer>> monthlyApplicationStatusChart = new HashMap<>();
		LocalDate currentDate = LocalDate.now();
		LocalDate lastMonthDate = currentDate.minusMonths(1);

		Map<ApplicationStatus, Integer> lastMonthStats = calculateApplicationStatusForMonth(
			lastMonthDate);
		Map<ApplicationStatus, Integer> currentMonthStats = calculateApplicationStatusForMonth(
			currentDate);

		monthlyApplicationStatusChart.put("lastMonth", lastMonthStats);
		monthlyApplicationStatusChart.put("currentMonth", currentMonthStats);

		return monthlyApplicationStatusChart;
	}

	/**
	 * This method is used to calculate the application status for a given month
	 *
	 * @param monthDate The date of the month to calculate the application status
	 * @return A map with the status as the key and the count as the value
	 * Example: {NEW: 10, REJECTED: 5, ...}
	 */
	private Map<ApplicationStatus, Integer> calculateApplicationStatusForMonth(
		LocalDate monthDate) {
		LocalDateTime startOfMonth = monthDate.with(TemporalAdjusters.firstDayOfMonth())
			.atTime(0, 0, 0);
		LocalDateTime endOfMonth = monthDate.with(TemporalAdjusters.lastDayOfMonth())
			.atTime(23, 59, 59);

		Map<ApplicationStatus, Integer> stats = new HashMap<>();
		for (ApplicationStatus status : ApplicationStatus.values()) {
			int count = applicationRepository.countByCreatedAtBetweenAndStatus(startOfMonth,
				endOfMonth, status);
			stats.put(status, count);
		}

		return stats;
	}

	// Create an empty status map with all status with 0 count
	private Map<ApplicationStatus, Integer> createEmptyStatusMap() {
		Map<ApplicationStatus, Integer> statusMap = new HashMap<>();
		for (ApplicationStatus status : ApplicationStatus.values()) {
			statusMap.put(status, 0);
		}
		return statusMap;
	}
}
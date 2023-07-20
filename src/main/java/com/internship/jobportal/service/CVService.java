//package com.internship.jobportal.service;
//
//import com.internship.jobportal.dto.CVDto;
//import com.internship.jobportal.exception.ResourceNotFoundException;
//import com.internship.jobportal.mapper.CVMapper;
//import com.internship.jobportal.model.cv.CV;
//import com.internship.jobportal.repository.CVRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class CVService {
//    private final CVRepository cvRepository;
//    private final CVMapper cvMapper;
//
//    public CV createCV(CV cv) {
//        return cvRepository.save(cv);
//    }
//
////    public CV getCVById(Long id) {
////        Optional<CV> optionalCV = cvRepository.findById(id);
////        return optionalCV.orElseThrow(() -> new NoSuchElementException("CV not found with id: " + id));
////    }
//    public CVDto getCVById(Long cvId) {
//        CV cv = cvRepository.findById(cvId)
//            .orElseThrow(() -> new ResourceNotFoundException(
//                "CV not found with id: %s".formatted(cvId)
//            ));
//        return cvMapper.INSTANCE.toDto(cv);
//    }
//}
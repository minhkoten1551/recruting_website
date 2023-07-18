package com.internship.jobportal.service.impl;

import com.internship.jobportal.model.User;
import com.internship.jobportal.model.meeting.Meeting;
import com.internship.jobportal.model.meeting.UserMeeting;
import com.internship.jobportal.model.meeting.UserMeetingKey;
import com.internship.jobportal.repository.MeetingRepository;
import com.internship.jobportal.repository.UserMeetingRepository;
import com.internship.jobportal.repository.auth.UserRepository;
import com.internship.jobportal.service.MeetingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@RequiredArgsConstructor
@Service
public class MeetingServiceImpl implements MeetingService {
    private final UserRepository userRepository;
    private final UserMeetingRepository userMeetingRepository;
    private final MeetingRepository meetingRepository;
    @Override
    public List<Meeting> getMeetings(String aUsername, int aMeetingStatus){
        List<User> users = userRepository.findAllByUsername(aUsername);
        User relevantUser = users.get(0);
        List<Meeting> res = new ArrayList<>();
        List<UserMeeting> pendingUserMeetings = userMeetingRepository.findByMeetingStatus(aMeetingStatus);

        for(UserMeeting oneUserMeeting : pendingUserMeetings){
            UserMeetingKey key = oneUserMeeting.getId();
            if(key.getUserId() == relevantUser.getId())
                res.add(meetingRepository.findById(key.getMeetingId()).get());
        }
        return res;
    }
    @Override
    public void saveNewUserMeeting(Meeting meetingRaw, Meeting meetingInDatabase){
        List<UserMeeting> userMeetingStatus = meetingRaw.getUserMeetingStatus();
        for(UserMeeting oneUserMeeting : userMeetingStatus){
            User user = oneUserMeeting.getUser();
            UserMeetingKey key = new UserMeetingKey(user.getId(), meetingInDatabase.getId());
            //If meeting has at least one attendee, the meeting's status for that attendee should be set to invited
            UserMeeting toSave = new UserMeeting(key, user, meetingInDatabase, UserMeeting.STATUS_INVITED);
            userMeetingRepository.save(toSave);
        }
    }

    @Override
    public List<String> getUsernamesForGivenMeetingStatus(long meetingId, int meetingStatus){
        ArrayList<String> res = new ArrayList<>();
        Meeting relevantMeeting = meetingRepository.findById( meetingId ).get();

        List<UserMeeting> relevantUserMeetings = this.userMeetingRepository.findByMeeting( relevantMeeting );

        for( UserMeeting userMeeting: relevantUserMeetings ) {
            if( userMeeting.getMeetingStatus() == meetingStatus ) {
                User relevantUser = userMeeting.getUser();
                res.add( relevantUser.getUsername() );
            }
        }
        return res;
    }
}

package com.intership.jobportal.controller;


import com.intership.jobportal.model.Meeting;
import com.intership.jobportal.model.User;
import com.intership.jobportal.model.UserMeeting;
import com.intership.jobportal.model.UserMeetingKey;
import com.intership.jobportal.repository.MeetingRepository;
import com.intership.jobportal.repository.UserMeetingRepository;
import com.intership.jobportal.repository.UserRepository;
import org.apache.http.protocol.ResponseDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3306")
public class MeetingController {
    @Autowired
    private MeetingRepository meetingRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMeetingRepository userMeetingRepository;

    @PostMapping(path = "{username}/meetings")
    private ResponseEntity<Meeting> addMeeting(@PathVariable String username, @RequestBody Meeting meeting){
        Meeting newlyAddedMeeting = meetingRepository.save(meeting);
        saveNewUserMeeting(meeting, newlyAddedMeeting);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{uri}").buildAndExpand(newlyAddedMeeting.getId()).toUri();
        return ResponseEntity.created(uri).build();
    }

    @GetMapping(path="meetings/{id}")
    public Meeting getMeetings(@PathVariable long id){
        return meetingRepository.findById(id).get();
    }

    private void saveNewUserMeeting(Meeting meetingRaw, Meeting meetingInDatabase){
        List<UserMeeting> userMeetingStatus = meetingRaw.getUserMeetingStatus();
        for(UserMeeting oneUserMeeting : userMeetingStatus){
            User user = oneUserMeeting.getUser();
            UserMeetingKey key = new UserMeetingKey(user.getId(), meetingInDatabase.getId());
            //If meeting has at least one attendee, the meeting's status for that attendee should be set to invited
            UserMeeting toSave = new UserMeeting(key, user, meetingInDatabase, UserMeeting.STATUS_INVITED);
            userMeetingRepository.save(toSave);
        }
    }

    @GetMapping(path = "{username}/meetings/pending")
    public List<Meeting> getPendingMeetings(@PathVariable String username){
        return getMeetings(username, UserMeeting.STATUS_INVITED);
    }

    @GetMapping(path = "{username}/meetings/accepted")
    public List<Meeting> getAcceptedMeetings(@PathVariable String username){
        return getMeetings(username, UserMeeting.STATUS_ACCEPTED);
    }

    @PutMapping(path = "{username}/meetings/change-status")
    public ResponseEntity<UserMeeting> updateMeeting(@PathVariable String username,
            /*
             * @PathVariable long id,
             */ @RequestBody UserMeeting userMeeting) {

        UserMeetingKey key = userMeeting.getId();
        UserMeeting toUpdate = userMeetingRepository.findById(key).get();
        toUpdate.setMeetingStatus(userMeeting.getMeetingStatus());
        UserMeeting updatedUserMeeting = userMeetingRepository.save(toUpdate);

        return new ResponseEntity<>(updatedUserMeeting, HttpStatus.OK);
    }

    private List<Meeting> getMeetings(String aUsername, int aMeetingStatus){
        List<User> users = userRepository.findByUsername(aUsername);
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

    @GetMapping(path = "meetings/{meetingid}/stats/users/accept")
    public List<String> getUsernamesOfUsersWhoAccepted(@PathVariable long meetingid ){
        return this.getUsernamesForGivenMeetingStatus(meetingid, UserMeeting.STATUS_ACCEPTED );
    }

    @GetMapping(path = "meetings/{meetingid}/stats/users/decline")
    public List<String> getUsernamesOfUsersWhoDeclined(@PathVariable long meetingid ){
        return this.getUsernamesForGivenMeetingStatus(meetingid, UserMeeting.STATUS_REJECTED );
    }

    @GetMapping(path = "meetings/{meetingid}/stats/users/pend")
    public List<String> getUsernamesOfUsersWhoPended(@PathVariable long meetingid ){
        return this.getUsernamesForGivenMeetingStatus(meetingid, UserMeeting.STATUS_INVITED );
    }

    List<String> getUsernamesForGivenMeetingStatus( long meetingId, int meetingStatus ){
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

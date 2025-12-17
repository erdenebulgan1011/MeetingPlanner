package edu.sc.csce747.MeetingPlanner;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;

public class MeetingTest {
    @Test
    public void testMeetingCreation() {
        Meeting meeting = new Meeting(6, 15, 10, 12, null, null, "Weekly team meeting");
        assertNotNull(meeting);
        assertEquals(6, meeting.getMonth());
        assertEquals(15, meeting.getDay());
        assertEquals(10, meeting.getStartTime());
        assertEquals(12, meeting.getEndTime());
        assertEquals("Weekly team meeting", meeting.getDescription());
    }

    @Test
    public void testAddRemoveAttendee() {
        Meeting meeting = new Meeting(3, 1, 9, 10, null, null, "Sales team meeting");
        Person attendee1 = new Person("Manton Matthews");
        Person attendee2 = new Person("Greg Gay");
        meeting.addAttendee(attendee1);
        meeting.addAttendee(attendee2);
        assertEquals(2, meeting.getAttendees().size());
        meeting.removeAttendee(attendee1);
        assertEquals(1, meeting.getAttendees().size());
    }

}
package edu.sc.csce747.MeetingPlanner;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.junit.Test;

public class PersonTest {
    @Test
    public void testPersonCreation() throws TimeConflictException {
        Person person = new Person("John Doe");
        assertEquals("John Doe", person.getName());
        assertFalse(person.isBusy(1, 1, 9, 10));
    }

    @Test
    public void testAddMeeting() throws TimeConflictException {
        Person person = new Person("Jane Smith");
        Meeting meeting = new Meeting(3, 15, 13, 15, null, null, "Weekly review");
        try {
            person.addMeeting(meeting);
        } catch (TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
        assertTrue(person.isBusy(3, 15, 13, 15));
    }

    @Test
    public void testTimeConflict() {
        Person person = new Person("Bob Johnson");
        Meeting meeting1 = new Meeting(6, 1, 9, 11, null, null, "Team meeting");
        Meeting meeting2 = new Meeting(6, 1, 10, 12, null, null, "Project discussion");
        try {
            person.addMeeting(meeting1);
            person.addMeeting(meeting2);
            fail("Should have thrown a TimeConflictException");
        } catch (TimeConflictException e) {
            // Expected behavior
        }
    }

    @Test
    public void testGetMeeting() {
        Person person = new Person("Alice Wilson");
        Meeting meeting = new Meeting(11, 30, 14, 16, null, null, "Holiday party");
        try {
            person.addMeeting(meeting);
            Meeting retrievedMeeting = person.getMeeting(11, 30, 0);
            assertEquals(meeting.getDescription(), retrievedMeeting.getDescription());
        } catch (TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }

    @Test
    public void testRemoveMeeting() {
        Person person = new Person("David Lee");
        Meeting meeting = new Meeting(2, 14, 19, 21, null, null, "Valentine's Day dinner");
        try {
            person.addMeeting(meeting);
            assertTrue(person.isBusy(2, 14, 19, 21));
            person.removeMeeting(2, 14, 0);
            assertFalse(person.isBusy(2, 14, 19, 21));
        } catch (TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }
}
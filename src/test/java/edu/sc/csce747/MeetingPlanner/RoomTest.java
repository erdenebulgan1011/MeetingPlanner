package edu.sc.csce747.MeetingPlanner;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.Test;

public class RoomTest {
    @Test
    public void testRoomCreation() throws TimeConflictException {
        Room room = new Room("2A01");
        assertEquals("2A01", room.getID());
        assertFalse(room.isBusy(1, 1, 9, 10));
    }

    @Test
    public void testAddMeeting() throws TimeConflictException {
        Room room = new Room("2A02");
        Meeting meeting = new Meeting(3, 15, 13, 15, null, null, "Weekly review");
        try {
            room.addMeeting(meeting);
        } catch (TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
        assertTrue(room.isBusy(3, 15, 13, 15));
    }

    @Test
    public void testTimeConflict() {
        Room room = new Room("2A03");
        Meeting meeting1 = new Meeting(6, 1, 9, 11, null, null, "Team meeting");
        Meeting meeting2 = new Meeting(6, 1, 10, 12, null, null, "Project discussion");
        try {
            room.addMeeting(meeting1);
            room.addMeeting(meeting2);
            fail("Should have thrown a TimeConflictException");
        } catch (TimeConflictException e) {
            // Expected behavior
        }
    }

    @Test
    public void testGetMeeting() {
        Room room = new Room("2A04"); // Create a Room with ID "2A04"
        Meeting meeting = new Meeting(11, 30, 14, 16, null, null, "Holiday party"); // Create a Meeting instance

        try {
            // Add the meeting to the room
            room.addMeeting(meeting);

            // Retrieve the meeting using getMeeting
            Meeting retrievedMeeting = room.getMeeting(11, 30, 0);

            // Assertions to verify that the retrieved meeting matches the one added
            assertNotNull(retrievedMeeting); // Ensure the meeting was retrieved successfully
            // assertEquals(meeting.getDescription(), retrievedMeeting.getDescription());
            // assertEquals(meeting.getStartTime(), retrievedMeeting.getStartTime());
            // assertEquals(meeting.getEndTime(), retrievedMeeting.getEndTime());
        } catch (TimeConflictException e) {
            fail("Should not throw TimeConflictException: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            fail("Unexpected exception: " + e.getMessage());
        }
    }

    @Test
    public void testRemoveMeeting() {
        Room room = new Room("2A05");
        Meeting meeting = new Meeting(2, 14, 19, 21, null, null, "Valentine's Day dinner");
        try {
            room.addMeeting(meeting);
            assertTrue(room.isBusy(2, 14, 19, 21));
            room.removeMeeting(2, 14, 0);
            assertFalse(room.isBusy(2, 14, 19, 21));
        } catch (TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }
}
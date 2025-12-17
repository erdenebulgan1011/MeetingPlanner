package edu.sc.csce747.MeetingPlanner;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.fail;
import org.junit.Test;

public class OrganizationTest {
    @Test
    public void testInitialization() {
        Organization org = new Organization();
        assertNotNull(org.getEmployees());
        assertEquals(5, org.getEmployees().size());
        assertNotNull(org.getRooms());
        assertEquals(5, org.getRooms().size());
    }

    @Test
    public void testGetRoom() {
        Organization org = new Organization();
        try {
            Room room = org.getRoom("2A01");
            assertNotNull(room);
            assertEquals("2A01", room.getID());
        } catch (Exception e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }

    @Test
    public void testGetEmployee() {
        Organization org = new Organization();
        try {
            Person employee = org.getEmployee("Csilla Farkas");
            assertNotNull(employee);
            assertEquals("Csilla Farkas", employee.getName());
        } catch (Exception e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }

    @Test
    public void testGetRoomNotFound() {
        Organization org = new Organization();
        try {
            org.getRoom("2A06");
            fail("Should have thrown an exception");
        } catch (Exception e) {
            // Expected behavior
        }
    }

    @Test
    public void testGetEmployeeNotFound() {
        Organization org = new Organization();
        try {
            org.getEmployee("Jane Doe");
            fail("Should have thrown an exception");
        } catch (Exception e) {
            // Expected behavior
        }
    }
}
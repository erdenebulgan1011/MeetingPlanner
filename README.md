# MeetingPlanner – Java Testing Project

## Overview

**MeetingPlanner** is a Java-based application designed to manage meetings, rooms, employees, and organizational schedules.
This repository focuses on **unit testing and validation** of the system’s core components using **JUnit**.

The project demonstrates best practices in:

* Unit testing
* Exception handling
* Time conflict validation
* Object-oriented design

---

## Technologies Used

* **Java**
* **JUnit 4**
* **Eclipse IDE**
* **Git & GitHub**

---

## Project Structure

```
MeetingPlanner/
├── src/
│   ├── main/java/edu/sc/csce747/MeetingPlanner
│   │   ├── Calendar.java
│   │   ├── Meeting.java
│   │   ├── Organization.java
│   │   ├── Person.java
│   │   ├── Room.java
│   │   └── TimeConflictException.java
│   └── test/java/edu/sc/csce747/MeetingPlanner
│       ├── CalendarTest.java
│       ├── MeetingTest.java
│       ├── OrganizationTest.java
│       ├── PersonTest.java
│       └── RoomTest.java
└── README.md
```

---

## Tested Components

### 📅 Calendar

* Adds meetings and holidays
* Detects busy time slots correctly
* Prevents scheduling conflicts

### 🏢 Room

* Creates rooms with unique IDs
* Adds and removes meetings
* Detects time conflicts accurately

### 👤 Person

* Manages individual schedules
* Prevents overlapping meetings
* Supports meeting retrieval and removal

### 🏛 Organization

* Initializes employees and rooms
* Retrieves rooms and employees by ID/name
* Handles missing entities with exceptions

### 📝 Meeting

* Stores meeting date, time, and description
* Manages attendees
* Supports attendee addition and removal

---

## Testing Strategy

* **JUnit-based unit tests**
* Positive and negative test cases
* Exception testing using `try-catch`
* Boundary and overlap time validation

Example tested scenarios:

* Creating valid meetings
* Detecting overlapping schedules
* Retrieving meetings by date
* Removing meetings from calendars

---

## How to Run Tests

1. Import the project into **Eclipse**
2. Right-click the project or test folder
3. Select
   **Run As → JUnit Test**
4. Ensure all tests pass successfully

---

## Sample Test Case

```java
@Test
public void testTimeConflict() {
    Room room = new Room("2A03");
    Meeting m1 = new Meeting(6, 1, 9, 11, null, null, "Team meeting");
    Meeting m2 = new Meeting(6, 1, 10, 12, null, null, "Project discussion");

    try {
        room.addMeeting(m1);
        room.addMeeting(m2);
        fail("Expected TimeConflictException");
    } catch (TimeConflictException e) {
        // Expected behavior
    }
}
```

---

## Learning Outcomes

* Writing effective **JUnit tests**
* Handling **custom exceptions**
* Validating **time-based constraints**
* Applying **object-oriented principles**
* Structuring a maintainable Java testing project

---

## Author

**Erdenebulgan (Эрдэнэбулган)**
Focus: Backend Development & Software Testing

---


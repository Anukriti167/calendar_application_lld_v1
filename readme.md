# 📅 Simple Calendar Application — LLD

## Overview

Design a simple calendar system that supports creating, updating, deleting, and viewing events, scheduling meetings, detecting conflicts, and handling recurring events.

---

## Functional Requirements

* Create, update, delete, view events
* Schedule meetings with participants
* Detect time conflicts
* Support recurring events
* Check user availability

---

## Core Entities

**User**: userId, name, email, timezone

**Event**: eventId, title, startTime, endTime, organizer, participants, recurrenceRule, status

**Calendar**: calendarId, owner, events

**RecurrenceRule**: frequency, interval, endDate

Relations: User → Calendar → Events

---

## Key APIs

```
createEvent(user, event)
updateEvent(eventId, event)
deleteEvent(eventId)
getEvents(user, dateRange)
checkAvailability(user, startTime, endTime)
scheduleMeeting(organizer, participants, startTime, endTime)
```

---

## Conflict Detection

Store events sorted by startTime (TreeMap / Sorted List).

Conflict if:

```
newStart < existingEnd && newEnd > existingStart
```

---

## Recurring Events

Store recurrence rule instead of all instances.
Generate occurrences dynamically.
Support: modify single occurrence, cancel occurrence, modify entire series.

---

## Concurrency

Avoid double booking using:

* Optimistic locking + retry OR
* Pessimistic lock on calendar

---

## Storage (Minimal)

**Events Table**: eventId, userId, startTime, endTime, recurrenceRule
Index: (userId, startTime) for fast range queries

---

## Extensibility

* Shared calendars
* Meeting rooms/resources
* Event visibility (public/private)

---

## Interview Focus

* Clean class design
* Conflict detection
* Recurring event modeling
* Concurrency handling
* Clear APIs

---

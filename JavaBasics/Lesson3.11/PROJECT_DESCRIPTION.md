# Overview
In this practice project, we will build a small console-based Course Enrollment System: create free and paid courses, publish them, create learners, enroll a learner in a published course, track and cancel their progress, and reject every invalid state along the way. No new theory is needed. The project combines everything module 3 taught: classes, constructors and overloading, this, encapsulation and invariants, static members, references and equality, toString(), composition, immutable value objects and packages.


## Project Goal

Our domain model has four classes: CourseCode, Course, Learner, and Enrollment. Their relationship:

CourseCode is a valid, immutable course code; Course holds course information and publication state; Learner holds learner identity and profile information; and Enrollment holds the learner-course relationship, its progress and its state.

## Requirements

- [x] CourseCode (com.tarkev.course): an immutable value object. The value is required and not blank, is stored stripped and in uppercase, and contains only letters, digits and hyphens, with no hyphen at the beginning or end (JAVA, JAVA-FOUNDATION and BACKEND-2026 are valid). Equality is based on the value, and toString() returns the value.
- [X] Course (com.tarkev.course): code (CourseCode), title, total lessons, price in paisa (minor units, a long) and a published flag. A three-argument constructor creates a free course (price 0), a four-argument one a paid course. The title is required and at most 150 characters (MAX_TITLE_LENGTH), total lessons must be greater than zero, and the price cannot be negative. publish() works only once; changeTitle() is allowed only before publication. isFree() reports a zero price, and a static getTotalCoursesCreated() counts the courses created. Equality is based on the code.
- [x] Learner (com.tarkev.learner): immutable, with a positive ID, a required name and an email that is stripped, stored in lowercase, contains @ and has no spaces. Equality is based on the ID, and toString() leaves the email out.
- [x] Enrollment (com.tarkev.enrollment): references a Learner and a Course (both required) instead of copying their data, and accepts only a published course. It starts active with zero completed lessons. completeLessons(int) and completeLesson() add progress, cancel() ends an active enrollment, and calculateProgress(), calculateRemainingLessons() and isCompleted() are calculated from the course's total lessons. There is no setter for progress or status.
- [ ] Main (com.tarkev): the demo program described under "Sample Run".

## Package Layout
```
src/main/java/com/tarkev/
├── Main.java
├── course/
│   ├── Course.java
│   └── CourseCode.java
├── learner/
│   └── Learner.java
└── enrollment/
└── Enrollment.java
```

## Acceptance Criteria

- [x] new CourseCode(" java-foundation ") has the value JAVA-FOUNDATION and equals new CourseCode("JAVA-FOUNDATION")
- [x] new CourseCode(null) and new CourseCode(" ") throw: Course code is required.
- [x] "-JAVA", "JAVA-" and "JAVA COURSE" throw: Course code may contain only letters, numbers, and hyphens between parts.
- [x] A Course with a null code throws Course code is required.; a blank or 151-character title throws Course title is required and cannot exceed 150 characters.; 0 lessons throws Total lessons must be greater than zero.; a price of -100 throws Course price cannot be negative.
- [x] A course created with three arguments has price 0 and isFree() is true; one created with 799_000L is not free
- [x] The first publish() returns true, the second false; changeTitle() returns false after publication or for an invalid title
- [x] Two courses with codes JAVA and java are equal even with different titles and lesson counts
- [x] A Learner with ID 0 throws Learner ID must be positive.; a blank name throws Learner name is required.; a null email, one without @ or one with a space inside throws A valid learner email is required.
- [x] The email " NUR@Example.com " is stored as nur@example.com; two learners with the same ID are equal
- [x] new Enrollment(null, course) throws Learner is required.; new Enrollment(learner, null) throws Course is required.; an unpublished course throws Cannot enroll in an unpublished course.
- [x] For a 20-lesson course, completeLessons(0), completeLessons(-1) and a count that would exceed 20 return false and leave progress unchanged
- [x] After cancel() returns true, a second cancel() and any completeLesson() return false
- [x] Once all lessons are completed, isCompleted() is true and cancel() returns false
- [ ] All fields are private, and toString() of each class matches the format in the sample run
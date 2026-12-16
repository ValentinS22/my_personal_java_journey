# Practice Exercise 1: Refactor Duplicate State

Refactor this class to use Learner and Course objects:
```
public class Enrollment {
    private long learnerId;
    private String learnerName;
    private String learnerEmail;

    private String courseCode;
    private String courseTitle;
}
```

# Practice Exercise 2: Identify the Relationship

Classify each mainly as association, composition or inheritance:

- Enrollment references Learner

--> association

- Course contains Lesson

--> composition

- Instructor is a User

--> inheritance

- Order contains OrderItem

--> composition

# Practice Exercise 3: Create Lesson

Create a public class Lesson with id, title and durationInMinutes. Then explain why "Course has Lessons" can be modeled using composition.

--> Course has Lessons is a composition because a Lesson is strongly bound with a Course. A Lesson will never exist without a Course it was created for.

# Practice Exercise 4: Move the Behavior

Refactor and move this calculation to the appropriate class.

```
int remaining = enrollment.getCourse().getTotalLessons()
        - enrollment.getCompletedLessons();
```

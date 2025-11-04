# CSC 305 Lab 5

In this lab, we will use JUnit and Mockito to write unit tests
while practicing test-driven development.

To get started, clone this repository and then open the project 
directory (or the pom.xml it contains) in IntellJ Idea. Once you have
opened the project in Idea, follow along with the rest of this README.

## A Tour of the Project

In this lab, we are using a modified version of the student registration
code we saw in lab 4. The project contents are similar:

* `README.md`: this README file.
* `pom.xml`: defines the project's properties and dependencies. The
  main configuration file used by Maven to build, run, and package
  the project.
* `mvnw` and `mvnw.cmd`: wrappers around Maven build commands. A
  standard part of Maven projects that we can ignore for now.
* `src`: the directory where the source code lives.
    * `src/main/java/module-info.java`: a JavaFX configuration file
      describing JavaFX-specific module dependencies and exports.
    * `src/main/java/edu/augustana/csc305/lab4`: the Java source
      files for this lab.

The source files consist of the following:

* `Lab4App`: the main entry point for running the application.
* `Student`: a model class for students.
* A `serialization` package with the classes for reading and writing files.
* A `ui` package which contains a model, views, and a controller for a simple
  student registration UI.

Additionally, we now have test code in `src/test/java`. There are two
test classes, one to exercise the `Student` model class, and another
to exercise the `RegistrationController`.

Take a moment to look over the test classes, familiarizing yourself
with how JUnit and Mockito are being used.

Before starting the lab, run the application via the `Lab5App` class 
and verify you see the registration UI from Lab 4.

## Goal: Edit Student Information

Right now, there is no way to edit the information for students in
the registration list. We are going to fix this by repurposing the
`StudentInfoView`. Instead of existing simply to add students, this
view will become a way to both add new students and edit the 
information for existing students.


## Step 1: Set Student on StudentInfoView

Our first step will be to add a way to set the student data to
display in `StudentInfoView`. Add a method to this class called
`setStudent(Student student)`, but do not implement it yet.

We are going to use TDD to develop this feature, so the first thing
we need is a test class. Create a new class under the *test* directory
in the edu.augustana.csc305.lab5.ui package called `StudentInfoViewTest`.
Just like `RegistrationControllerTest`, this class will be interacting
with JavaFX classes, so annotate the class with 
`@ExtendWith(ApplicationExtension.class)`. This TestFX annotation adds
functionality to our test which performs JavaFX setup.

Next, let's write a test to check that calling our new `setStudent` method
correctly updates the backing model. (Our method doesn't actually update
the backing model yet, which is an important part of TDD -- we want to
make sure our test fails before we write the code to fix it!) Create
a method in `StudentInfoViewTest` called `whenStudentIsSet_modelIsUpdated()`
annotated with `@Test`:

```java
@Test public void whenStudentIsSet_modelIsUpdated() {
    // ...
}
```

Inside of this method, create a new `Student` object with some test data.
Additionally create a new `StudentInfoView` to test. Call `setStudent`
on your view, passing in the `Student` you just created. Finally, call
`buildStudent()` on the `StudentInfoView` and use JUnit's `assertEquals`
method to verify each piece of data on the built student matches the
data in your test `Student`. Run the test and verify that it fails
because these `assertEquals` methods are not succeeding. You should
see an `AssertionFailedError` for expected student data. (You may also
see some `InaccessibleObjectException`s in the console output; you may
ignore these.)

Now that we know our test fails when the code isn't working, we can
implement our code. Implement the `setStudent(Student)` method you
added to `StudentInfoView`. When you are done, run your test again and
verify that it passes this time.


## Step 2: Set Student on Selection

Next, we will respond to users' selections in the list of students by
setting the selected student in the `StudentInfoView`. Create a method
in the `RegistrationController` called `setSelectedStudent(Student)`.
As before, do not implement it yet.

(Note that several methods in `RegistrationController` are package-private
instead of private, with a comment that says "visible for testing." This
is a compromise: we break some amount of encapsulation in order to give
test classes, which are declared to live in the same package as the classes
under test, access to test implementation internals. You may do the same
with `setSelectedStudent`, or else make it `public`.)

In `RegistrationControllerTest`, create a new test method called
`@Test public void whenUserSelected_setsDataInInfoView()`. Inside this method,
test that setting the selected student on the controller updates the student
data in the view. Your test should first verify that the view contains no data,
then set the selection, then verify the view contains the student data you
set. You may want to emulate other methods in `RegistrationControllerTest`
for setting up the `RegistrationController` to test.

Once your test is written, verify that it fails. Then, implement `setSelectedStudent`
in `RegistrationControllerTest`. (You may need to expose a way to set the student info
from `RegistrationView`.) After implementing `setSelectedStudent`, verify that your test
passes.

To actually respond to user clicks on the list view, add the following listener
registration to the `RegistrationController`'s constructor:

```java
view.getStudentListView().getSelectionModel().selectedItemProperty().addListener(_ -> {
    Student selected = view.getStudentListView().getSelectionModel().getSelectedItem();
    setSelectedStudent(selected);
});
```

We will not write automated tests for clicking the `ListView` component, but if
you would like to experiment with this, you may want to look at the `FXRobot`
class in JavaFX:
https://testfx.github.io/TestFX/docs/javadoc/testfx-core/javadoc/org.testfx/org/testfx/api/FxRobot.html


## Step 3: Save and New Student Buttons 

Finally, let's fix our `Add Student` button in `StudentInfoView`, which doesn't make 
sense anymore. We should have two buttons, one for adding a new student, and one
for saving edited information.

In `RegistrationController`, create a method called `saveStudentInfo()`, but do not
implement it. In `RegistrationControllerTest`, add a test method called
`@Test public void whenUserInfoSaved_modelUpdated()` which verifies that when
`saveStudentInfo()` is called, the backing `RegistrationModel` is updated.
Verify your test fails, then implement `saveStudentInfo()`. You may add 
new methods to `RegistrationModel` as needed. (For this lab, you may
match on student name to find the correct record to update in the model. This obviously
isn't what you would do in a real system, but it will serve our purposes for today.)
Verify your test fails, then implmenent `saveStudentInfo()`. Once you have implemented 
`saveStudentInfo()`, verify your test passes.

Next, in `RegistrationController`, create a method called `createNewStudent()`,
but do not implement it. In `RegistrationControllerTest`, add a test method called
`@Test public void whenNewUserCreated_modelGetsNewUser()` which verifies that
calling `createNewStudent()` adds a new `Student` to the backing `RegistrationModel`.
The new student record should have the name "New Student" with no other data.
(Again, not an industrial-strength system, but good enough for our purposes today.)
You may again add methods to the model or view classes as needed. Verify that your test
fails. Implement `createNewStudent()` and verify your test passes.

Finally, change `RegistrationView` so that it has two buttons, one for saving
edits and one for creating a new student. In `RegistrationController`, add listeners
to these buttons which call `saveStudentInfo()` and `createNewStudent()` when
the buttons are clicked.


## Manually Test Integration

We have automated unit tests for each piece we added to our views and controllers.
Now manually test everything works together by running your application and adding and 
editing user data. When you have verified that everything works as expected, submit
your UI and test classes via Moodle.


## Submission Instructions

When you are finished, upload your test classes and your UI classes to 
Moodle. (If you know how to upload these as a single zip file, please do 
so.)
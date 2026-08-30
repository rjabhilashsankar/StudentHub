Student Hub

Student Hub is a Java console-based Student Management System.

The application allows users to register students, enroll them in courses, search for students, display student information, and sort students by name.

Features
Register a student
Validate student name, age, and student ID
Enroll students in Java and Python
Prevent duplicate course enrollment
Find a student using their student ID
Display all student information
Sort students by name
Exit the application
Technologies
Java
ArrayList
List
Collections
Comparator
Streams
Lambda expressions
Regular Expressions
Scanner
Exception handling
How It Works

When the application starts, it displays a menu:

Student Hub

Select an option to continue..
1. Register a student
2. Find a student with student ID
3. List all student information
4. List student information in sorted order
5. Exit

Register a Student

The user enters:

Name
Age
Student ID
Courses

The student is then added to the student list.

Find a Student

The user enters a student ID.

The application searches the student list using Java Streams.

studentList.stream()
    .filter(y -> y.getStudentId().equalsIgnoreCase(studentId))
    .findFirst();


If the student is found, their information is displayed.

List Students

Displays information for all registered students.

Sort Students

Students are sorted alphabetically by name.

Comparator<Student> studentComparator =
        (o1, o2) -> o1.getName().compareTo(o2.getName());

Collections.sort(studentList, studentComparator);


The Comparator defines how two students are compared.

Collections.sort() performs the sorting using that comparison logic.

Exit

Selecting option 5 exits the application.

Validation
Age

The student age must be between 19 and 34.

Name

The student name is validated using a regular expression.

Student ID

The student ID must follow this format:

S-123


Examples:

S-1
S-25
S-123

Courses

The available courses are:

Java
Python


Course names are checked without considering uppercase or lowercase differences.

A student cannot enroll in the same course more than once.

Java Concepts Used
OOP

The Student class represents a student and contains the student's data and related methods.

Collections

Students are stored using an ArrayList.

Streams

Streams are used to search for students by ID.

Lambda Expressions

Lambda expressions are used for the student sorting logic.

Comparator

Comparator is used to define how students should be compared by name.

Regular Expressions

Regular expressions are used to validate student names and student IDs.

Exception Handling

Exception handling is used when a student cannot be found.

Running the Project

Open the project in a Java IDE such as Eclipse, IntelliJ IDEA, or VS Code.

Run the Main class.

No external libraries are required.

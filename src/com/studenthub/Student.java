package com.studenthub;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {
	private String name;
	private int age;
	private String studentId;
	private List<String> courses;

	public Student(String name, int age, String studentId) {
		super();
		if (validateAge(age) && validateName(name) && validateStudentId(studentId)) {
			this.name = name;
			this.age = age;
			this.studentId = studentId;
			courses = new ArrayList<String>();
		}
	}

	private boolean validateStudentId(String studentId) {
		String studentIdRegex = "^S-\\d+$";
		Pattern studentIdPattern = Pattern.compile(studentIdRegex);
		Matcher studentIdmatcher = studentIdPattern.matcher(studentId);
		if (studentIdmatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid Student ID. Use the format S-123");
			return false;
		}
	}

	public void enroll(String course) {
		if(validateCourseName(course)) {
		if (!courses.contains(course)) {
			courses.add(course);
			System.out.println("Enrolled successfully to " + course);
		} else {

			System.err.println("Student has already enrolled to the course " + course);

		}}
	}

	public void studentInfo() {
		System.out.println("Student Information");
		System.out.println("Student Name: " + name);
		System.out.println("Student ID: " + studentId);
		System.out.println("Student Age: " + age);
		System.out.println("Courses Enrolled: " + courses);
	}

	public boolean validateAge(int age) {
		if (age >= 19 && age < 35) {
			return true;
		} else {
			System.err.println("Invalid age");
			return false;
		}
	}

	public boolean validateName(String name) {
		String nameRegex = "^\\p{L}+(?:[ '-]\\p{L}+)*$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);
		if (nameMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid Name!! Please Enter your real name");
			return false;
		}

	}

	public boolean validateCourseName(String course) {
		if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("Python")) {
			return true;
		} else {
	        System.err.println("Invalid Course Name!! Available courses: Java, Python");
			return false;

		}
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentId() {
		return studentId;
	}

	public List<String> getCourses() {
		return courses;
	}
}

package com.studenthub;

import java.util.ArrayList;
import java.util.List;

public class Student {
	private String name;
	private int age;
	private String studentId;
	private List<String> courses;

	public Student(String name, int age, String studentId) {
		super();
		this.name = name;
		this.age = age;
		this.studentId = studentId;
		courses = new ArrayList<String>();
	}
	public void enroll(String course) {
		courses.add(course);
		System.out.println("Enrolled successfully to "+ course);
	}
public void studentInfo() {
	System.out.println("Student Information");
	System.out.println("Student Name: "+ name);
	System.out.println("Student ID: "+ studentId);
	System.out.println("Student Age: "+ age);
	System.out.println("Courses Enrolled: "+ courses);
}
}

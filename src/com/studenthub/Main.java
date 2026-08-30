package com.studenthub;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
	public static List<Student> studentList;
	private static Scanner scanner;

	public static void main(String[] args) {

		studentList = new ArrayList<Student>();
		scanner = new Scanner(System.in);
		while (true) {
			System.out.println("Student Hub");

			System.out.println("Select an option to continue..");
			System.out.println("1. Register a student");
			System.out.println("2. Find a student with student ID");
			System.out.println("3. List all student information");
			System.out.println("4. List student information in sorted order");
			System.out.println("5. Exit");

			int option = scanner.nextInt();

			switch (option) {
			case 1:
				enrollStudent(scanner);
				break;
			case 2:
				findStudentById(scanner);
				break;
			case 3:
				printStudentData(scanner);
				break;
			case 4:
				sortByName(scanner);
				break;
			case 5:
				exit();
				break;
			default:
				System.out.println("Invalid option selected");
			}
		}

	}

	private static void exit() {
		System.out.println("Thank you");
System.exit(0);
	}



	private static void printStudentData(Scanner scanner2) {
		if (studentList.size() > 0) {
			System.out.println("Students Record");
			for (Student student : studentList) {
				student.studentInfo();
			}
		} else {
			System.out.println("No student record found");
		}
	}

	private static void enrollStudent(Scanner scanner2) {
		System.out.println("Enter the name");
		String name = scanner2.next();
		System.out.println("Student name is " + name);

		System.out.println("Enter your age");
		int age = scanner2.nextInt();
		System.out.println("The student age is " + age);

		System.out.println("Enter student ID");
		String studentId = scanner2.next();
		System.out.println("The student age is " + studentId);

		Student newStudent = new Student(name, age, studentId);

		while (true) {
			System.out.println("Enter the course. Type Done to exit");
			String courseName = scanner2.next();

			if (courseName.equalsIgnoreCase("done")) {
				break;
			}

			newStudent.enroll(courseName);

		}
		studentList.add(newStudent);   
		newStudent.studentInfo();
	}

	public static void findStudentById(Scanner scanner) {

	    System.out.println("Enter student ID:");
	    String studentId = scanner.next();

	    try {
	        Student result = studentList.stream()
	                .filter(y -> y.getStudentId().equalsIgnoreCase(studentId))
	                .findFirst()
	                .orElseThrow(() -> new RuntimeException("No Data Found !!"));

	        result.studentInfo();

	    } catch (RuntimeException e) {
	        System.err.println("No student with the ID " + studentId + " found");
	    }
	}


	public static void sortByName(Scanner scanner) {
	    Comparator<Student> studentComparator =
	            (o1, o2) -> o1.getName().compareTo(o2.getName());

	    Collections.sort(studentList, studentComparator);

	    printStudentData(scanner);;
	}


}

package com.airtribe.learntrack;

import java.util.Date;
import java.util.Scanner;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;

public class Main {
		

	public static void main(String[] args) throws EntityNotFoundException {
		
		Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Console Menu ---");
            
        	System.out.println("1. Manage Students");
        	System.out.println("2. Manage Courses");
        	System.out.println("3. Manage enrollments");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
            case 1:
            	studentsSubMenu();
            	break;
            case 2:
            	coursesSubMenu();
            	break;
            case 3:
            	enrollmentSubMenu();
                break;
                case 4:
                    System.out.println("Exiting program...");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();

	}
	
	public static void studentsSubMenu() throws EntityNotFoundException {
		Scanner scanner = new Scanner(System.in);
		StudentService studentService = new StudentService();
		IdGenerator idGenerator = new IdGenerator();
        while (true) {
            System.out.println("\n--- Manage Students ---");
            System.out.println("1. Add new Student");
        	System.out.println("2. View all students");
        	System.out.println("3. Search student by ID");
        	System.out.println("4. Deactivate a student");
        	System.out.println("5. Return to main menu");
            System.out.print("Select an option: ");

            int choice = scanner.nextInt();
            switch (choice) {
            case 1:
            	System.out.print("Enter first Name");
            	String firstName = scanner.nextLine();
            	System.out.println("Enter last Name");
            	String lastName = scanner.nextLine();
            	System.out.println("Enter emailId");
            	String emailId = scanner.nextLine();
            	System.out.println("Enter batch");
            	String batch = scanner.nextLine();
            	Student student = new Student(idGenerator.getNextStudentId(),firstName,lastName,emailId,batch,true);
            	studentService.addStudent(student);
                break;
            case 2:
            	System.out.println("List of Students are: ");
            	studentService.listStudents();
                break;
            case 3:
            	System.out.println("Enter student Id to search: ");
            	int id = scanner.nextInt();
            	studentService.searchStudentById(id);
                break;
            case 4:
                System.out.println("Enter student Id to deactivate");
                int studentIdToDeactivate = scanner.nextInt();
            	studentService.deactivateStudent(studentIdToDeactivate);
                break;
            case 5:
                    return; // Return to the caller (Main Menu)
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
	
	public static void coursesSubMenu() {
		Scanner scanner = new Scanner(System.in);
		CourseService courseService = new CourseService();
		IdGenerator idGenerator = new IdGenerator();
        while (true) {
            System.out.println("\n--- Manage Courses ---");
            System.out.println("1. Add new course");
        	System.out.println("2. List all courses");
        	System.out.println("3. Change course status (active/inactive)");
        	System.out.println("4. Return to main menu");
            System.out.print("Select an option: ");

            int choice = scanner.nextInt();
            switch (choice) {
            
            case 1:
            	System.out.println("Enter Course Name");
            	String courseName = scanner.nextLine();
            	System.out.println("Enter Course description");
            	String courseDescription = scanner.nextLine();
            	System.out.println("Enter durationInWeeks");
            	int durationInWeeks = scanner.nextInt();
            	Course course = new Course(idGenerator.getNextCourseId(),courseName,courseDescription,durationInWeeks,true);
            	courseService.addCourse(course);
                break;
            case 2:
            	System.out.println("List of Courses are: ");
            	courseService.listCourses();
                break;  
            case 3:
            	System.out.println("Enter course id to change status: ");
            	int courseId = scanner.nextInt();
            	System.out.println("Change to active or inactive: ");
            	boolean couseStatus = scanner.nextBoolean();
            	courseService.changeCourseStatus(courseId, couseStatus);
                break; 
            case 4:
                    return; // Return to the caller (Main Menu)
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
	}
	
	public static void enrollmentSubMenu() {
		Scanner scanner = new Scanner(System.in);
		EnrollmentService enrollmentService = new EnrollmentService();
		IdGenerator idGenerator = new IdGenerator();
        while (true) {
            System.out.println("\n--- Manage Enrollment ---");
            System.out.println("1. Enroll student to a course");
        	System.out.println("2. View enrolllment by student id");
        	System.out.println("3. Update enrollment status");
        	System.out.println("4. Return to main menu");
            System.out.print("Select an option: ");

            int choice = scanner.nextInt();
            switch (choice) {
            
            case 1:
            	System.out.println("Enter student id: ");
            	int studentId = scanner.nextInt();
            	System.out.println("Enter course id: ");
            	int enrollmentCourseId = scanner.nextInt();
            	Enrollment enrollment = new Enrollment(idGenerator.getNextEnrollmentId(),studentId,enrollmentCourseId, new Date(System.currentTimeMillis()),EnrollmentStatus.ACTIVE);
            	enrollmentService.addEnrollment(enrollment);
            	break;
            case 2:
            	System.out.println("Enter student id to view enrollment: ");
            	int getStudentId = scanner.nextInt();
            	enrollmentService.getEnrollmentByStudentId(getStudentId);
            	break;
            case 3:
            	System.out.println("Enter enrollment id to update enrollment: ");
            	int updateStudentId = scanner.nextInt();
            	System.out.println("Enrollment status to be updated (CANCELLED/COMPLETED): ");
            	String enrollmentStatus = scanner.nextLine();
            	EnrollmentStatus enrollmentStatusEnum = EnrollmentStatus.valueOf(enrollmentStatus);
            	enrollmentService.updateEnrollmentStatus(updateStudentId,enrollmentStatusEnum);
            	break;
            case 4:
                    return; // Return to the caller (Main Menu)
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
	}

}

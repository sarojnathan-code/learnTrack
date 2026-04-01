Using JDK version 11.

The main menu has four options: 


--- Console Menu ---
1. Manage Students
2. Manage Courses
3. Manage enrollments
4. Exit
Enter your choice: 

Sub menu has following options: 


--- Manage Students ---
1. Add new Student : Takes first name, last name, batch , email id as input and adds new student to array list
2. View all students: Displays all students in array list
3. Search student by ID: Displays one student by ID, throws EntityNotFoundException if student not found
4. Deactivate a student: Sets a student status to active false.
5. Return to main menu: Returns to main menu
Select an option: 



--- Manage Courses ---
1. Add new course: Takes course name,description,  duration in weeks and adds new course in array list 
2. List all courses: Displays all course in the list.
3. Change course status (active/inactive): Changes the status of a particular course
4. Return to main menu
Select an option: 


--- Manage Enrollment ---
1. Enroll student to a course: Takes student id, course id as input and assigns the student to the course as new enrollment
2. View enrolllment by student id: Takes student Id input and displays all enrollment of the student
3. Update enrollment status: Takes input as enrollment ID and status (COMPLETED, CANCELLED) from EnrollmentStatusEnum and updates it, throws error in case of wrong Enrollment status updated.
4. Return to main menu
Select an option: 
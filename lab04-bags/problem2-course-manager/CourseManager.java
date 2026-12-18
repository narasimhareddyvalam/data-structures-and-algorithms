public class CourseManager {
	
	// Declare a variable that hold all the students
	private MyBagInterface<Student> studentBag;
	
	
	/**
	 * This constructor is created to initialize the course manager.
	 * It creates a bag to store all students.
	 *
	 * pre-condition:
	 * CourseManager object should be created
	 *
	 * post-condition:
	 * Student bag is created and ready to use
	 */
	public CourseManager() {
		studentBag = new MyResizableBag<Student>();
	}
	
	/**
	 * This method is created to check if the course is full.
	 *
	 * @return A Boolean value which shows if the course is full or not
	 *
	 * pre-condition:
	 * Student bag should be created
	 *
	 * post-condition:
	 * Course remains same, no data is changed
	 */
	public boolean isCourseFull() {
		return studentBag.isFull(); 
		
	}
	
	/**
	 * This method is created to get the current number of students in the course.
	 *
	 * @return An integer value which shows number of students enrolled
	 *
	 * pre-condition:
	 * Student bag should be created
	 *
	 * post-condition:
	 * Course remains same, no data is changed
	 */
	public int getNumberOfStudents() {
		return studentBag.getCurrentSize();
	}
	
	/**
	 * This method is created to add student into course.
	 *
	 * @param student Student type object which we want to add
	 * @return A Boolean value which tells student added or not
	 *
	 * pre-condition:
	 * Student should be Student type object
	 *
	 * post-condition:
	 * Student is added into course if data is correct
	 */
	public boolean enrollStudent(Student student) {

		// if student is null then do nothing
		if (student == null)
			return false;

		// if student id is null or empty then bad input
		if (student.getId() == null || student.getId().trim().isEmpty())
			return false;

		// if student name is null or empty then bad input
		if (student.getName() == null || student.getName().trim().isEmpty())
			return false;

		// check id is number or not
		int idNumber;
		try {
			idNumber = Integer.parseInt(student.getId());
		} catch (Exception e) {
			// id is not number
			return false;
		}

		// negative id is not allowed
		if (idNumber < 0)
			return false;

		// if student already in course, do not add again
		if (studentBag.contains(student))
			return false;

		// finally add student
		return studentBag.add(student);
	}


	
	/**
	 * This method is created to unenroll a student from the course.
	 *
	 * @param student Student type object which we want to be removed from the course
	 * @return A Boolean value which shows if the student is removed successfully or not
	 *
	 * pre-condition:
	 * The input need to be a Student type object
	 *
	 * post-condition:
	 * Student is removed from course if found
	 */
	public boolean unenrollStudent(Student student) {
		if (student == null) {
			return false;
		}

		return studentBag.remove(student);
	}
	
	/**
	 * This method is created to check if a student is enrolled in the course.
	 *
	 * @param student Student type object which we want to be checked
	 * @return A Boolean value which says if the student is enrolled or not
	 *
	 * pre-condition:
	 * The input need to be a Student type object
	 *
	 * post-condition:
	 * Course remains same
	 */
	public boolean isStudentEnrolled(Student student) {
		if (student == null) {
			return false;
		}

		return studentBag.contains(student);
	}
	
	/**
	 * This method is created to remove all students from the course.
	 *
	 * pre-condition:
	 * Student bag should be created
	 *
	 * post-condition:
	 * All students are removed and course becomes empty
	 */
	public void removeAllStudents() {
		studentBag.clear();
	}
}

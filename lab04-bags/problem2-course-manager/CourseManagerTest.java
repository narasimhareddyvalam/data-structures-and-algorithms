/* 
 * DO NOT MODIFY THIS CLASS
 */


public class CourseManagerTest {
	public static void main(String[] args) {
        testIsEmptyCourseInitially();
		testEnrollStudents();
        testUnenrollStudent();
        testClearCourse();
        testResizeBag();
        testIsCourseFull();

	    System.out.println("\nAll tests completed.");
	}
	
    private static void testIsEmptyCourseInitially() {
        System.out.println("\n--- testIsEmptyCourseInitially ---");
        CourseManager cm = new CourseManager();

        assertTrue(cm.getNumberOfStudents() == 0, "Initially, number of students should be 0");
        assertFalse(cm.isCourseFull(), "Initially, course should not be full");
    }

    private static void testEnrollStudents() {
        System.out.println("\n--- testEnrollStudents ---");
        CourseManager cm = new CourseManager();
        Student alice = new Student("1", "Alice");
        Student bob = new Student("2", "Bob");

        assertTrue(cm.enrollStudent(alice), "Alice should be enrolled");
        assertTrue(cm.enrollStudent(bob), "Bob should be enrolled");
        assertTrue(cm.isStudentEnrolled(alice), "Alice should be found in the course");
        assertTrue(cm.isStudentEnrolled(bob), "Bob should be found in the course");
        assertFalse(cm.enrollStudent(alice), "Alice should not be enrolled again");
        assertTrue(cm.getNumberOfStudents() == 2, "Number of students should be 2 after enrollment");
        assertFalse(cm.isCourseFull(), "Course should not be full after 2 students");
    }

    private static void testUnenrollStudent() {
        System.out.println("\n--- testUnenrollStudent ---");
        CourseManager cm = new CourseManager();
        Student alice = new Student("1", "Alice");
        Student bob = new Student("2", "Bob");

        cm.enrollStudent(alice);
        cm.enrollStudent(bob);

        assertTrue(cm.unenrollStudent(bob), "Bob should be unenrolled successfully");
        assertFalse(cm.isStudentEnrolled(bob), "Bob should not be enrolled anymore");
        assertFalse(cm.unenrollStudent(bob), "Unenrolling Bob (not in course) should fail");
        assertTrue(cm.getNumberOfStudents() == 1, "Number of students should be 1 after unenrolling Bob");
        assertTrue(cm.isStudentEnrolled(alice), "Alice should still be enrolled");
    }

    private static void testClearCourse() {
        System.out.println("\n--- testClearCourse ---");
        CourseManager cm = createCourseWithStudents();
        Student alice = new Student("1", "Alice");
        Student bob = new Student("2", "Bob");

        cm.removeAllStudents();

        assertFalse(cm.isStudentEnrolled(alice), "Alice should be unenrolled after course clear");
        assertFalse(cm.isStudentEnrolled(bob), "Bob should be unenrolled after course clear");
        assertTrue(cm.getNumberOfStudents() == 0, "Number of students should be 0 after clearing course");        
    }

    private static void testResizeBag() {
        System.out.println("\n--- testResizeBag ---");
        CourseManager cm = new CourseManager();

        for (int i = 1; i <= 11; i++) {
            Student s = new Student(String.valueOf(i), "Student" + i);
            assertTrue(cm.enrollStudent(s), "Enrollment should succeed for Student" + i);
        }

        assertTrue(cm.isStudentEnrolled(new Student("1", "Student1")), "Student1 should be enrolled");
        assertTrue(cm.isStudentEnrolled(new Student("6", "Student6")), "Student6 should be enrolled after resize");
        assertTrue(cm.isStudentEnrolled(new Student("11", "Student11")), "Student11 should be enrolled after resize");
        assertTrue(cm.getNumberOfStudents() == 11, "Number of students should be 11 after multiple enrollments");
    }
    
    private static void testIsCourseFull() {
    	System.out.println("\n--- testIsCourseFull ---");
        CourseManager cm = new CourseManager();

        for (int i = 0; i < 50; i++) 
        	cm.enrollStudent(new Student(String.valueOf(i), "Student" + i));

        assertTrue(cm.getNumberOfStudents() == 50, "Number of students should be 50 after multiple enrollments");
        assertTrue(cm.isCourseFull(), "The course should now be full");
    }
    
	private static void assertTrue(boolean condition, String message) {
        if (!condition) throw new AssertionError("FAIL: " + message);
        else System.out.println("PASS: " + message);
    }

    private static void assertFalse(boolean condition, String message) {
        if (condition) throw new AssertionError("FAIL: " + message);
        else System.out.println("PASS: " + message);
    }

    private static CourseManager createCourseWithStudents() {
        CourseManager cm = new CourseManager();
        cm.enrollStudent(new Student("1", "Alice"));
        cm.enrollStudent(new Student("2", "Bob"));
        cm.enrollStudent(new Student("3", "Charlie"));
        return cm;
    }
}

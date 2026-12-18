public class SchoolKid {

	// name of kid
	private String name;

	// age of kid
	private int age;

	// teacher name
	private String teacher;

	// greeting message
	private String greeting;

	/*
	  
	  Aim: make new kid 
	  Precondition: name not null age must be 0 or more 
	  teacher not null 
	  greeting not null
	  
	  Postcondition: 
	  kid object is created all values are set 
	 */

	public SchoolKid(String name, int age, String teacher, String greeting) {
		// set name
		this.name = name;

		// set age
		this.age = age;

		// set teacher
		this.teacher = teacher;

		// set greeting
		this.greeting = greeting;

	}

	/* 
	 Aim: getter method to get kids age
	 Precondition:
	 no precondition
	 
	 Postcondition:
	 return current age
	 age value not change
	 */

	public int getAge() {
		return age;
	}

	/*
	 Aim: To get teacher name
	 Precondition:
	 None
	 
	 Postcondition:
	 return teacher name
	 teacher value not change
	 */
	public String getTeacher() {
		return teacher;
	}

	/* Aim: Tp get greeting
	 Precondition:
	 no precondition
	 
	 Postcondition:
	 return greeting message
	 greeting value not change
	 
	 */
	public String getGreeting() {
		return greeting;
	}

	/* 
	 Aim: To change teacher name
	 Precondition:
	 newTeacher not null
	 
	 Postcondition:
	 teacher name is updated
	 
	 */
	public void changeTeacher(String newTeacher) {
		// update teacher
		teacher = newTeacher;
	}

	/* 
	 Aim: change greeting message
	 
	 Precondition:
	 newGreeting not null
	 
	 Postcondition:
	 greeting message is updated
	 
	 */
	public void changeGreeting(String newGreeting) {
		// update greeting
		greeting = newGreeting;
	}

	/* Aim: birthday comes, age will increase
	 Precondition:
	 no precondition
	 
	 Postcondition:
	 age is increased by 1
	 */
	public void haveBirthday() {
		// add one to age
		age = age + 1;
	}
	
	/*
	 Aim: get kid name
	 Precondition: no precondition
	 Postcondition: return name, name not change
	*/
	public String getName() {
	    return name;
	}
	
	/*
	 Aim: change kid name
	 Precondition: newName not null
	 Postcondition: name is updated
	*/
	public void setName(String newName) {
	    name = newName;
	}
	

	/* Overriding toString method to print kid data
	 Precondition:
	 no precondition
	 
	 Postcondition:
	 return string object with kid details
	 */
	public String toString() {
		    return "Base class data of school kid\n" + "        Name: " + name + "\n" + "        Age: " + age + "\n" + "        Teacher: " + teacher + "\n" + "        Greeting: " + greeting;
		}

}

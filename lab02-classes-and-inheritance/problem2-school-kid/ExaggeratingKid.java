public class ExaggeratingKid extends SchoolKid {
	
	
	/*
	 Aim: make new exaggerating kid
	 
	 Precondition:
	 name not null
	 age must be 0 or more
	 teacher not null
	 greeting not null
	 
	 Postcondition:
	 exaggerating kid is created
	 values are set in base class
	 */
	
	public ExaggeratingKid(String name, int age, String teacher, String greeting) {
		// call super class constructor
		super(name, age, teacher, greeting);
	}

	/*
    Aim: get age but bigger
    
    Precondition:
    no precondition
    
    Postcondition:
    return age plus 2
    real age not change
    */
	
	@Override
	public int getAge() {
        // add two to age
        return super.getAge() + 2;
    }
	
	/*
    Aim: get greeting but add more words
    
    Precondition:
    no precondition
    
    Postcondition:
    return greeting with I am the best
    real greeting not change
    */
	
	@Override
	public String getGreeting() {
        // add extra words
        return super.getGreeting() + " I am the best.";
    }
	
	
}

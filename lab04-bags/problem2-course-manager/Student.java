/* 
 * DO NOT MODIFY THIS CLASS
 */


public class Student {
	private String id;
	private String name;
	
	Student(String id, String name){
		this.id = id;
		this.name = name;
	}
	
	public String getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	@Override
	public boolean equals(Object other) {
		if(this == other) return true;
		if(other == null || getClass() != other.getClass()) return false;
		
		Student student = (Student) other;
		return this.id.equals(student.getId());
	}
	
    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return "Student{id='" + id + "', name='" + name + "'}";
    }
}

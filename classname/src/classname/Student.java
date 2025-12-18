package classname;

public class Student {
	int rollno;
	String name;
	String email;
	
	Student(int rollno,String name,String email){
		this.rollno=rollno;
		this.name=name;
		this.email=email;
	}
	
	public String toString() {
		return rollno+" "+name+" "+email;
	}

}

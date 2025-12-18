package classname;

import java.util.ArrayList;
import java.util.List;

public class StudentData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s=new Student(12,"giet","giet@gamil.com");
		Student s2=new Student(12,"giet","giet@gamil.com");
		
		List<Student> data=new ArrayList();
		data.add(s);
		data.add(s2);
		
		
		for(Student student:data) {
			System.out.println(student);
		}

	}

}

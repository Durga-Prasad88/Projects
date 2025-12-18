package classname;

import java.util.HashSet;
import java.util.Set;

public class Data {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Employee e=new Employee(342,"prasad",24);
			Employee e1=new Employee(33,"prasad",33);
			Employee e2=new Employee(33,"prasad",33);
			
			Set<Employee> list=new HashSet<>();
			list.add(e);
			list.add(e1);
			list.add(e2);
			
			
			for(Employee i:list) {
				System.out.println(i);
			}
			

		}

}

package classname;

public class Employee{
	int id;
    String name;
    int age;
    Employee(int id,String name,int age){
    	this.id=id;
    	this.name=name;
    	this.age=age;
    }
    public String toString() {
    	return id+" "+name+" "+age;
    }

}

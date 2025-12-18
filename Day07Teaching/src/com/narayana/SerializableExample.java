package com.narayana;
import java.io.*;

class Employee implements Serializable {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class SerializableExample {
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Durga");

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("employee.txt"))) {
            out.writeObject(e1);
            System.out.println("Object serialized successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("employee.txt"))) {
            Employee e2 = (Employee) in.readObject();
            System.out.println("Deserialized Employee: " + e2.id + " - " + e2.name);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

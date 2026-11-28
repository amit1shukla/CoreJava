package in.co.rays.basics;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Main {

	public static void main(String[] args) throws Exception {

        Employee emp =
            new Employee(101, "Amit", "Secret123");

        // Serialization
        ObjectOutputStream out =
            new ObjectOutputStream(
                new FileOutputStream("employee.txt"));

        out.writeObject(emp);
        
        out.close();

        // Deserialization
        ObjectInputStream in =
            new ObjectInputStream(
                new FileInputStream("employee.txt"));

        Employee obj = (Employee) in.readObject();

        in.close();

        System.out.println(obj);
    }

	
	}



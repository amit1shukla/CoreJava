package in.co.rays.basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListRemoveElement {
	
	public static void main (String args[]) {
		
		List<String> list =new ArrayList<>(Arrays.asList("Amit", "Rahul", "Vijay", "Rohit"));
	    // list.remove("Amit");
	     
	     
	     list.removeIf(name -> name.equals("Amit"));
	     System.out.println(list);
	       // System.out.println(numbers);
	}

}

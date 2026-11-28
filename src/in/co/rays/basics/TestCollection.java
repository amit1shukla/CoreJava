package in.co.rays.basics;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestCollection {

	public static void main (String args[]) {
		
		Collection c = new ArrayList();
		
		c.add("Bura Mat Dekho");
		c.add("Bura Mat suno");
		c.add("Bura mat bolo");
		
		System.out.println("Length of collection"+c.size());
		
		for (Object obj :c) {
			System.out.println(obj);
			
			//Convert collection in to Array
			Object [] oArray =c.toArray();
			//Print all elements of array
		  for(Object ele:oArray) {
			  String s =(String) ele;
			  
			  System.out.println(s);
			  Iterator it = c.iterator();
			  while(it.hasNext()){
				  Object o = it.next();
				  System.out.println(o);
			  }
			  
		  }
		}
		
	}
}

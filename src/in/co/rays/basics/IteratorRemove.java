package in.co.rays.basics;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorRemove {
	public static void main (String args[]) { 
		List<Integer> numbers = new ArrayList();
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		
		Iterator<Integer> iterate =numbers.iterator();
		
		while (iterate.hasNext()) {
            Integer num = iterate.next();

            if (num == 30) {
            	iterate.remove();
            	
            	System.out.println(numbers);
            }
        }

		
		
	}

}

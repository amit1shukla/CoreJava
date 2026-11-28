package in.co.rays.basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class TestPredicate {

	public static void main(String[] args) {

		List<String> names = new ArrayList<>(Arrays.asList("Amit", "Rahul", "Vijay", "Rohit"));

		Predicate<String> predicate = name -> name.startsWith("A");

		names.removeIf(predicate);
		System.out.println(names);
	}
}
package in.co.rays.basics;

import java.util.HashMap;
import java.util.Map;

public class RepeatedandNonRepeatedCharacters {
	 public static void main(String[] args) {

	        String str = "Hello World".toLowerCase()
	                                  .replace(" ", "");

	        Map<Character, Integer> map = new HashMap<>();

	        // Count characters
	        for (int i = 0; i < str.length(); i++) {

	            char ch = str.charAt(i);

	            map.put(ch, map.getOrDefault(ch, 0) + 1);
	        }

	        // Print repeated characters
	        System.out.println("Repeated characters:");

	        for (Map.Entry<Character, Integer> entry : map.entrySet()) {

	            if (entry.getValue() > 1) {
	                System.out.println(entry.getKey() + " = " + entry.getValue());
	            }
	     }  
	        
	        System.out.println("Non-repeated characters:");

	        for (Map.Entry<Character, Integer> entry : map.entrySet()) {

	            if (entry.getValue() == 1) {
	                System.out.println(entry.getKey() + " = " + entry.getValue());
	 
	 }}

}}
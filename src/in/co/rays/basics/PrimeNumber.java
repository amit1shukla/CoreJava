package in.co.rays.basics;

import java.util.stream.IntStream;

public class PrimeNumber {
	 public static void main(String[] args) {

	        int num = 17;

	        boolean isPrime = num > 1 &&
	                IntStream.rangeClosed(2, (int) Math.sqrt(num))
	                         .noneMatch(i -> num % i == 0);

	        if (isPrime) {
	            System.out.println(num + " is a Prime Number");
	        } else {
	            System.out.println(num + " is Not a Prime Number");
	        }
	    }
}

package in.co.rays.basics;

import java.util.Random;

public class RandomNumberGenerator {
	
	public static void main(String args[]) {
	
		Random random = new Random();

        int number = random.nextInt(100) + 1;

        System.out.println("Random Number: " + number);

	
}}
	



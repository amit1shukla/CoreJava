package in.co.rays.basics;

public class ArmstrongNumber {

	
	public static void main (String args[]) {
		int[] numbers = {153, 1634};

        for (int number : numbers) {

            int original = number;
            int sum = 0;

            int digits = String.valueOf(number).length();

            while (number > 0) {

                int digit = number % 10;

                sum += (int) Math.pow(digit, digits);

                number = number / 10;
            }

            if (sum == original) {
                System.out.println(original + " is Armstrong Number");
            } else {
                System.out.println(original + " is Not Armstrong Number");
            }
        }
    }
}

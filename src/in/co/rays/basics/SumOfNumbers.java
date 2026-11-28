package in.co.rays.basics;

public class SumOfNumbers {
	
	public static void main (String args[]) {
		
		int sum =0;
		
		for(int i =100;i<200;i++) {
			
			if (i%7==0) {
				sum =sum+i;
				System.out.println(i);
			}
		}
	}

}

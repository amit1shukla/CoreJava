package in.co.rays.basics;

public class RacingConditions {
	 private int availableSeats = 1;
	 
	  public synchronized void bookTicket(String userName) {

	        System.out.println(userName + " checking ticket availability");

	        if (availableSeats > 0) {

	            System.out.println(userName + " found ticket available");

	            try {
	                Thread.sleep(1000);
	            } catch (InterruptedException e) {
	                Thread.currentThread().interrupt();
	                return;
	            }

	            availableSeats--;

	            System.out.println(userName + " successfully booked ticket");

	            System.out.println("Remaining seats: " + availableSeats);

	        } else {

	            System.out.println(userName + " booking failed. No seats available");

	        }
	    }
	}



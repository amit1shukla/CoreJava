package in.co.rays.basics;

public class TicketBookingApplication {
	
	  public static void main(String[] args) {
	RacingConditions booking = new RacingConditions();

    // Thread 1
    Thread user1 = new Thread(() -> {
        booking.bookTicket("Amit");
    });

    // Thread 2
    Thread user2 = new Thread(() -> {
        booking.bookTicket("Rahul");
    });

    // Start both threads
    user1.start();
    user2.start();
}
}
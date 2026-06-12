package methodOverloading;

public class TicketBooking {

    void bookTicket(String movieName){
        System.out.println("Ticket is booked for "+movieName);
    }
    void bookTicket(String moviename, int seats){
        System.out.println("Ticket is booked for "+moviename+" with "+ seats+" Seats");
    }
    
    public static void main(String[] args) {
        TicketBooking p1 = new TicketBooking();
        p1.bookTicket("Jailer");
        p1.bookTicket("jailer", 3);
    }
}

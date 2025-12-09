package BusTicketBooking;

class PassengerDetails{
    int ticket_id;
    String passenger_name;
    String source;
    String destination;
    double fare_price;
    boolean isBooked;

    static int ticketsCount = 0;


    PassengerDetails(int ticket_id, String passenger_name, String source, String destination, double fare_price, boolean isBooked){
        this.ticket_id = ++ticket_id;
        this.passenger_name = passenger_name;
        this.source = source;
        this.destination = destination;
        this.fare_price = fare_price;
        this.isBooked = true;

        System.out.println("tkt is booked" + passenger_name);

    }

    public void bookTicket(){
        if(isBooked){
            System.out.println("Ticket is booked");
        }
        else{
            System.out.println("not booked");
        }

    }

    public void cancelTicket(){

    }

    public void getTicketDetails(){
        System.out.println("---details---");
        System.out.println("id:" + ticket_id);
        System.out.println("name:" + passenger_name);
        System.out.println("");
    }

}




public class TicketBooking {
    
}

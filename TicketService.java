
import java.util.ArrayList;

public class TicketService{
    private ArrayList<Ticket> tickets = new ArrayList<>();

    public void addTicket(Ticket ticket){
        tickets.add(ticket);
        System.out.println("Ticket successfully added.");
    }

    public void viewAllTickets(){
        if(tickets.isEmpty()){
            System.out.println("No tickets found.");
            return;
        }

        for(Ticket ticket : tickets){
            System.out.println(ticket);
            System.out.println("--------------------");
        }
    }

    public Ticket searchTicketById(int id){
        for(Ticket ticket : tickets){
            if(ticket.getTicketId() == id)
                return ticket;
        }
        return null;
    }
}
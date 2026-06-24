import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        TicketService service = new TicketService();

        int nextTicketId = 101;

        while(true){
            System.out.println("\n===== Ticket Management System =====");
            System.out.println("1. Add Ticket");
            System.out.println("2. Viwe All Tickets");
            System.out.println("3. Search Ticket by ID");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt(); 
            sc.nextLine();

            switch(choice){
                case 1:
                    System.out.print("Enter ticket title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter description: ");
                    String description = sc.nextLine();

                    System.out.println("Select Priority: ");
                    System.out.println("1. Low");
                    System.out.println("2. Medium");
                    System.out.println("3. High");
                    System.out.print("Enter your choice: ");
                    int priorityChoice = sc.nextInt();
                    sc.nextLine();
                    Priority priority;
                    switch(priorityChoice){
                        case 1:
                            priority = Priority.Low;
                            break;
                        case 2:
                            priority = Priority.Medium;
                            break;
                        case 3:
                            priority = Priority.High;
                            break;
                        default:
                            System.out.println("Invalid priority choice.");
                            continue; 
                    }

                    System.out.println("Select Department: ");
                    System.out.println("1. IT");
                    System.out.println("2. HR");
                    System.out.println("3. Finance");
                    System.out.println("4. Support");
                    System.out.print("Enter your choice: ");
                    int deptChoice = sc.nextInt();
                    sc.nextLine();

                    Department department;
                    switch(deptChoice){
                        case 1:
                            department = Department.IT;
                            break;
                        case 2:
                            department = Department.HR;
                            break;
                        case 3:
                            department = Department.Finance;
                            break;
                        case 4:
                            department = Department.Support;
                            break;
                        default:
                            System.out.println("Oops!!!\nInvalid department choice.");
                            continue;
                    }

                    Ticket ticket  = new Ticket(nextTicketId, title, description, priority, Status.Open, department);
                    
                    service.addTicket(ticket);
                    nextTicketId++;
                    break;
                case 2:
                    service.viewAllTickets();
                    break;
                case 3:
                    System.out.println("Enter your ticket ID to search: ");
                    int searchId = sc.nextInt();
                    sc.nextLine();

                    Ticket foundTicket = service.searchTicketById(searchId);

                    if(foundTicket != null){
                        System.out.println(foundTicket);
                    }else{
                        System.out.println("Ticket not found.");
                    }
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
     
            }
        }

    }
}
import java.util.Scanner;

class Movie {
    String movieName;
    double ticketPrice;
    int availableSeats;
    int bookedSeats;

    Movie(String movieName, double ticketPrice, int totalSeats) {
        this.movieName = movieName;
        this.ticketPrice = ticketPrice;
        this.availableSeats = totalSeats;
        this.bookedSeats = 0;
    }

    void bookTickets(int seats) {
        if (seats <= availableSeats) {
            availableSeats -= seats;
            bookedSeats += seats;
            System.out.println(seats + " ticket(s) booked successfully.");
            System.out.println("Total Amount: ₹" + (seats * ticketPrice));
        } else {
            System.out.println("Not enough seats available!");
        }
    }

    void cancelTickets(int seats) {
        if (seats <= bookedSeats) {
            bookedSeats -= seats;
            availableSeats += seats;
            System.out.println(seats + " ticket(s) cancelled successfully.");
        } else {
            System.out.println("Cannot cancel more tickets than booked.");
        }
    }

    void displayAvailableSeats() {
        System.out.println("Movie: " + movieName);
        System.out.println("Available Seats: " + availableSeats);
        System.out.println("Booked Seats: " + bookedSeats);
    }
}

public class MovieTicketBooking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Movie movie = new Movie("Pushpa 2", 200, 50);

        while (true) {
            System.out.println("\n1. Book Tickets");
            System.out.println("2. Cancel Tickets");
            System.out.println("3. Display Available Seats");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter number of tickets to book: ");
                    int book = sc.nextInt();
                    movie.bookTickets(book);
                    break;

                case 2:
                    System.out.print("Enter number of tickets to cancel: ");
                    int cancel = sc.nextInt();
                    movie.cancelTickets(cancel);
                    break;

                case 3:
                    movie.displayAvailableSeats();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
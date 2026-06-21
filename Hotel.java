import java.util.ArrayList;

public class Hotel {

    private ArrayList<Room> rooms = new ArrayList<>();
    private ArrayList<Reservation> reservations = new ArrayList<>();

    public Hotel() {

        rooms.add(new Room(101, "Standard", 1200));
        rooms.add(new Room(102, "Standard", 1200));

        rooms.add(new Room(201, "Deluxe", 2200));
        rooms.add(new Room(202, "Deluxe", 2200));

        rooms.add(new Room(301, "Suite", 4000));
    }

    // Display Available Rooms
    public void displayRooms() {

        System.out.println("\n------ Available Rooms ------");

        for (Room room : rooms) {

            if (room.isAvailable()) {
                System.out.println(room);
                System.out.println("---------------------------");
            }
        }
    }

    // Book Room
    public void bookRoom(String name, String phone, int roomNumber, int days) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber && room.isAvailable()) {

                Customer customer = new Customer(name, phone);

                Reservation reservation =
                        new Reservation(customer, room, days);

                if (Payment.makePayment(reservation.getTotalAmount())) {

                    room.setAvailable(false);
                    reservations.add(reservation);
                    FileManager.saveReservation(reservation);

                    System.out.println("Room Booked Successfully!");
                    System.out.println(reservation);
                }

                return;
            }
        }

        System.out.println("Room not available!");
    }

    // Cancel Booking
    public void cancelReservation(int roomNumber) {

        for (Reservation reservation : reservations) {

            if (reservation.getRoom().getRoomNumber() == roomNumber) {

                reservation.getRoom().setAvailable(true);

                reservations.remove(reservation);

                System.out.println("Reservation Cancelled Successfully.");

                return;
            }
        }

        System.out.println("Reservation Not Found.");
    }

    // View Reservations
    public void viewReservations() {

        if (reservations.isEmpty()) {

            System.out.println("\nNo Reservations Found.");
            return;
        }

        System.out.println("\n======= Reservation List =======");

        for (Reservation reservation : reservations) {

            System.out.println(reservation);
            System.out.println("-----------------------------");
        }
    }
}

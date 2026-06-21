import java.io.*;

public class FileManager {

    private static final String FILE_NAME = "bookings.txt";

    // Save reservation to file
    public static void saveReservation(Reservation reservation) {

        try {

            FileWriter fw = new FileWriter(FILE_NAME, true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write("Customer: " + reservation.getCustomer().getName());
            bw.newLine();

            bw.write("Phone: " + reservation.getCustomer().getPhone());
            bw.newLine();

            bw.write("Room Number: " + reservation.getRoom().getRoomNumber());
            bw.newLine();

            bw.write("Category: " + reservation.getRoom().getCategory());
            bw.newLine();

            bw.write("Days: " + reservation.getDays());
            bw.newLine();

            bw.write("Total Amount: ₹" + reservation.getTotalAmount());
            bw.newLine();

            bw.write("-------------------------------------");
            bw.newLine();

            bw.close();

        } catch (IOException e) {

            System.out.println("Error Saving Reservation.");
        }
    }

    // Display saved bookings
    public static void displaySavedBookings() {

        try {

            File file = new File(FILE_NAME);

            if (!file.exists()) {

                System.out.println("No Saved Bookings Found.");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));

            String line;

            System.out.println("\n======= Saved Bookings =======");

            while ((line = br.readLine()) != null) {

                System.out.println(line);
            }

            br.close();

        } catch (IOException e) {

            System.out.println("Error Reading File.");
        }
    }
}

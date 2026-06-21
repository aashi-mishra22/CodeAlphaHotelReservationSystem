public class Reservation {

    private Customer customer;
    private Room room;
    private int days;
    private double totalAmount;

    public Reservation(Customer customer, Room room, int days) {

        this.customer = customer;
        this.room = room;
        this.days = days;
        this.totalAmount = room.getPrice() * days;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Room getRoom() {
        return room;
    }

    public int getDays() {
        return days;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    @Override
    public String toString() {

        return "\n------ Reservation Details ------" +
                "\nCustomer : " + customer.getName() +
                "\nPhone : " + customer.getPhone() +
                "\nRoom No : " + room.getRoomNumber() +
                "\nCategory : " + room.getCategory() +
                "\nDays : " + days +
                "\nTotal Amount : ₹" + totalAmount;
    }
}


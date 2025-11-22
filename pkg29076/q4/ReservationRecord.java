package pkg29076.q4;

public final class ReservationRecord extends Feedback {
    public ReservationRecord() {
    }

    public ReservationRecord(int id, String c, String u, String n, String a, String p, String e, int rn, String rt,
            double pr, String cn, String ce, String cc, String bd, String ci, String co, String sn, double sco,
            String m, String pd, double rc, double sc, int r, String comm) {
        super(id, c, u, n, a, p, e, rn, rt, pr, cn, ce, cc, bd, ci, co, sn, sco, m, pd, rc, sc, r, comm);
    }

    public void generateBill() {
        setTotal(getRoomCharge() + getCost());
    }

    public void display() {

        System.out.println("=== Hotel Reservation ===");
        System.out.println("my student ID: 29076");
        System.out.println("ID: " + getId() + " | Dates: " + getCreatedDate() + "/" + getUpdatedDate());
        System.out.println("Hotel: " + getHotelName() + ", " + getAddress());
        System.out.println("Room: " + getRoomNumber() + " (" + getRoomType() + ") @ " + getPrice());
        System.out.println("Customer: " + getCustomerName() + " | Booked: " + getDate());
        System.out.println("Service: " + getServiceName() + " (" + getCost() + ")");
        System.out.println("Bill: Room " + getRoomCharge() + " + Service " + getServiceCharge() + " = " + getTotal());
        System.out.println("Feedback: " + getRating() + "/5 - " + getComments());

    }
}
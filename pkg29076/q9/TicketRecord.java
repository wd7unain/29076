package pkg29076.q9;

public final class TicketRecord extends Invoice {
    public TicketRecord() {
    }

    public TicketRecord(int id, String c, String u, String n, String a, String e, String fn, String d, String t,
            String pn, String ps, String na, int sn, String st, String tn, double pr, double we, double f, String pd,
            String mo) {
        super(id, c, u, n, a, e, fn, d, t, pn, ps, na, sn, st, tn, pr, we, f, pd, mo);
    }

    public void gen() {
        setTotal(getPrice() + getFee());
    }

    public void display() {
        ;
        System.out.println("=== Airline Ticket ===");
        System.out.println("my student ID: 29076");
        System.out.println("ID: " + getId() + " | Date: " + getCreatedDate() + "/" + getUpdatedDate());
        System.out.println("Airline: " + getName() + ", " + getAddr() + ", " + getEm());
        System.out.println("Flight: " + getFNum() + " to " + getDest() + " at " + getTime());
        System.out.println("Passenger: " + getPName() + " (Pass: " + getPass() + ", Nat: " + getNat() + ")");
        System.out.println("Seat: " + getSNum() + " (" + getType() + ") | Ticket: " + getTNum());
        System.out.println("Baggage: " + getW() + "kg (Fee: " + getFee() + ")");
        System.out.println("Payment: " + getMode() + " on " + getPDate());
        System.out.println("Total Fare: " + getTotal());

    }
}
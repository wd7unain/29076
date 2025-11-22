package pkg29076.q10;

public final class OrderRecord extends Invoice {
    public OrderRecord() {
    }

    public OrderRecord(int id, String c, String u, String n, String a, String e, String cn, String cc, String pn,
            String pc, double pr, String cun, String cua, String cuc, String od, String oi, String pm, String ps,
            String sa, double sc) {
        super(id, c, u, n, a, e, cn, cc, pn, pc, pr, cun, cua, cuc, od, oi, pm, ps, sa, sc);
    }

    public void calc() {
        setTotal(getPrice() + getSCost());
    }

    public void display() {
        
        System.out.println("=== Shopping Record ===");
        System.out.println("my student ID: 29076");
        System.out.println("ID: " + getId() + " | Date: " + getCreatedDate() + "/" + getUpdatedDate());
        System.out.println("Store: " + getName() + ", " + getAddr() + ", " + getEm());
        System.out.println("Category: " + getCName() + " (" + getCCode() + ")");
        System.out.println("Product: " + getPName() + " (" + getPCode() + ") @ " + getPrice());
        System.out.println("Customer: " + getCustName() + ", " + getCustAddr() + " (Ph: " + getCont() + ")");
        System.out.println("Order: " + getOId() + " on " + getODate());
        System.out.println("Payment: " + getMethod() + " (" + getStatus() + ")");
        System.out.println("Shipping: To " + getSAddr() + " (Cost: " + getSCost() + ")");
        System.out.println("Total: " + getTotal());
        System.out.println();
    }
}
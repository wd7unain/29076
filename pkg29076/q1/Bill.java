package pkg29076.q1;
public class Bill extends Treatment {
    private double doctorFee;
    private double medicineCost;
    private double totalBill;

    public Bill() {}

    public Bill(int id, String cDate, String uDate, String hName, String addr, String hPhone, String hEmail, 
                String deptName, String deptCode, String docName, String spec, String docEmail, String docPhone,
                String nurseName, String shift, int years, String pName, int age, String gender, String contact,
                String admDate, int roomNum, double roomCharges, String diag, String treat, double cost,
                double docFee, double medCost) {
        super(id, cDate, uDate, hName, addr, hPhone, hEmail, deptName, deptCode, docName, spec, docEmail, docPhone, nurseName, shift, years, pName, age, gender, contact, admDate, roomNum, roomCharges, diag, treat, cost);
        this.setDoctorFee(docFee);
        this.setMedicineCost(medCost);
    }

    public void setDoctorFee(double fee) {
        if (fee > 0) {
            this.doctorFee = fee;
        } else {
            System.err.println("ERROR: Fee must be > 0");
        }
    }
    
    public double getDoctorFee() {
        return this.doctorFee;
    }

    public void setMedicineCost(double cost) {
        if (cost > 0) {
            this.medicineCost = cost;
        } else {
            System.err.println("ERROR: Cost must be > 0");
        }
    }
    
    public double getMedicineCost() {
        return this.medicineCost;
    }

    protected void setTotalBill(double total) {
        this.totalBill = total;
    }
    
    public double getTotalBill() {
        return this.totalBill;
    }
}
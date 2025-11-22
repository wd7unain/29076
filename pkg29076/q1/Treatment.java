package pkg29076.q1;
public class Treatment extends Admission {
    private String diagnosis;
    private String treatmentGiven;
    private double treatmentCost;

    public Treatment() {}

    public Treatment(int id, String cDate, String uDate, String hName, String addr, String hPhone, String hEmail, 
                     String deptName, String deptCode, String docName, String spec, String docEmail, String docPhone,
                     String nurseName, String shift, int years, String pName, int age, String gender, String contact,
                     String admDate, int roomNum, double roomCharges, String diag, String treat, double cost) {
        super(id, cDate, uDate, hName, addr, hPhone, hEmail, deptName, deptCode, docName, spec, docEmail, docPhone, nurseName, shift, years, pName, age, gender, contact, admDate, roomNum, roomCharges);
        this.setDiagnosis(diag);
        this.setTreatmentGiven(treat);
        this.setTreatmentCost(cost);
    }

    public void setDiagnosis(String diag) {
        this.diagnosis = diag;
    }
    
    public String getDiagnosis() {
        return this.diagnosis;
    }

    public void setTreatmentGiven(String given) {
        this.treatmentGiven = given;
    }
    
    public String getTreatmentGiven() {
        return this.treatmentGiven;
    }

    public void setTreatmentCost(double cost) {
        if (cost > 0) {
            this.treatmentCost = cost;
        } else {
            System.err.println("ERROR: Cost must be > 0");
        }
    }
    
    public double getTreatmentCost() {
        return this.treatmentCost;
    }
}
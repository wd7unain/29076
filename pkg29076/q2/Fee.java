package pkg29076.q2;
public class Fee extends ExamResult {
    private double tuitionFee;
    private double examFee;
    private double totalFee;

    public Fee() {}

    public Fee(int id, String cDate, String uDate, String sName, String sAddr, String sEmail, String sPhone, String dName, String dCode, String tName, String sub, String tEmail, String tPhone, String stuName, int roll, String gr, String cont, String cName, String cCode, int cred, String eName, String eDate, double max, double obt, String rem, double tFee, double eFee) {
        super(id, cDate, uDate, sName, sAddr, sEmail, sPhone, dName, dCode, tName, sub, tEmail, tPhone, stuName, roll, gr, cont, cName, cCode, cred, eName, eDate, max, obt, rem);
        this.setTuitionFee(tFee);
        this.setExamFee(eFee);
    }

    public void setTuitionFee(double fee) {
        if (fee > 0) {
            this.tuitionFee = fee;
        }
    }
    
    public double getTuitionFee() {
        return this.tuitionFee;
    }

    public void setExamFee(double fee) {
        if (fee > 0) {
            this.examFee = fee;
        }
    }
    
    public double getExamFee() {
        return this.examFee;
    }

    public void setTotalFee(double total) {
        this.totalFee = total;
    }
    
    public double getTotalFee() {
        return this.totalFee;
    }
}
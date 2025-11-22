package pkg29076.q2;
public class ExamResult extends Course {
    private String examName;
    private String examDate;
    private double maxMarks;
    private double obtainedMarks;
    private String remarks;

    public ExamResult() {}

    public ExamResult(int id, String cDate, String uDate, String sName, String sAddr, String sEmail, String sPhone, String dName, String dCode, String tName, String sub, String tEmail, String tPhone, String stuName, int roll, String gr, String cont, String cName, String cCode, int cred, String eName, String eDate, double max, double obt, String rem) {
        super(id, cDate, uDate, sName, sAddr, sEmail, sPhone, dName, dCode, tName, sub, tEmail, tPhone, stuName, roll, gr, cont, cName, cCode, cred);
        this.setExamName(eName);
        this.setExamDate(eDate);
        this.setMaxMarks(max);
        this.setObtainedMarks(obt);
        this.setRemarks(rem);
    }

    public void setExamName(String name) {
        this.examName = name;
    }
    
    public String getExamName() {
        return this.examName;
    }

    public void setExamDate(String d) {
        if(d!=null) this.examDate = d;
    }
    
    public String getExamDate() {
        return this.examDate;
    }

    public void setMaxMarks(double max) {
        if (max > 0) {
            this.maxMarks = max;
        }
    }
    
    public double getMaxMarks() {
        return this.maxMarks;
    }

    public void setObtainedMarks(double obt) {
        if (obt >= 0) {
            this.obtainedMarks = obt;
        }
    }
    
    public double getObtainedMarks() {
        return this.obtainedMarks;
    }

    public void setRemarks(String r) {
        if(r!=null) this.remarks = r;
    }
    
    public String getRemarks() {
        return this.remarks;
    }
}
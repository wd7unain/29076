package pkg29076.q2;
public class Student extends Teacher {
    private String studentName;
    private int rollNumber;
    private String grade;
    private String contactNumber;

    public Student() {}

    public Student(int id, String cDate, String uDate, String sName, String sAddr, String sEmail, String sPhone, String dName, String dCode, String tName, String sub, String tEmail, String tPhone, String stuName, int roll, String gr, String cont) {
        super(id, cDate, uDate, sName, sAddr, sEmail, sPhone, dName, dCode, tName, sub, tEmail, tPhone);
        this.setStudentName(stuName);
        this.setRollNumber(roll);
        this.setGrade(gr);
        this.setContactNumber(cont);
    }

    public void setStudentName(String name) {
        this.studentName = name;
    }
    
    public String getStudentName() {
        return this.studentName;
    }

    public void setRollNumber(int roll) {
        if (roll > 0) {
            this.rollNumber = roll;
        } else {
            System.err.println("ERROR: Roll must be > 0");
        }
    }
    
    public int getRollNumber() {
        return this.rollNumber;
    }

    public void setGrade(String g) {
        if(g!=null) this.grade = g;
    }
    
    public String getGrade() {
        return this.grade;
    }

    public void setContactNumber(String c) {
        if(digCount(c)==10) this.contactNumber = c;
    }
    
    public String getContactNumber() {
        return this.contactNumber;
    }
}
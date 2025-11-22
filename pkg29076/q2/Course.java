package pkg29076.q2;
public class Course extends Student {
    private String courseName;
    private String courseCode;
    private int creditHours;

    public Course() {}

    public Course(int id, String cDate, String uDate, String sName, String sAddr, String sEmail, String sPhone, String dName, String dCode, String tName, String sub, String tEmail, String tPhone, String stuName, int roll, String gr, String cont, String cName, String cCode, int cred) {
        super(id, cDate, uDate, sName, sAddr, sEmail, sPhone, dName, dCode, tName, sub, tEmail, tPhone, stuName, roll, gr, cont);
        this.setCourseName(cName);
        this.setCourseCode(cCode);
        this.setCreditHours(cred);
    }

    public void setCourseName(String name) {
        this.courseName = name;
    }
    
    public String getCourseName() {
        return this.courseName;
    }

    public void setCourseCode(String c) {
        this.courseCode = c;
    }
    
    public String getCourseCode() {
        return this.courseCode;
    }

    public void setCreditHours(int h) {
        if(h>0) this.creditHours = h;
    }
    
    public int getCreditHours() {
        return this.creditHours;
    }
}
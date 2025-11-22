package pkg29076.q2;
public class Teacher extends Department {
    private String teacherName;
    private String subject;
    private String teacherEmail;
    private String teacherPhone;

    public Teacher() {}

    public Teacher(int id, String cDate, String uDate, String sName, String sAddr, String sEmail, String sPhone, String dName, String dCode, String tName, String sub, String tEmail, String tPhone) {
        super(id, cDate, uDate, sName, sAddr, sEmail, sPhone, dName, dCode);
        this.setTeacherName(tName);
        this.setSubject(sub);
        this.setTeacherEmail(tEmail);
        this.setTeacherPhone(tPhone);
    }

    public void setTeacherName(String name) {
        this.teacherName = name;
    }
    
    public String getTeacherName() {
        return this.teacherName;
    }

    public void setSubject(String sub) {
        if(sub!=null && !sub.isEmpty()) this.subject = sub;
    }
    
    public String getSubject() {
        return this.subject;
    }

    public void setTeacherEmail(String e) {
        if(e.endsWith("@gmail.com")) this.teacherEmail = e;
    }
    
    public String getTeacherEmail() {
        return this.teacherEmail;
    }

    public void setTeacherPhone(String p) {
        if(digCount(p)==10) this.teacherPhone = p;
    }
    
    public String getTeacherPhone() {
        return this.teacherPhone;
    }
}
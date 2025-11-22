package pkg29076.q2;
public final class StudentRecord extends Fee {
    private double averageMarks;

    public StudentRecord() {}

    public StudentRecord(int id, String cDate, String uDate, String sName, String sAddr, String sEmail, String sPhone, String dName, String dCode, String tName, String sub, String tEmail, String tPhone, String stuName, int roll, String gr, String cont, String cName, String cCode, int cred, String eName, String eDate, double max, double obt, String rem, double tFee, double eFee) {
        super(id, cDate, uDate, sName, sAddr, sEmail, sPhone, dName, dCode, tName, sub, tEmail, tPhone, stuName, roll, gr, cont, cName, cCode, cred, eName, eDate, max, obt, rem, tFee, eFee);
    }

    public void calculateAverageMarks() {
        if (getMaxMarks() > 0) {
            this.averageMarks = (getObtainedMarks() / getMaxMarks()) * 100;
        }
        setTotalFee(getTuitionFee() + getExamFee());
    }

    public void display() {
        
        System.out.println("=== Student Record ===");
        System.out.println("my student ID: 29076");
        System.out.println("Created: " + getCreatedDate() + " | Updated: " + getUpdatedDate());
        System.out.println("School: " + getSchoolName() + ", " + getAddress() + ", " + getSchoolEmail());
        System.out.println("Dept: " + getDepartmentName() + " (" + getDepartmentCode() + ")");
        System.out.println("Teacher: " + getTeacherName() + " - " + getSubject());
        System.out.println("Student: " + getStudentName() + " (Roll: " + getRollNumber() + ", Grade: " + getGrade() + ")");
        System.out.println("Course: " + getCourseName() + " (" + getCourseCode() + ", " + getCreditHours() + " hrs)");
        System.out.println("Exam: " + getExamName() + " on " + getExamDate());
        System.out.println("Marks: " + getObtainedMarks() + "/" + getMaxMarks() + " (Avg: " + averageMarks + "%)");
        System.out.println("Remarks: " + getRemarks());
        System.out.println("Fees: Tuition " + getTuitionFee() + " + Exam " + getExamFee() + " = Total " + getTotalFee());
        
    }
}
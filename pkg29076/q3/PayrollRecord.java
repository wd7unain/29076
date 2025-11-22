package pkg29076.q3;

public final class PayrollRecord extends Salary {
    public PayrollRecord() {
    }

    public PayrollRecord(int id, String cDate, String uDate, String cName, String addr, String phone, String em,
            String dName, String dCode, String mName, String mEmail, String mPhone, String eName, int eId, String desig,
            String cont, int tDays, int pDays, int lDays, double h, double tr, double tax, double loan, double basic) {
        super(id, cDate, uDate, cName, addr, phone, em, dName, dCode, mName, mEmail, mPhone, eName, eId, desig, cont,
                tDays, pDays, lDays, h, tr, tax, loan, basic);
    }

    public void calculateNetSalary() {
        double allow = getHousing() + getTransport();
        double ded = getTax() + getLoan();
        setGross(getBasic() + allow);
        setNet(getGross() - ded);
    }

    public void display() {

        System.out.println("=== Payroll Record ===");
        System.out.println("my student ID: 29076");
        System.out.println("Dates: " + getCreatedDate() + " - " + getUpdatedDate());
        System.out.println("Company: " + getCompanyName() + ", " + getAddress() + ", " + getCompanyEmail());
        System.out.println("Dept: " + getDepartmentName() + " (" + getDepartmentCode() + ")");
        System.out.println("Manager: " + getManagerName() + " (" + getManagerEmail() + ")");
        System.out
                .println("Employee: " + getEmployeeName() + " (ID: " + getEmployeeId() + ", " + getDesignation() + ")");
        System.out.println("Attendance: " + getPresentDays() + "/" + getTotalDays());
        System.out.println("Basic: " + getBasic());
        System.out.println("Allowances: " + (getHousing() + getTransport()));
        System.out.println("Deductions: " + (getTax() + getLoan()));
        System.out.println("Net Salary: " + getNet());

    }
}
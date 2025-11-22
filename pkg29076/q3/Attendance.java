package pkg29076.q3;

public class Attendance extends Employee {
    private int totalDays;
    private int presentDays;
    private int leaveDays;

    public Attendance() {
    }

    public Attendance(int id, String cDate, String uDate, String cName, String addr, String phone, String em,
            String dName, String dCode, String mName, String mEmail, String mPhone, String eName, int eId, String desig,
            String cont, int tDays, int pDays, int lDays) {
        super(id, cDate, uDate, cName, addr, phone, em, dName, dCode, mName, mEmail, mPhone, eName, eId, desig, cont);
        this.setTotalDays(tDays);
        this.setPresentDays(pDays);
        this.setLeaveDays(lDays);
    }

    public void setTotalDays(int d) {
        if (d >= 0)
            this.totalDays = d;
    }

    public int getTotalDays() {
        return this.totalDays;
    }

    public void setPresentDays(int d) {
        if (d >= 0)
            this.presentDays = d;
    }

    public int getPresentDays() {
        return this.presentDays;
    }

    public void setLeaveDays(int d) {
        if (d >= 0)
            this.leaveDays = d;
    }

    public int getLeaveDays() {
        return this.leaveDays;
    }
}
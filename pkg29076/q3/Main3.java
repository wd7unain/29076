package pkg29076.q3;

import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PayrollRecord pr = new PayrollRecord();
        System.out.println("--- Q3 Payroll System ---");

        while (true) {
            System.out.print("Entity ID: ");
            if (sc.hasNextInt()) {
                pr.setId(sc.nextInt());
                if (pr.getId() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();
        System.out.print("Created Date: ");
        pr.setCreatedDate(sc.nextLine());
        System.out.print("Updated Date: ");
        pr.setUpdatedDate(sc.nextLine());

        System.out.print("Company Name: ");
        pr.setCompanyName(sc.nextLine());
        System.out.print("Address: ");
        pr.setAddress(sc.nextLine());
        while (true) {
            System.out.print("Phone: ");
            String p = sc.nextLine();
            pr.setPhoneNumber(p);
            if (pr.getPhoneNumber() != null)
                break;
        }
        while (true) {
            System.out.print("Email: ");
            String e = sc.nextLine();
            pr.setCompanyEmail(e);
            if (pr.getCompanyEmail() != null)
                break;
        }

        System.out.print("Dept Name: ");
        pr.setDepartmentName(sc.nextLine());
        while (true) {
            System.out.print("Dept Code: ");
            String c = sc.nextLine();
            pr.setDepartmentCode(c);
            if (pr.getDepartmentCode() != null)
                break;
        }

        System.out.print("Manager Name: ");
        pr.setManagerName(sc.nextLine());
        while (true) {
            System.out.print("Manager Email: ");
            String e = sc.nextLine();
            pr.setManagerEmail(e);
            if (pr.getManagerEmail() != null)
                break;
        }
        while (true) {
            System.out.print("Manager Phone: ");
            String p = sc.nextLine();
            pr.setManagerPhone(p);
            if (pr.getManagerPhone() != null)
                break;
        }

        System.out.print("Emp Name: ");
        pr.setEmployeeName(sc.nextLine());
        while (true) {
            System.out.print("Emp ID: ");
            if (sc.hasNextInt()) {
                pr.setEmployeeId(sc.nextInt());
                if (pr.getEmployeeId() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();
        System.out.print("Designation: ");
        pr.setDesignation(sc.nextLine());
        while (true) {
            System.out.print("Contact: ");
            String c = sc.nextLine();
            pr.setContactNumber(c);
            if (pr.getContactNumber() != null)
                break;
        }

        while (true) {
            System.out.print("Total Days: ");
            if (sc.hasNextInt()) {
                pr.setTotalDays(sc.nextInt());
                if (pr.getTotalDays() >= 0)
                    break;
            } else
                sc.next();
        }
        while (true) {
            System.out.print("Present Days: ");
            if (sc.hasNextInt()) {
                pr.setPresentDays(sc.nextInt());
                if (pr.getPresentDays() >= 0)
                    break;
            } else
                sc.next();
        }
        while (true) {
            System.out.print("Leave Days: ");
            if (sc.hasNextInt()) {
                pr.setLeaveDays(sc.nextInt());
                if (pr.getLeaveDays() >= 0)
                    break;
            } else
                sc.next();
        }

        while (true) {
            System.out.print("Basic Salary: ");
            if (sc.hasNextDouble()) {
                pr.setBasic(sc.nextDouble());
                if (pr.getBasic() > 0)
                    break;
            } else
                sc.next();
        }
        while (true) {
            System.out.print("Housing Allow: ");
            if (sc.hasNextDouble()) {
                pr.setHousing(sc.nextDouble());
                if (pr.getHousing() >= 0)
                    break;
            } else
                sc.next();
        }
        while (true) {
            System.out.print("Transport Allow: ");
            if (sc.hasNextDouble()) {
                pr.setTransport(sc.nextDouble());
                if (pr.getTransport() >= 0)
                    break;
            } else
                sc.next();
        }
        while (true) {
            System.out.print("Tax: ");
            if (sc.hasNextDouble()) {
                pr.setTax(sc.nextDouble());
                if (pr.getTax() >= 0)
                    break;
            } else
                sc.next();
        }
        while (true) {
            System.out.print("Loan: ");
            if (sc.hasNextDouble()) {
                pr.setLoan(sc.nextDouble());
                if (pr.getLoan() >= 0)
                    break;
            } else
                sc.next();
        }

        pr.calculateNetSalary();
        pr.display();
        sc.close();
    }
}
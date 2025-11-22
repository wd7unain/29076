package pkg29076.q5;

import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RentalRecord rr = new RentalRecord();
        System.out.println("--- Q5 Vehicle Rental ---");

        while (true) {
            System.out.print("Entity ID: ");
            if (sc.hasNextInt()) {
                rr.setId(sc.nextInt());
                if (rr.getId() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();
        System.out.print("Created Date: ");
        rr.setCreatedDate(sc.nextLine());
        System.out.print("Updated Date: ");
        rr.setUpdatedDate(sc.nextLine());

        System.out.print("Company Name: ");
        rr.setName(sc.nextLine());
        System.out.print("Address: ");
        rr.setAddr(sc.nextLine());
        while (true) {
            System.out.print("Phone: ");
            String p = sc.nextLine();
            rr.setPhone(p);
            if (rr.getPhone() != null)
                break;
        }

        System.out.print("Branch Name: ");
        rr.setBName(sc.nextLine());
        while (true) {
            System.out.print("Loc Code: ");
            String c = sc.nextLine();
            rr.setCode(c);
            if (rr.getCode() != null)
                break;
        }

        System.out.print("Vehicle Type: ");
        rr.setType(sc.nextLine());
        System.out.print("Reg Num: ");
        rr.setReg(sc.nextLine());
        while (true) {
            System.out.print("Daily Rate: ");
            if (sc.hasNextDouble()) {
                rr.setRate(sc.nextDouble());
                if (rr.getRate() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();

        System.out.print("Cust Name: ");
        rr.setCustName(sc.nextLine());
        System.out.print("License: ");
        rr.setLic(sc.nextLine());
        while (true) {
            System.out.print("Contact: ");
            String c = sc.nextLine();
            rr.setCont(c);
            if (rr.getCont() != null)
                break;
        }

        System.out.print("Rental Date: ");
        rr.setRDate(sc.nextLine());
        System.out.print("Return Date: ");
        rr.setRetDate(sc.nextLine());
        while (true) {
            System.out.print("Days: ");
            if (sc.hasNextInt()) {
                int d = sc.nextInt();
                rr.setDays(d);
                if (d > 0)
                    break;
            } else
                sc.next();
        }

        while (true) {
            System.out.print("Rental Charge: ");
            if (sc.hasNextDouble()) {
                rr.setRentC(sc.nextDouble());
                if (rr.getRentC() >= 0)
                    break;
            } else
                sc.next();
        }
        while (true) {
            System.out.print("Penalty: ");
            if (sc.hasNextDouble()) {
                double d = sc.nextDouble();
                rr.setPen(d);
                if (d >= 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();

        System.out.print("Pay Mode: ");
        rr.setMode(sc.nextLine());
        System.out.print("Txn ID: ");
        rr.setTxn(sc.nextLine());

        rr.calc();
        rr.display();
        sc.close();
    }
}
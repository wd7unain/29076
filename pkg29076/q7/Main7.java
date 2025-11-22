package pkg29076.q7;

import java.util.Scanner;

public class Main7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RealEstateRecord rr = new RealEstateRecord();
        System.out.println("--- Q7 Real Estate ---");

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
        System.out.print("Created: ");
        rr.setCreatedDate(sc.nextLine());
        System.out.print("Updated: ");
        rr.setUpdatedDate(sc.nextLine());

        System.out.print("Agency Name: ");
        rr.setName(sc.nextLine());
        System.out.print("Location: ");
        rr.setLoc(sc.nextLine());
        while (true) {
            System.out.print("Phone: ");
            String p = sc.nextLine();
            rr.setPh(p);
            if (rr.getPh() != null)
                break;
        }

        System.out.print("Agent Name: ");
        rr.setAgName(sc.nextLine());
        while (true) {
            System.out.print("Agent Email: ");
            String e = sc.nextLine();
            rr.setEm(e);
            if (rr.getEm() != null)
                break;
        }
        System.out.print("License: ");
        rr.setLic(sc.nextLine());

        System.out.print("Prop Code: ");
        rr.setCode(sc.nextLine());
        System.out.print("Prop Type: ");
        rr.setType(sc.nextLine());
        while (true) {
            System.out.print("Price: ");
            if (sc.hasNextDouble()) {
                rr.setPr(sc.nextDouble());
                if (rr.getPr() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();

        System.out.print("Seller Name: ");
        rr.setSName(sc.nextLine());
        while (true) {
            System.out.print("Seller Cont: ");
            String c = sc.nextLine();
            rr.setSCont(c);
            if (rr.getSCont() != null)
                break;
        }

        System.out.print("Buyer Name: ");
        rr.setBName(sc.nextLine());
        while (true) {
            System.out.print("Buyer Email: ");
            String e = sc.nextLine();
            rr.setBEm(e);
            if (rr.getBEm() != null)
                break;
        }

        System.out.print("Agree Date: ");
        rr.setADate(sc.nextLine());
        System.out.print("Terms: ");
        rr.setTerm(sc.nextLine());

        while (true) {
            System.out.print("Pay Amt: ");
            if (sc.hasNextDouble()) {
                rr.setPAmt(sc.nextDouble());
                if (rr.getPAmt() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();
        System.out.print("Pay Date: ");
        rr.setPDate(sc.nextLine());

        while (true) {
            System.out.print("Comm Rate: ");
            if (sc.hasNextDouble()) {
                rr.setRate(sc.nextDouble());
                if (rr.getRate() >= 0)
                    break;
            } else
                sc.next();
        }

        rr.calc();
        rr.display();
        sc.close();
    }
}
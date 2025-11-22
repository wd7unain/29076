package pkg29076.q8;

import java.util.Scanner;

public class Main8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryRecord lr = new LibraryRecord();
        System.out.println("--- Q8 Library System ---");

        while (true) {
            System.out.print("Entity ID: ");
            if (sc.hasNextInt()) {
                lr.setId(sc.nextInt());
                if (lr.getId() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();
        System.out.print("Created: ");
        lr.setCreatedDate(sc.nextLine());
        System.out.print("Updated: ");
        lr.setUpdatedDate(sc.nextLine());

        System.out.print("Library Name: ");
        lr.setName(sc.nextLine());
        System.out.print("Location: ");
        lr.setLoc(sc.nextLine());
        while (true) {
            System.out.print("Lib Phone: ");
            String p = sc.nextLine();
            lr.setPh(p);
            if (lr.getPh() != null)
                break;
        }

        System.out.print("Section Name: ");
        lr.setSName(sc.nextLine());
        while (true) {
            System.out.print("Sec Code: ");
            String c = sc.nextLine();
            lr.setCode(c);
            if (lr.getCode() != null)
                break;
        }

        System.out.print("Book Title: ");
        lr.setTitle(sc.nextLine());
        System.out.print("Author: ");
        lr.setAuth(sc.nextLine());
        while (true) {
            System.out.print("ISBN: ");
            String c = sc.nextLine();
            lr.setIsbn(c);
            if (lr.getIsbn() != null)
                break;
        }

        System.out.print("Member Name: ");
        lr.setMName(sc.nextLine());
        while (true) {
            System.out.print("Mem ID: ");
            if (sc.hasNextInt()) {
                lr.setMId(sc.nextInt());
                if (lr.getMId() > 0)
                    break;
            } else
                sc.next();
        }
        while (true) {
            System.out.print("Mem Phone: ");
            String p = sc.nextLine();
            lr.setMPh(p);
            if (lr.getMPh() != null)
                break;
        }

        System.out.print("Borrow Date: ");
        lr.setBDate(sc.nextLine());
        System.out.print("Return Date: ");
        lr.setRDate(sc.nextLine());

        while (true) {
            System.out.print("Fine/Day: ");
            if (sc.hasNextDouble()) {
                lr.setAmt(sc.nextDouble());
                if (lr.getAmt() >= 0)
                    break;
            } else
                sc.next();
        }
        while (true) {
            System.out.print("Days Late: ");
            if (sc.hasNextInt()) {
                lr.setDays(sc.nextInt());
                if (lr.getDays() >= 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();

        System.out.print("Pay Date: ");
        lr.setPDate(sc.nextLine());
        System.out.print("Pay Mode: ");
        lr.setMode(sc.nextLine());

        lr.calc();
        lr.display();
        sc.close();
    }
}
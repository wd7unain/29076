package pkg29076.q9;

import java.util.Scanner;

public class Main9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TicketRecord tr = new TicketRecord();
        System.out.println("--- Q9 Airline System ---");

        while (true) {
            System.out.print("Entity ID: ");
            if (sc.hasNextInt()) {
                tr.setId(sc.nextInt());
                if (tr.getId() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();
        System.out.print("Created: ");
        tr.setCreatedDate(sc.nextLine());
        System.out.print("Updated: ");
        tr.setUpdatedDate(sc.nextLine());

        System.out.print("Airline Name: ");
        tr.setName(sc.nextLine());
        System.out.print("Address: ");
        tr.setAddr(sc.nextLine());
        while (true) {
            System.out.print("Email: ");
            String e = sc.nextLine();
            tr.setEm(e);
            if (tr.getEm() != null)
                break;
        }

        System.out.print("Flight Num: ");
        tr.setFNum(sc.nextLine());
        System.out.print("Dest: ");
        tr.setDest(sc.nextLine());
        System.out.print("Time: ");
        tr.setTime(sc.nextLine());

        System.out.print("Passenger: ");
        tr.setPName(sc.nextLine());
        while (true) {
            System.out.print("Passport: ");
            String p = sc.nextLine();
            tr.setPass(p);
            if (tr.getPass() != null)
                break;
        }
        System.out.print("Nationality: ");
        tr.setNat(sc.nextLine());

        System.out.print("Seat Num: ");
        tr.setSNum(sc.nextInt());
        sc.nextLine();
        while (true) {
            System.out.print("Seat Type (Economy/Business): ");
            String s = sc.nextLine();
            tr.setType(s);
            if (tr.getType() != null)
                break;
        }

        System.out.print("Ticket Num: ");
        tr.setTNum(sc.nextLine());
        while (true) {
            System.out.print("Price: ");
            if (sc.hasNextDouble()) {
                tr.setPrice(sc.nextDouble());
                if (tr.getPrice() > 0)
                    break;
            } else
                sc.next();
        }

        while (true) {
            System.out.print("Bag Weight: ");
            if (sc.hasNextDouble()) {
                tr.setW(sc.nextDouble());
                if (tr.getW() >= 0)
                    break;
            } else
                sc.next();
        }
        while (true) {
            System.out.print("Bag Fee: ");
            if (sc.hasNextDouble()) {
                tr.setFee(sc.nextDouble());
                if (tr.getFee() >= 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();

        System.out.print("Pay Date: ");
        tr.setPDate(sc.nextLine());
        System.out.print("Pay Mode: ");
        tr.setMode(sc.nextLine());

        tr.gen();
        tr.display();
        sc.close();
    }
}
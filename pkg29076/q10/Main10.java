package pkg29076.q10;

import java.util.Scanner;

public class Main10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OrderRecord or = new OrderRecord();
        System.out.println("--- Q10 Shopping System ---");

        while (true) {
            System.out.print("Entity ID: ");
            if (sc.hasNextInt()) {
                or.setId(sc.nextInt());
                if (or.getId() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();
        System.out.print("Created: ");
        or.setCreatedDate(sc.nextLine());
        System.out.print("Updated: ");
        or.setUpdatedDate(sc.nextLine());

        System.out.print("Store Name: ");
        or.setName(sc.nextLine());
        System.out.print("Address: ");
        or.setAddr(sc.nextLine());
        while (true) {
            System.out.print("Email: ");
            String e = sc.nextLine();
            or.setEm(e);
            if (or.getEm() != null)
                break;
        }

        System.out.print("Cat Name: ");
        or.setCName(sc.nextLine());
        while (true) {
            System.out.print("Cat Code: ");
            String c = sc.nextLine();
            or.setCCode(c);
            if (or.getCCode() != null)
                break;
        }

        System.out.print("Prod Name: ");
        or.setPName(sc.nextLine());
        System.out.print("Prod Code: ");
        or.setPCode(sc.nextLine());
        while (true) {
            System.out.print("Price: ");
            if (sc.hasNextDouble()) {
                or.setPrice(sc.nextDouble());
                if (or.getPrice() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();

        System.out.print("Cust Name: ");
        or.setCustName(sc.nextLine());
        System.out.print("Cust Addr: ");
        or.setCustAddr(sc.nextLine());
        while (true) {
            System.out.print("Contact: ");
            String c = sc.nextLine();
            or.setCont(c);
            if (or.getCont() != null)
                break;
        }

        System.out.print("Order Date: ");
        or.setODate(sc.nextLine());
        while (true) {
            System.out.print("Order ID: ");
            String i = sc.nextLine();
            or.setOId(i);
            if (or.getOId() != null)
                break;
        }

        System.out.print("Pay Method: ");
        or.setMethod(sc.nextLine());
        System.out.print("Pay Status: ");
        or.setStatus(sc.nextLine());

        System.out.print("Ship Addr: ");
        or.setSAddr(sc.nextLine());
        while (true) {
            System.out.print("Ship Cost: ");
            if (sc.hasNextDouble()) {
                or.setSCost(sc.nextDouble());
                if (or.getSCost() >= 0)
                    break;
            } else
                sc.next();
        }

        or.calc();
        or.display();
        sc.close();
    }
}
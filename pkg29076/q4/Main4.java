package pkg29076.q4;

import java.util.Scanner;

public class Main4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ReservationRecord rr = new ReservationRecord();
        System.out.println("--- Q4 Hotel ---");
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

        System.out.print("Hotel Name: ");
        rr.setHotelName(sc.nextLine());
        System.out.print("Address: ");
        rr.setAddress(sc.nextLine());
        while (true) {
            System.out.print("Hotel Phone: ");
            String p = sc.nextLine();
            rr.setHotelPhone(p);
            if (rr.getHotelPhone() != null)
                break;
        }
        while (true) {
            System.out.print("Hotel Email: ");
            String e = sc.nextLine();
            rr.setHotelEmail(e);
            if (rr.getHotelEmail() != null)
                break;
        }

        System.out.print("Room Number: ");
        rr.setRoomNumber(sc.nextInt());
        sc.nextLine();
        System.out.print("Room Type: ");
        rr.setRoomType(sc.nextLine());
        while (true) {
            System.out.print("Price/Night: ");
            if (sc.hasNextDouble()) {
                rr.setPrice(sc.nextDouble());
                if (rr.getPrice() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();

        System.out.print("Customer Name: ");
        rr.setCustomerName(sc.nextLine());
        while (true) {
            System.out.print("Cust Email: ");
            String e = sc.nextLine();
            rr.setCustomerEmail(e);
            if (rr.getCustomerEmail() != null)
                break;
        }
        while (true) {
            System.out.print("Cust Contact: ");
            String c = sc.nextLine();
            rr.setContactNumber(c);
            if (rr.getContactNumber() != null)
                break;
        }

        System.out.print("Booking Date: ");
        rr.setDate(sc.nextLine());
        System.out.print("Check In: ");
        rr.setCheckIn(sc.nextLine());
        System.out.print("Check Out: ");
        rr.setCheckOut(sc.nextLine());

        System.out.print("Service Name: ");
        rr.setServiceName(sc.nextLine());
        while (true) {
            System.out.print("Service Cost: ");
            if (sc.hasNextDouble()) {
                rr.setCost(sc.nextDouble());
                if (rr.getCost() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();

        System.out.print("Payment Method: ");
        rr.setMethod(sc.nextLine());
        System.out.print("Payment Date: ");
        rr.setPayDate(sc.nextLine());

        while (true) {
            System.out.print("Room Charge: ");
            if (sc.hasNextDouble()) {
                rr.setRoomCharge(sc.nextDouble());
                if (rr.getRoomCharge() > 0)
                    break;
            } else
                sc.next();
        }
        while (true) {
            System.out.print("Service Charge: ");
            if (sc.hasNextDouble()) {
                rr.setServiceCharge(sc.nextDouble());
                if (rr.getServiceCharge() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();

        while (true) {
            System.out.print("Rating (1-5): ");
            if (sc.hasNextInt()) {
                rr.setRating(sc.nextInt());
                if (rr.getRating() >= 1)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();
        System.out.print("Comments: ");
        rr.setComments(sc.nextLine());

        rr.generateBill();
        rr.display();
        sc.close();
    }
}
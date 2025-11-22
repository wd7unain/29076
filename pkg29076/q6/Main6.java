package pkg29076.q6;

import java.util.Scanner;

public class Main6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AccountRecord ar = new AccountRecord();
        System.out.println("--- Q6 Banking System ---");
        while (true) {
            System.out.print("Entity ID: ");
            if (sc.hasNextInt()) {
                ar.setId(sc.nextInt());
                if (ar.getId() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();
        System.out.print("Created: ");
        ar.setCreatedDate(sc.nextLine());
        System.out.print("Updated: ");
        ar.setUpdatedDate(sc.nextLine());

        System.out.print("Bank Name: ");
        ar.setName(sc.nextLine());
        while (true) {
            System.out.print("Branch Code: ");
            String c = sc.nextLine();
            ar.setCode(c);
            if (ar.getCode() != null)
                break;
        }
        System.out.print("Address: ");
        ar.setAddr(sc.nextLine());

        System.out.print("Acc Num: ");
        ar.setAccNum(sc.nextInt());
        sc.nextLine();
        System.out.print("Acc Type: ");
        ar.setType(sc.nextLine());
        while (true) {
            System.out.print("Balance: ");
            if (sc.hasNextDouble()) {
                ar.setBal(sc.nextDouble());
                if (ar.getBal() >= 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();

        System.out.print("Cust Name: ");
        ar.setCustName(sc.nextLine());
        while (true) {
            System.out.print("Email: ");
            String e = sc.nextLine();
            ar.setEm(e);
            if (ar.getEm() != null)
                break;
        }
        while (true) {
            System.out.print("Phone: ");
            String p = sc.nextLine();
            ar.setPh(p);
            if (ar.getPh() != null)
                break;
        }

        System.out.print("Txn ID: ");
        ar.setTid(sc.nextInt());
        sc.nextLine();
        System.out.print("Txn Type: ");
        ar.setTType(sc.nextLine());
        while (true) {
            System.out.print("Txn Amt: ");
            if (sc.hasNextDouble()) {
                ar.setAmt(sc.nextDouble());
                if (ar.getAmt() > 0)
                    break;
            } else
                sc.next();
        }

        while (true) {
            System.out.print("Deposit: ");
            if (sc.hasNextDouble()) {
                ar.setDepAmt(sc.nextDouble());
                if (ar.getDepAmt() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();
        System.out.print("Dep Date: ");
        ar.setDDate(sc.nextLine());

        while (true) {
            System.out.print("Withdraw: ");
            if (sc.hasNextDouble()) {
                ar.setWAmt(sc.nextDouble());
                if (ar.getWAmt() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();
        System.out.print("With Date: ");
        ar.setWDate(sc.nextLine());

        while (true) {
            System.out.print("Loan Amt: ");
            if (sc.hasNextDouble()) {
                ar.setLAmt(sc.nextDouble());
                if (ar.getLAmt() > 0)
                    break;
            } else
                sc.next();
        }
        while (true) {
            System.out.print("Rate: ");
            if (sc.hasNextDouble()) {
                ar.setRate(sc.nextDouble());
                if (ar.getRate() > 0)
                    break;
            } else
                sc.next();
        }
        while (true) {
            System.out.print("Duration: ");
            if (sc.hasNextDouble()) {
                ar.setDur(sc.nextDouble());
                if (ar.getDur() > 0)
                    break;
            } else
                sc.next();
        }

        while (true) {
            System.out.print("Pay Amt: ");
            if (sc.hasNextDouble()) {
                ar.setPAmt(sc.nextDouble());
                if (ar.getPAmt() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();
        System.out.print("Pay Date: ");
        ar.setPDate(sc.nextLine());

        ar.calculateInterest();
        ar.display();
        sc.close();
    }
}
package pkg29076.q1;

import java.util.Scanner;

public class MainQ1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HospitalRecord hr = new HospitalRecord();
        System.out.println("--- Q1 Hospital Management ---");

        while (true) {
            System.out.print("Entity ID (>0): ");
            if (sc.hasNextInt()) {
                int i = sc.nextInt();
                hr.setId(i);
                if (hr.getId() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();
        while (true) {
            System.out.print("Created Date: ");
            String s = sc.nextLine();
            hr.setCreatedDate(s);
            if (hr.getCreatedDate() != null)
                break;
        }
        while (true) {
            System.out.print("Updated Date: ");
            String s = sc.nextLine();
            hr.setUpdatedDate(s);
            if (hr.getUpdatedDate() != null)
                break;
        }

        System.out.print("Hospital Name: ");
        hr.setHospitalName(sc.nextLine());
        System.out.print("Hospital Address: ");
        hr.setAddress(sc.nextLine());
        while (true) {
            System.out.print("Hospital Phone (10 digits): ");
            String p = sc.nextLine();
            hr.setPhoneNumber(p);
            if (hr.getPhoneNumber() != null)
                break;
        }

        while (true) {
            System.out.print("Hospital Email: ");
            String s = sc.nextLine();
            hr.setHospitalEmail(s);
            if (hr.getHospitalEmail() != null)
                break;
        }

        System.out.print("Dept Name: ");
        hr.setDepartmentName(sc.nextLine());
        while (true) {
            System.out.print("Dept Code (>=3 chars): ");
            String s = sc.nextLine();
            hr.setDepartmentCode(s);
            if (hr.getDepartmentCode() != null)
                break;
        }

        System.out.print("Doctor Name: ");
        hr.setDoctorName(sc.nextLine());
        while (true) {
            System.out.print("Specialization: ");
            String s = sc.nextLine();
            hr.setSpecialization(s);
            if (hr.getSpecialization() != null)
                break;
        }
        while (true) {
            System.out.print("Doctor Email: ");
            String s = sc.nextLine();
            hr.setDoctorEmail(s);
            if (hr.getDoctorEmail() != null)
                break;
        }
        while (true) {
            System.out.print("Doctor Phone: ");
            String p = sc.nextLine();
            hr.setDoctorPhone(p);
            if (hr.getDoctorPhone() != null)
                break;
        }

        System.out.print("Nurse Name: ");
        hr.setNurseName(sc.nextLine());
        while (true) {
            System.out.print("Nurse Shift (Day/Night): ");
            String s = sc.nextLine();
            hr.setShift(s);
            if (hr.getShift() != null)
                break;
        }
        while (true) {
            System.out.print("Nurse Experience: ");
            if (sc.hasNextInt()) {
                int e = sc.nextInt();
                hr.setYearsOfExperience(e);
                if (hr.getYearsOfExperience() >= 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();

        System.out.print("Patient Name: ");
        hr.setPatientName(sc.nextLine());
        while (true) {
            System.out.print("Patient Age: ");
            if (sc.hasNextInt()) {
                int a = sc.nextInt();
                hr.setAge(a);
                if (hr.getAge() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();
        while (true) {
            System.out.print("Patient Gender (Male/Female/Other): ");
            String s = sc.nextLine();
            hr.setGender(s);
            if (hr.getGender() != null)
                break;
        }
        while (true) {
            System.out.print("Patient Contact: ");
            String c = sc.nextLine();
            hr.setContactNumber(c);
            if (hr.getContactNumber() != null)
                break;
        }

        while (true) {
            System.out.print("Admission Date: ");
            String s = sc.nextLine();
            hr.setAdmissionDate(s);
            if (hr.getAdmissionDate() != null)
                break;
        }
        System.out.print("Room Number: ");
        hr.setRoomNumber(sc.nextInt());
        while (true) {
            System.out.print("Room Charges: ");
            if (sc.hasNextDouble()) {
                double d = sc.nextDouble();
                hr.setRoomCharges(d);
                if (d > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();

        System.out.print("Diagnosis: ");
        hr.setDiagnosis(sc.nextLine());
        System.out.print("Treatment Given: ");
        hr.setTreatmentGiven(sc.nextLine());
        while (true) {
            System.out.print("Treatment Cost: ");
            if (sc.hasNextDouble()) {
                double d = sc.nextDouble();
                hr.setTreatmentCost(d);
                if (d > 0)
                    break;
            } else
                sc.next();
        }

        while (true) {
            System.out.print("Doctor Fee: ");
            if (sc.hasNextDouble()) {
                double d = sc.nextDouble();
                hr.setDoctorFee(d);
                if (d > 0)
                    break;
            } else
                sc.next();
        }
        while (true) {
            System.out.print("Medicine Cost: ");
            if (sc.hasNextDouble()) {
                double d = sc.nextDouble();
                hr.setMedicineCost(d);
                if (d > 0)
                    break;
            } else
                sc.next();
        }

        hr.generateBill();
        hr.printDetails();
        sc.close();
    }
}
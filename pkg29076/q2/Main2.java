package pkg29076.q2;

import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentRecord sr = new StudentRecord();
        System.out.println("--- Q2 School System ---");

        while (true) {
            System.out.print("Entity ID: ");
            if (sc.hasNextInt()) {
                sr.setId(sc.nextInt());
                if (sr.getId() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();
        System.out.print("Created Date: ");
        sr.setCreatedDate(sc.nextLine());
        System.out.print("Updated Date: ");
        sr.setUpdatedDate(sc.nextLine());

        System.out.print("School Name: ");
        sr.setSchoolName(sc.nextLine());
        System.out.print("School Address: ");
        sr.setAddress(sc.nextLine());
        while (true) {
            System.out.print("School Phone: ");
            String p = sc.nextLine();
            sr.setPhoneNumber(p);
            if (sr.getPhoneNumber() != null)
                break;
        }
        while (true) {
            System.out.print("School Email: ");
            String e = sc.nextLine();
            sr.setSchoolEmail(e);
            if (sr.getSchoolEmail() != null)
                break;
        }

        System.out.print("Dept Name: ");
        sr.setDepartmentName(sc.nextLine());
        while (true) {
            System.out.print("Dept Code: ");
            String c = sc.nextLine();
            sr.setDepartmentCode(c);
            if (sr.getDepartmentCode() != null)
                break;
        }

        System.out.print("Teacher Name: ");
        sr.setTeacherName(sc.nextLine());
        System.out.print("Subject: ");
        sr.setSubject(sc.nextLine());
        while (true) {
            System.out.print("Teacher Email: ");
            String e = sc.nextLine();
            sr.setTeacherEmail(e);
            if (sr.getTeacherEmail() != null)
                break;
        }
        while (true) {
            System.out.print("Teacher Phone: ");
            String p = sc.nextLine();
            sr.setTeacherPhone(p);
            if (sr.getTeacherPhone() != null)
                break;
        }

        System.out.print("Student Name: ");
        sr.setStudentName(sc.nextLine());
        while (true) {
            System.out.print("Roll Number: ");
            if (sc.hasNextInt()) {
                int r = sc.nextInt();
                sr.setRollNumber(r);
                if (sr.getRollNumber() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();
        System.out.print("Grade: ");
        sr.setGrade(sc.nextLine());
        while (true) {
            System.out.print("Student Contact: ");
            String c = sc.nextLine();
            sr.setContactNumber(c);
            if (sr.getContactNumber() != null)
                break;
        }

        System.out.print("Course Name: ");
        sr.setCourseName(sc.nextLine());
        System.out.print("Course Code: ");
        sr.setCourseCode(sc.nextLine());
        while (true) {
            System.out.print("Credit Hours: ");
            if (sc.hasNextInt()) {
                sr.setCreditHours(sc.nextInt());
                if (sr.getCreditHours() > 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();

        System.out.print("Exam Name: ");
        sr.setExamName(sc.nextLine());
        System.out.print("Exam Date: ");
        sr.setExamDate(sc.nextLine());
        while (true) {
            System.out.print("Max Marks: ");
            if (sc.hasNextDouble()) {
                sr.setMaxMarks(sc.nextDouble());
                if (sr.getMaxMarks() > 0)
                    break;
            } else
                sc.next();
        }
        while (true) {
            System.out.print("Obtained Marks: ");
            if (sc.hasNextDouble()) {
                sr.setObtainedMarks(sc.nextDouble());
                if (sr.getObtainedMarks() >= 0)
                    break;
            } else
                sc.next();
        }
        sc.nextLine();
        System.out.print("Remarks: ");
        sr.setRemarks(sc.nextLine());

        while (true) {
            System.out.print("Tuition Fee: ");
            if (sc.hasNextDouble()) {
                sr.setTuitionFee(sc.nextDouble());
                if (sr.getTuitionFee() > 0)
                    break;
            } else
                sc.next();
        }
        while (true) {
            System.out.print("Exam Fee: ");
            if (sc.hasNextDouble()) {
                sr.setExamFee(sc.nextDouble());
                if (sr.getExamFee() > 0)
                    break;
            } else
                sc.next();
        }

        sr.calculateAverageMarks();
        sr.display();
        sc.close();
    }
}
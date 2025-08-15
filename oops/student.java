package oops;

import java.util.*;

public class student {
    static String clgname = "VGNT";
    int rollno;
    String name;

    student(int rollno, String name) {
        this.rollno = rollno;
        this.name = name;
    }

    public void display() {
        System.out.println("roll no: " + rollno + "\nname: " + name + "\nclgname" + clgname);
        System.out.println("_______________");
    }

    public static void main(String[] args) {
        // student suresh = new student(1, "suresh");
        // student ramesh = new student(1, "ramesh");
        // suresh.display();
        // ramesh.display();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the no of students :");

        int n = Integer.parseInt(sc.nextLine());
        List<student> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.println("enter the  name of student ");
            String name = sc.nextLine();
            System.out.println("enter the  rollno of student ");
            int rollno = Integer.parseInt(sc.nextLine());
            list.add(new student(rollno, name));
        }

        Collections.sort(list, new Comparator<student>() {
            public int compare(student s1, student s2) {
                return Integer.compare(s1.rollno, s2.rollno);
            }
        });

        for (student s : list) {
            s.display();
        }

    }
}

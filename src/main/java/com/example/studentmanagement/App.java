package com.example.studentmanagement;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n1.Insert");
            System.out.println("2.Find");
            System.out.println("3.Update");
            System.out.println("4.Delete");
            System.out.println("5.DisplayAll");
            System.out.println("6.Exit");
            System.out.print("Enter your Choice: ");

            int c = sc.nextInt();

            switch (c) {

                case 1:
                    Student s = new Student();

                    System.out.print("Enter Id: ");
                    s.setId(sc.nextInt());

                    System.out.print("Enter Name: ");
                    s.setName(sc.next());

                    System.out.print("Enter Email: ");
                    s.setEmail(sc.next());

                    System.out.print("Enter Course: ");
                    s.setCourse(sc.next());

                    System.out.print("Enter Age: ");
                    s.setAge(sc.nextInt());

                    dao.insert(s);
                    System.out.println("Student enrolled successfully.");
                    break;

                case 2:
                    System.out.print("Enter Student ID to Find: ");
                    int id = sc.nextInt();

                    Student p = dao.find(id);

                    if (p != null) {
                        System.out.println(
                                p.getId() + " " +
                                p.getName() + " " +
                                p.getEmail() + " " +
                                p.getCourse() + " " +
                                p.getAge()
                        );
                        System.out.println("Student found successfully.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Id to update: ");
                    int id1 = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new Name: ");
                    String name = sc.next();

                    System.out.print("Enter new Email: ");
                    String email = sc.next();

                    System.out.print("Enter new Course: ");
                    String course = sc.next();

                    System.out.print("Enter new Age: ");
                    int age = sc.nextInt();

                    dao.update(id1, name, email, course, age);
                    break;

                case 4:
                    System.out.print("Enter Student ID to Delete: ");
                    id = sc.nextInt();

                    dao.delete(id);
                    break;

                case 5:
                    dao.displayAll();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
package org.example;

import beans.Employee;
import SpringConfigurations.SpringConfig;
import Dao.EmployeeDao;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.List;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);
        EmployeeDao dao = new EmployeeDao(jdbcTemplate);
        Scanner sc = new Scanner(System.in);
        int rollNo;
        String name;
        float marks;

        while (true) {
            System.out.println("\n========EMPLOYEE MENU=======");
            System.out.println("1. Insert Employee");
            System.out.println("2. Update Employee (name & marks)");
            System.out.println("3. Delete Employee");
            System.out.println("4. Fetch All Employees");
            System.out.println("5. Fetch Specific Employee");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1 -> { // Insert
                    System.out.print("Enter Roll No: ");
                    rollNo = sc.nextInt();
                    sc.nextLine(); // clear buffer

                    System.out.print("Enter Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    marks = sc.nextFloat();

                    Employee newEmp = new Employee(rollNo, name, marks);
                    int inserted = dao.insert(newEmp);
                    System.out.println(inserted > 0 ? "Employee inserted ✅" : "Insert failed ❌");
                }

                case 2 -> { // Update
                    System.out.print("Enter Roll No to update: ");
                    rollNo = sc.nextInt();
                    sc.nextLine(); // clear buffer

                    // Fetch existing employee
                    List<Employee> empList = dao.getAll();
                    Employee existingEmp = null;
                    for (Employee e : empList) {
                        if (e.getRollNo() == rollNo) {
                            existingEmp = e;
                            break;
                        }
                    }

                    if (existingEmp == null) {
                        System.out.println("Employee with Roll No " + rollNo + " does not exist ❌");
                        break;
                    }

                    System.out.println("Existing Name: " + existingEmp.getName() + ", Marks: " + existingEmp.getMarks());
                    System.out.print("Enter new Name (or press Enter to keep existing): ");
                    String newName = sc.nextLine();
                    if (newName.isEmpty()) newName = existingEmp.getName();

                    System.out.print("Enter new Marks: ");
                     marks = sc.nextFloat();

                    Employee updatedEmp = new Employee(rollNo, newName, marks);
                    int updated = dao.update(updatedEmp);
                    System.out.println(updated > 0 ? "Employee updated ✅" : "Update failed ❌");
                }

                case 3 -> { // Delete
                    System.out.print("Enter Roll No to delete: ");
                    rollNo = sc.nextInt();
                    int deleted = dao.delete(rollNo);
                    System.out.println(deleted > 0 ? "Employee deleted ✅" : "Delete failed ❌");
                }

                case 4-> { // Fetch All
                    List<Employee> allEmps = dao.getAll();
                    if (allEmps.isEmpty()) {
                        System.out.println("No employees found ❌");
                    } else {
                        System.out.println("\nRollNo | Name | Marks");
                        System.out.println("---------------------------");
                        for (Employee e : allEmps) {
                            System.out.println(e.getRollNo() + " | " + e.getName() + " | " + e.getMarks());
                        }
                    }
                }

                case 5-> { // Fetch Specific
                    System.out.print("Enter Roll No to fetch: ");
                    rollNo = sc.nextInt();
                    List<Employee> empList = dao.getAll();
                    Employee specificEmp = null;
                    for (Employee e : empList) {
                        if (e.getRollNo() == rollNo) {
                            specificEmp = e;
                            break;
                        }
                    }

                    if (specificEmp == null) {
                        System.out.println("Employee with Roll No " + rollNo + " does not exist ❌");
                    } else {
                        System.out.println("Employee Details:");
                        System.out.println("Roll No: " + specificEmp.getRollNo());
                        System.out.println("Name: " + specificEmp.getName());
                        System.out.println("Marks: " + specificEmp.getMarks());
                    }
                }

                case 6-> { // Exit
                    System.out.println("Exiting... 👋");
                    sc.close();
                    System.exit(0);
                }

                default-> System.out.println("Invalid choice ❌");
            }
        }


    }
}
/*
        Employee emp = new Employee();
        emp.setRollNo(1);
        emp.setName("Rahul");
        emp.setMarks(85);

        dao.insert(emp);

        List<Employee> list = dao.getAll();
        for (Employee e : list) {
            System.out.println(e.getRollNo() + " " + e.getName() + " " + e.getMarks());
        }
 */
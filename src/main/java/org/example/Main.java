package org.example;

import Dao.EmployeeDao;
import Mapper.EmployeeRowMapper;
import SpringConfigurations.SpringConfig;
import beans.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);
        int rollNo;
        String name;
        float marks;
        int choice;


        Scanner sc;
        do {
            System.out.println("********** Employee Management System **********");
            System.out.println("1. Insert Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. read Employee");
            System.out.println("5. Exit");
            sc = new Scanner(System.in);
            System.out.println("----------------------------------------------------");
            System.out.print("Enter your choice:");
            choice = sc.nextInt();
            switch (choice) {

                // INSERT-----------------------------------------------------------------------------------------------
                case 1 -> {

                    try {
                        System.out.println("Enter Roll No: ");
                        rollNo = sc.nextInt();
                    }catch (InputMismatchException e){
                        System.out.println("Invalid input for Roll No. Please enter an integer value.");
                        sc.nextLine(); // clear the invalid input and buffer
                        continue;
                    }
                    sc.nextLine(); // consume the newline character
                    System.out.println("Enter Name: ");
                    name = sc.nextLine();

                    try{
                        System.out.println("Enter Marks: ");
                        marks = sc.nextFloat();
                        if(marks<0 || marks>100){
                            System.out.println("Marks should be between 0 and 100. Please enter valid marks.");
                            continue;
                        }
                    }catch (InputMismatchException e){
                        System.out.println("Invalid input for Marks. Please enter a numeric value.");
                        sc.nextLine(); // clear the invalid input and buffer
                        continue;
                    }
                    String sql ="INSERT INTO EMPLOYEE (rollNO, name, marks) VALUES (?, ?, ?)";
                    int result = jdbcTemplate.update(sql, rollNo, name, marks);
                    System.out.println(result > 0 ? "Employee inserted successfully ✅" : "Insertion failed ❌");
                }

                // UPDATE-----------------------------------------------------------------------------------------------
                case 2 -> {
                    System.out.println("Enter Roll No: ");
                    rollNo = sc.nextInt();

                    // Check if employee exists
                    String checkSql = "SELECT * FROM EMPLOYEE WHERE rollNO = ?";
                    List<Employee> emplist= jdbcTemplate.query(checkSql, new EmployeeRowMapper(), rollNo);
                    //Integer count = emplist.size();
                  if(emplist.isEmpty()){
                        System.out.println("Employee with Roll No " + rollNo + " does not exist ❌");
                        break; // Exit the update case if employee does not exist
                  }
                  Employee existingEmployee = emplist.get(0);
                  System.out.println("Existing Employee Details: ");
                  System.out.println("Roll No: " + existingEmployee.getRollNo());
                  System.out.println("Name: " + existingEmployee.getName());
                  System.out.println("Marks: " + existingEmployee.getMarks());

                  //get new values based on rollNo and update only those fields which are provided by user
                    sc.nextLine(); // consume the newline character
                    System.out.println("Enter New Name (leave blank to keep unchanged): ");
                    String newName = sc.nextLine();
                    if (newName.isEmpty()) {
                        newName = existingEmployee.getName(); // keep old name if input is empty
                    }
                    if (!newName.isBlank()) {
                        String sql ="UPDATE EMPLOYEE SET name = ? WHERE rollNO = ?";
                        int result = jdbcTemplate.update(sql, newName, rollNo);
                        System.out.println(result > 0 ? "Employee updated successfully ✅" : "Update failed ❌");
                    }
                    System.out.println("Enter New Marks: ");
                    marks = sc.nextFloat();

                    String updateSql ="UPDATE EMPLOYEE SET name=?,marks = ? WHERE rollNO = ?";
                    int result = jdbcTemplate.update(updateSql, newName,marks, rollNo);
                    System.out.println(result > 0 ? "Employee updated successfully ✅" : "Update failed ❌");
                }

                // DELETE-----------------------------------------------------------------------------------------------
                case 3 -> {
                    System.out.println("Enter Roll No: ");
                    rollNo = sc.nextInt();

                    String sql ="DELETE FROM EMPLOYEE WHERE rollNO = ?";
                    System.out.print("Are you sure you want to delete? (yes/no): ");
                    String confirm = sc.next();
                    if (!confirm.equalsIgnoreCase("yes")) {
                        System.out.println("Deletion cancelled.");
                        break;
                    }

                    int result = jdbcTemplate.update(sql, rollNo);
                    System.out.println(result > 0 ? "Employee deleted successfully ✅" : "Delete failed ❌");
                }

                // READ-------------------------------------------------------------------------------------------------
                case 4 -> {
                    System.out.println("fetch all employees or specific employee? (all/specific): ");
                    String fetchChoice = sc.next();
                    if(fetchChoice.equalsIgnoreCase("all")){
                        String sql = "SELECT * FROM EMPLOYEE";
                        List<Employee> list = jdbcTemplate.query(sql, new EmployeeRowMapper());
                        if (list.isEmpty()) {
                            System.out.println("No employees found ❌");
                        } else {
                            System.out.println("\nRollNo    |    Name   |    Marks");
                            System.out.println("------------------------------------------------");
                            for (Employee e : list) {
                                System.out.println(e.getRollNo() + " | " + e.getName() + " | " + e.getMarks());
                             }
                            System.out.println("------------------------------------------------");
                          }
                    }else if(fetchChoice.equalsIgnoreCase("specific")){
                        System.out.println("Enter Roll No: ");
                        rollNo = sc.nextInt();
                        String sql = "SELECT * FROM EMPLOYEE WHERE rollNO = ?";
                        List<Employee> list = jdbcTemplate.query(sql, new EmployeeRowMapper(), rollNo);
                        if (list.isEmpty()) {
                            System.out.println("Employee with Roll No " + rollNo + " does not exist ❌");
                        }else{
                            System.out.println("\nRollNo | Name | Marks");
                            System.out.println("-----------------------------------");
                            for (Employee e : list) {
                                System.out.println(e.getRollNo() + " | " + e.getName() + " | " + e.getMarks());
                            }
                        }
                    }else{
                        System.out.println("Invalid choice. Please enter 'all' or 'specific'.");
                    }
                }
                case 5 -> System.out.println("Exiting Employee Management System. Goodbye! 👋");
                default -> System.out.println("Invalid choice. Please try again. ❌");
            }

        } while (choice != 5);

        sc.close();

    }
}




/*---------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Roll No:");
        rollNo = sc.nextInt();
        System.out.println("Enter Name:");
        name = sc.next();
        System.out.println("Enter Age:");
        marks = sc.nextFloat();
//insert operation using jdbc template----------------------------------------------------------------------------------------------------------
        String sql = "INSERT INTO EMPLOYEE (?, ?, ?)";
        System.out.println("Executing query: " + sql);

        //update method returns number of rows affected and we are storing it in result variable
        int result = jdbcTemplate.update(sql, rollNo, name, marks);
        if (result > 0) {
            System.out.println("A new record is inserted successfully😍😍.");
        } else {
            System.out.println("Insertion failed.😒😒");
        }
        System.out.println("Number of records inserted: " + result);

//update operation using jdbc template--------------------------------------------------------------------------------------------------------
        String updateSql = "UPDATE EMPLOYEE SET marks = ? WHERE rollNO = ?";
        System.out.println("Executing query: " + updateSql);
        int updateResult = jdbcTemplate.update(updateSql, marks, rollNo);
        if (updateResult > 0) {
            System.out.println("Record updated successfully????.👍👍");
        } else {
            System.out.println("Update failed.????👎👎");
        }
        System.out.println("Number of records updated: " + updateResult);
//Delete operation using  jdbctemplate---------------------------------------------------------------------------------------------------------
        String deleteSql = "DELETE FROM EMPLOYEE WHERE rollNO = ?";
        System.out.println("Executing query: " + deleteSql);
        int deleteResult = jdbcTemplate.update(deleteSql, rollNo);
        if (deleteResult > 0) {
            System.out.println("Record deleted successfully????.??👍👍");
        } else {
            System.out.println("Deletion failed.???????? 😣😣");
        }
        System.out.println("Number of records deleted: " + deleteResult);

//select operation using jdbctemplate----------------------------------------------------------------------------------------------------------
        String selectSql = "SELECT * FROM EMPLOYEE";
        System.out.println("Executing query: " + selectSql);

        /*
           jdbcTemplate.query(selectSql, (rs) -> {
            while (rs.next()) {
                System.out.println("Roll No: " + rs.getInt("rollNO"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Marks: " + rs.getFloat("marks"));
                System.out.println("-----------------------------------------");
            }
        });
         */


  /*
        List<Employee>list=jdbcTemplate.query(selectSql,new EmployeeRowMapper());
       //     System.out.println("|RollNo|----------|Name|----------|Marks|");
        for(Employee e:list){
          //System.out.println(e.getRollNo()+" "+e.getName()+" "+e.getMarks());
          //System.out.println("| "+e.getRollNo()+"    |   "+e.getName()+"   |   "+e.getMarks()+"   |");
            System.out.println("Roll No: " + e.getRollNo());
            System.out.println("Name: " + e.getName());
            System.out.println("Marks: " + e.getMarks());
            System.out.println("-----------------------------------------");
        }

//select operation-2 use positional  parameters------------------------------------------------------------------------------------------------
        String selectSql2 = "SELECT * FROM EMPLOYEE WHERE rollNO = ?";
        System.out.println("Executing query: " + selectSql2);

        List<Employee> list2 = jdbcTemplate.query(selectSql2, new EmployeeRowMapper(), rollNo);
        for (Employee e : list2) {
            System.out.println("Roll No: " + e.getRollNo());
            System.out.println("Name: " + e.getName());
            System.out.println("Marks: " + e.getMarks());
            System.out.println("-----------------------------------------");
        }
//select operation using positional parameters without using list to fetch only particular record-----------------------------------------------

        String selectSql3 = "SELECT * FROM EMPLOYEE WHERE rollNO = ?";
        System.out.println("Executing query: " + selectSql3);

        Employee emp = jdbcTemplate.queryForObject(selectSql3, new EmployeeRowMapper(), rollNo);
            System.out.println("Roll No: " + emp.getRollNo());
            System.out.println("Name: " + emp.getName());
            System.out.println("Marks: " + emp.getMarks());
            System.out.println("-----------------------------------------");

*/


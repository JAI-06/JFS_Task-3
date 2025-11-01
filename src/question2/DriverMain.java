package question2;

import java.util.Scanner;

public class DriverMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input Employee details
        System.out.println("Enter Employee Details:");
        System.out.print("Employee ID: ");
        int empId = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Monthly Salary: ");
        double salary = sc.nextDouble();

        Employee emp = new Employee(empId, name, salary);
        double empTax = emp.calcTax();

        // Input Product details
        System.out.println("\nEnter Product Details:");
        System.out.print("Product ID: ");
        int pid = sc.nextInt();
        System.out.print("Unit Price: ");
        double price = sc.nextDouble();
        System.out.print("Quantity: ");
        int qty = sc.nextInt();
        Product product = new Product(pid, price, qty);
        double prodTax = product.calcTax();

        // Display results
        System.out.println("\n===== Tax Details =====");
        System.out.println(emp);
        System.out.printf("Income Tax on yearly salary: ₹%.2f\n", empTax);

        System.out.println("\n" + product);
        System.out.printf("Sales Tax on one unit: ₹%.2f\n", prodTax);


    }
    }
 /*   Input
Enter Employee Details:
Employee ID: 101
Name: John
Monthly Salary: 40000

Enter Product Details:
Product ID: 501
Unit Price: 1000
Quantity: 5

OUTPUT
===== Tax Details =====
Employee ID: 101, Name: John, Monthly Salary: 40000.0
Income Tax on yearly salary: ₹50400.00

Product ID: 501, Price: 1000.0, Quantity: 5
Sales Tax on one unit: ₹70.00*/
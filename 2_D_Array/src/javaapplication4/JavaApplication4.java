package javaapplication4;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
//12.Arithmetic, Smallest and Largest) Write an application that inputs three integers from the user and displays the sum, average, product, smallest and largest of the numbers. 
//[Note: The calculation of the average in this exercise should result in an integer representation of the average. So, if the sum of the values is 7, the average should be 2, not 2.3333….] 
import java.util.Scanner;

public class JavaApplication4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] salaryRanges = new int[9]; // 9 counters for salary ranges
        double grossSales;

        System.out.println("Enter salesperson's gross sales (or -1 to finish): ");

        while (true) {
            System.out.print("Gross sales: ");
            grossSales = sc.nextDouble();

            if (grossSales == -1) break; // stop if user enters -1

            // calculate weekly salary
            double salary = 200 + 0.09 * grossSales;

            // truncate to integer
            int intSalary = (int) salary;

            // determine salary range
            if (intSalary >= 1000)
                salaryRanges[8]++;
            else
                salaryRanges[(intSalary - 200) / 100]++; // integer division
        }

        // display the results in tabular format
        System.out.println("\nSalary Range\t\tNumber of Salespeople");
        System.out.println("------------------------------------------");
        System.out.printf("$200–299\t\t\t%d%n", salaryRanges[0]);
        System.out.printf("$300–399\t\t\t%d%n", salaryRanges[1]);
        System.out.printf("$400–499\t\t\t%d%n", salaryRanges[2]);
        System.out.printf("$500–599\t\t\t%d%n", salaryRanges[3]);
        System.out.printf("$600–699\t\t\t%d%n", salaryRanges[4]);
        System.out.printf("$700–799\t\t\t%d%n", salaryRanges[5]);
        System.out.printf("$800–899\t\t\t%d%n", salaryRanges[6]);
        System.out.printf("$900–999\t\t\t%d%n", salaryRanges[7]);
        System.out.printf("$1000 and over\t\t%d%n", salaryRanges[8]);

        sc.close();
    }
}



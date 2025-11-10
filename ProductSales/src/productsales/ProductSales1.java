/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package productsales;

import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class ProductSales1 {
   
   
    public static void main(String[] args) {
        
        int[][] productSales = {
            {300,150,700},
            {250,200,600}
        };
       ProductSales calculator = new ProductSales();
       
     int overallTotal = calculator. TotalSales(productSales);
     double overallAverage = calculator.AverageSales(productSales);
     int overallMax = calculator.MaxSale(productSales);
      int overallMin = calculator.MinSale(productSales);
      
      System.out.println("PRODUCT SALES REPORT - 2025");
      System.out.println("---------------------------------");
      System.out.printf("Total Sales: %d%n", overallTotal);
      System.out.printf("Average Sales: %.0f%n", overallAverage);
      System.out.printf("Maximum Sales: %d%n", overallMax);
       System.out.printf("Minimum Sales: %d%n", overallMin);
      
      
    }
    
}

 class ProductSales{
    public int TotalSales(int[][] productSales){
    int total = 0;
    for (int[] year : productSales){
        for (int sales : year) {
            total += sales;
        }
    }
    return total;
    }
    
    public double AverageSales(int[][] productSales) {
    int total =  TotalSales(productSales);
    int quarters = productSales.length * productSales[0].length;
    return(double) total / quarters;
  }
    
    public int MaxSale(int[][] productSales){
    int max = Integer.MIN_VALUE;
    for (int[] year : productSales) {
    for (int sales : year) {
        if (sales > max) max = sales;
    }
    }
    return max;
    }

    public int MinSale(int[][] productSales){
        int min = Integer.MAX_VALUE;
        for(int[] year: productSales) {
            for(int sales : year){
                if (sales < min) min = sales;
            }
        }
     return min;
    }
    
}
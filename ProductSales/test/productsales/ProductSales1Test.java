/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package productsales;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author lab_services_student
 */
public class ProductSales1Test {
     ProductSales calculator = new ProductSales();
     
    @Test
    public void CalculateTotalSales_ReturnsTotalSales() {
        int[][] salesData = {{300, 150, 700}, {250, 200, 600}};
        int expected = 2200;
        assertEquals(expected,calculator.TotalSales(salesData));
    }
    
   @Test
    public void CalculateOverallAverage_ReturnsAverageSales() {
        int[][] salesData = {{300, 150, 700}, {250, 200, 600}};
        double expected = 366.67;  // 2200 / 6
        assertEquals(expected, calculator.AverageSales(salesData), 0.01);
    }
}

    
    
 

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.mycompany.supp_exam.Calculation;
/**
 *
 * @author Heave
 */
public class Question_2_Tests {
    
    @Test
    public void GetDiscount_WithValidData_ReturnsCorrectValue(){
        Calculation calc = new Calculation();
        
        assertEquals(50, calc.GetDiscount(1000));
    }
    
    @Test
    public void GetTotal_WithValidData_ReturnsCorrectValue(){
        Calculation calc = new Calculation();
        calc.GetVat(1000);
        calc.GetDiscount(1000);
        assertEquals(1100, calc.GetTotal(1000));
    }
}

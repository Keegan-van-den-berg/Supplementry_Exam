/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.mycompany.supp_exam.GardenService;
/**
 *
 * @author Heave
 */
public class Question_1_Tests {

    @Test
    public void GetTotalCustomers_ReturnsCorrectValue(){
        GardenService service = new GardenService();
        
        assertEquals(326, service.GetTotalCustomers());
    }
    
    @Test
    public void GetMostCustomersByMonth_ReturnsCorrectValue(){
        GardenService service = new GardenService();
        
        assertEquals("June", service.GetMostCustomersByMonth());
    }
    
    
}

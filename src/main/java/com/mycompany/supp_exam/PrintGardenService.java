/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.supp_exam;

/**
 *
 * @author Heave
 */
public class PrintGardenService extends GardenService{
    GardenService garden = new GardenService();
    
    public String PrintTotal(){
        int total = garden.GetTotalCustomers();
        String message = "TOTAL CUSTOMERS: " + total;
        
        return message;
    }
    public String PrintAverage(){
        double average = garden.GetAverageCustomers();
        String message = "AVERAGE CUSTOMERS: " + average;
        
        return message;
    }
    public String PrintMostCustomers(){
        String month = garden.GetMostCustomersByMonth();
        
        String message = "MOST CUSTOMERS BY MONTH: " + month;
        return message;
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.supp_exam;

/**
 *
 * @author Heave
 */
public class GardenService implements IGardenService{
    String[] arrMonths = {"January", "Febuary", "March", "April", "May", "June"};  
    int[] arrCustomers = {90, 15, 50, 25, 55, 91};
    
    @Override
    public int GetTotalCustomers(){
        int total = 0;
        for (int i = 0; i < arrCustomers.length; i++){
            total += arrCustomers[i];
        }
        
        return total;
    }
    
    @Override
    public double GetAverageCustomers(){
        int total = 0;
        int count = 0;
        double average = 0;
        for (int i = 0; i < arrCustomers.length; i++){
            total += arrCustomers[i];
            count++;
        }
        
        average = total / count;
        
        return average;
    }
    
    @Override
    public String GetMostCustomersByMonth(){
        int max = 0;
        int temp = 0;
        int index = 0;
        max = arrCustomers[0];
        for (int i = 0; i < arrCustomers.length; i++){
            temp = arrCustomers[i];
            if (temp > max){
                max = temp;
                index = i;
            }
        }
        
        String month = arrMonths[index];
        return month;
    }
}

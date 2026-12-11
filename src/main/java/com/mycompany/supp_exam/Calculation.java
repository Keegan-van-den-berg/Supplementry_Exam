/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.supp_exam;

/**
 *
 * @author Heave
 */
public class Calculation implements ICalculation{
    public double vat;
    public double discount;
    @Override
    public double GetVat(int price){
        vat = price * 0.15;
        return vat;
    }
    
    @Override
    public double GetDiscount(int price){
        discount = price * 0.05;
        return discount;
    }
    
    @Override
    public double GetTotal(int price){
        double total = (price - discount) + vat;
        return total;
    }
}

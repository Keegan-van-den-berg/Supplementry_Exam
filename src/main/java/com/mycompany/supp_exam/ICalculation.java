/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.supp_exam;

/**
 *
 * @author Heave
 */
public interface ICalculation {
    double GetVat(int price);
    double GetDiscount(int price);
    double GetTotal(int price);
}

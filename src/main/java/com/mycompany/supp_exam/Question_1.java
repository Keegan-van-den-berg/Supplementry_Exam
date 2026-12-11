/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.supp_exam;

/**
 *
 * @author Heave
 */
public class Question_1 extends PrintGardenService{
    public static void main(String[] args) {
        PrintGardenService print = new PrintGardenService();
        
        System.out.println("GARDEN SERVICE REPORT - 2026"
                + "\n"
                + "\n********************************"
                + "\n" + print.PrintTotal()
                + "\n" + print.PrintAverage()
                + "\n" + print.PrintMostCustomers());
    }
}

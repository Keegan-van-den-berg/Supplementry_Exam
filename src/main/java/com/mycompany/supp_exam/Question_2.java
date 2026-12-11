package com.mycompany.supp_exam;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Heave
 */
import javax.swing.*;
import java.awt.*;
import java.nio.file.*;
import java.io.*;
public class Question_2 extends Calculation{
    public static void main(String[] args) {
        JFrame frame = new JFrame("Garden Service");
        frame.setSize(300, 300);
        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        //Menu Bar
        JMenuBar menuBar = new JMenuBar();
        frame.setJMenuBar(menuBar);
        
        JMenu mFile = new JMenu("File");
        JMenuItem btnExit = new JMenuItem("Exit");
        mFile.add(btnExit);
        
        JMenu mTools = new JMenu("Tools");
        JMenuItem btnMProcess = new JMenuItem("Process");
        JMenuItem btnClear = new JMenuItem("Clear");
        
        mTools.add(btnMProcess);
        mTools.add(btnClear);
        
        menuBar.add(mFile);
        menuBar.add(mTools);
        
        btnExit.addActionListener(e -> {
            System.exit(0);
        });
        
        //Customer Panel
        JPanel pnlCustomer = new JPanel();
        pnlCustomer.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        
        JLabel lblCustName = new JLabel("Customer Name: ");
        pnlCustomer.add(lblCustName);
        
        JTextField txtCustName = new JTextField();
        txtCustName.setColumns(10);
        pnlCustomer.add(txtCustName);
        
        frame.add(pnlCustomer, BorderLayout.NORTH);
        
        
        JPanel pnlServices = new JPanel();
        pnlServices.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        
        JLabel lblServices = new JLabel("Garden Services: ");
        pnlServices.add(lblServices);
        
        JRadioButton rdbLeaf = new JRadioButton("Leaf Clearance");
        JRadioButton rdbLawn = new JRadioButton("Lawn Mowing");
        JRadioButton rdbHedge = new JRadioButton("Hedge Cutting");
        
        JPanel rdb = new JPanel();
        rdb.setLayout(new BorderLayout());
        rdb.add(rdbLeaf, BorderLayout.NORTH);
        rdb.add(rdbLawn, BorderLayout.CENTER);
        rdb.add(rdbHedge, BorderLayout.SOUTH);

        
        pnlServices.add(rdb);
        
        frame.add(pnlServices, BorderLayout.CENTER);
        
        JPanel pnlPrice = new JPanel();
        pnlPrice.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        
        JLabel lblPrice = new JLabel("Price: ");
        pnlPrice.add(lblPrice);
        
        JTextField txtPrice = new JTextField();
        txtPrice.setColumns(10);
        pnlPrice.add(txtPrice);
        
        frame.add(pnlPrice, BorderLayout.SOUTH);
        
        btnMProcess.addActionListener(e -> {
            Calculation calc = new Calculation();
            
            String customerName = txtCustName.getText();
            
            String strPrice = txtPrice.getText();
            int price = Integer.parseInt(strPrice);
            
            String service = "";
            
            if (rdbLeaf.isSelected() == true){
                service = "Leaf Clearance";
            } else if(rdbLawn.isSelected() == true){
                service = "Lawn Mowing";
            } else if (rdbHedge.isSelected() == true){
                service = "Hedge Cutting";
            }
            
            Path path = Path.of("data.txt");
            try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.APPEND)){
                writer.write("DATA LOG");
                writer.newLine();
                writer.write("******************************");
                writer.newLine();
                writer.write("Customer Name: " + customerName);
                writer.newLine();
                writer.write("Garden Service: " + service);
                writer.newLine();
                writer.write("VAT: R" + calc.GetVat(price));
                writer.newLine();
                writer.write("Discount: R" + calc.GetDiscount(price));
                writer.newLine();
                writer.write("Total: R" + calc.GetTotal(price));
                writer.newLine();
                writer.write("******************************");
                
                writer.close();
            } catch (IOException i){
                i.printStackTrace();
            }
            String message = "Customer Name: " + customerName 
                    + "\nGarden Service: " + service
                    + "\nVAT: R" + calc.GetVat(price)
                    + "\nDiscount: R" + calc.GetDiscount(price)
                    + "\nTotal: R" + calc.GetTotal(price);
            JOptionPane.showMessageDialog(null, message);
        });
        
        btnClear.addActionListener(e -> {
            txtCustName.setText(null);
            rdbLeaf.setSelected(false);
            rdbLawn.setSelected(false);
            rdbHedge.setSelected(false);
            txtPrice.setText(null);
        });
        frame.setVisible(true);
    }
}

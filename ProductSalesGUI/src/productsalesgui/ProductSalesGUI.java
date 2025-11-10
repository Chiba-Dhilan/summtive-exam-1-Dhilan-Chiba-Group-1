/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package productsalesgui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.Scanner;

// chatgpt was used to help me understand how to approach this question

public class ProductSalesGUI extends JFrame {
    private JTextField[] quarterFields = new JTextField[6];  // 6 fields: Y1 microphone, Y1 speakers, Y1 mixingdesk, Y2 microphone, Y2 speakers, Y2 mixingdesk
    private JTextArea reportArea, salesDisplayArea;  // reportArea for stats, salesDisplayArea for product sales
    private JLabel yearsLabel;
    private JButton loadButton, saveButton;
    private IProductSales calculator = new IProductSales();
    
    public ProductSalesGUI() {
        setTitle("Product Sales Data GUI");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        
        // Labels and text fields for quarters (changed to microphone, speakers, mixingdesk)
        String[] labels = {"Year 1 microphone", "Year 1 speakers", "Year 1 mixingdesk", "Year 2 microphone", "Year 2 speakers", "Year 2 mixingdesk"};
        for (int i = 0; i < 6; i++) {
            add(new JLabel(labels[i] + ":"));
            quarterFields[i] = new JTextField(10);
            add(quarterFields[i]);
        }
        
        // Load and Save buttons
        loadButton = new JButton("Load Data");
        loadButton.addActionListener(new LoadListener());
        add(loadButton);
        
        saveButton = new JButton("Save Data");
        saveButton.addActionListener(new SaveListener());
        add(saveButton);
        
        // Read-only label for number of years
        yearsLabel = new JLabel("Number of Years Processed: 2");
        yearsLabel.setOpaque(true);
        yearsLabel.setBackground(Color.LIGHT_GRAY);
        add(yearsLabel);
        
        // Text area for displaying product sales (read-only)
        salesDisplayArea = new JTextArea(6, 40);
        salesDisplayArea.setEditable(false);
        add(new JScrollPane(salesDisplayArea));
        
        // Text area for report (read-only)
        reportArea = new JTextArea(8, 40);
        reportArea.setEditable(false);
        add(new JScrollPane(reportArea));
        
        // Menu (unchanged)
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        
        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem processItem = new JMenuItem("Process");
        processItem.addActionListener(new ProcessListener());
        JMenuItem clearItem = new JMenuItem("Clear");
        clearItem.addActionListener(new ClearListener());
        toolsMenu.add(processItem);
        toolsMenu.add(clearItem);
        
        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        setJMenuBar(menuBar);
        
        // Pre-populate with default data
        quarterFields[0].setText("300");
        quarterFields[1].setText("150");
        quarterFields[2].setText("700");
        quarterFields[3].setText("250");
        quarterFields[4].setText("200");
        quarterFields[5].setText("600");
    }
    
    private class ProcessListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                int[] sales = new int[6];
                for (int i = 0; i < 6; i++) {
                    sales[i] = Integer.parseInt(quarterFields[i].getText());
                    if (sales[i] < 0) throw new NumberFormatException();
                }
                
                // Display product sales in the new text area (updated labels)
                String salesDisplay = "Product Sales Data:\n" +
                                      "Year 1 Microphone: " + sales[0] + "\n" +
                                      "Year 1 Speakers: " + sales[1] + "\n" +
                                      "Year 1 Mixing desk: " + sales[2] + "\n" +
                                      "Year 2 Microphone: " + sales[3] + "\n" +
                                      "Year 2 Speakers: " + sales[4] + "\n" +
                                      "Year 2 Mixin desk: " + sales[5];
                salesDisplayArea.setText(salesDisplay);
                
                // Calculate stats
                int total = calculator.GetTotalSales(new int[][]{{sales[0], sales[1], sales[2]}, {sales[3], sales[4], sales[5]}});
                double average = calculator.GetAverageSales(new int[][]{{sales[0], sales[1], sales[2]}, {sales[3], sales[4], sales[5]}});
                int overLimit = calculator.GetSalesOverLimit(sales, 500);
                int underLimit = calculator.GetSalesUnderLimit(sales, 500);
                
                String report = "Total Sales: " + total + "\n" +
                                "Average Sales: " + String.format("%.2f", average) + "\n" +
                                "Sales Over Limit (500): " + overLimit + "\n" +
                                "Sales Under Limit (500): " + underLimit;
                reportArea.setText(report);
                
                // Save report to file
                try (FileWriter writer = new FileWriter("sales_report.txt")) {
                    writer.write(report);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "Error saving report file.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Invalid input! Enter positive numbers only.");
            }
        }
    }
    
    private class ClearListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            for (JTextField field : quarterFields) {
                field.setText("");
            }
            salesDisplayArea.setText("");
            reportArea.setText("");
        }
    }
    
    private class LoadListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try (Scanner scanner = new Scanner(new File("product_data.txt"))) {
                for (int i = 0; i < 6 && scanner.hasNextInt(); i++) {
                    quarterFields[i].setText(String.valueOf(scanner.nextInt()));
                }
                JOptionPane.showMessageDialog(null, "Data loaded successfully.");
            } catch (FileNotFoundException ex) {
                JOptionPane.showMessageDialog(null, "File not found. Ensure 'product_data.txt' exists.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error loading data.");
            }
        }
    }
    
    private class SaveListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try (PrintWriter writer = new PrintWriter(new FileWriter("product_data.txt"))) {
                for (JTextField field : quarterFields) {
                    writer.println(field.getText());
                }
                JOptionPane.showMessageDialog(null, "Data saved successfully.");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, "Error saving data.");
            }
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ProductSalesGUI().setVisible(true));
    }
}
 class IProductSales {
    public int GetTotalSales(int[][] salesData) {
        int total = 0;
        for (int[] year : salesData) {
            for (int sales : year) {
                total += sales;
            }
        }
        return total;
    }
    
    public double GetAverageSales(int[][] salesData) {
        int total = GetTotalSales(salesData);
        int quarters = salesData.length * salesData[0].length;
        return (double) total / quarters;
    }
    
    public int GetSalesOverLimit(int[] sales, int limit) {
        int count = 0;
        for (int sale : sales) {
            if (sale > limit) count++;
        }
        return count;
    }
    
    public int GetSalesUnderLimit(int[] sales, int limit) {
        int count = 0;
        for (int sale : sales) {
            if (sale < limit) count++;
        }
        return count;
    }
}
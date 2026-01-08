/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lab211p0051;

/**
 *
 * @author minhb
 */
public class Lab211p0051 {

    public static void main(String[] args) {
        Manager manager = new Manager();
        //loop until user exit
        while (true) {
            //display menu
            System.out.println("\n========= Calculator Program =========");
            System.out.println("1. Normal Calculator");
            System.out.println("2. BMI Calculator");
            System.out.println("3. Exit");
            
            // Sử dụng checkInputDouble để đảm bảo input an toàn, sau đó ép kiểu về int
            int choice = (int) Validation.checkInputDouble("Please choice one option: ");
            //Perform function base on user selection
            switch (choice) {
                case 1:
                    manager.normalCalculator();
                    break;
                case 2:
                    manager.bmiCalculator();
                    break;
                case 3:
                    System.out.println("Exiting program...");
                    return;
                default:
                    System.err.println("Please choose 1-3.");
            }
        }
    }
}

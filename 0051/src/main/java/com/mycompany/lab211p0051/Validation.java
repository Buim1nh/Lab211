/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab211p0051;

import java.util.Scanner;

public class Validation {
    private static final Scanner sc = new Scanner(System.in);

    /**
     * Nhập và kiểm tra số thực (double)
     * Đảm bảo người dùng nhập đúng định dạng số [cite: 73]
     * @param msg Thông báo hiển thị
     * @return giá trị double hợp lệ
     */
    public static double checkInputDouble(String msg) {
        // Loop until user inputs a valid double number
        while (true) {
            try {
                System.out.print(msg);
                String input = sc.nextLine().trim();
                if (input.isEmpty()) {
                    System.err.println("Input cannot be empty.");
                    continue;
                }
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.err.println("Please input a valid number."); // [cite: 80]
            }
        }
    }

    /**
     * Kiểm tra toán tử nhập vào
     * Chấp nhận: +, -, *, /, ^, =
     * @return Operator enum hoặc null nếu không hợp lệ [cite: 81, 82]
     */
    public static Operator checkOperator() {
        while (true) {
            System.out.print("Enter operator (+, -, *, /, ^, =): ");
            String input = sc.nextLine().trim();
            
            // Validate input operator [cite: 81]
            switch (input) {
                case "+": return Operator.ADD;
                case "-": return Operator.SUBTRACT;
                case "*": return Operator.MULTIPLY;
                case "/": return Operator.DIVIDE;
                case "^": return Operator.EXPONENT;
                case "=": return Operator.EQUAL;
                default:
                    System.err.println("Please input (+, -, *, /, ^, =)");
            }
        }
    }
}
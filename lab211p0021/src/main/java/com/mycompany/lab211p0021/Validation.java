package com.mycompany.lab211p0021;

import java.util.Scanner;

public class Validation {
    private static final Scanner sc = new Scanner(System.in);

    // Kiểm tra nhập số nguyên (dùng cho menu)
    public static int checkInputInt(String msg, int min, int max) {
        while (true) {
            try {
                System.out.print(msg);
                String input = sc.nextLine().trim();
                int number = Integer.parseInt(input);
                if (number < min || number > max) {
                    System.err.println("Please input number in range [" + min + ", " + max + "]");
                    continue;
                }
                return number;
            } catch (NumberFormatException e) {
                System.err.println("Please input an integer number.");
            }
        }
    }

    // Kiểm tra nhập chuỗi (không được rỗng)
    public static String checkInputString(String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.err.println("Input cannot be empty.");
                continue;
            }
            return input;
        }
    }

    // Kiểm tra tên môn học (Chỉ nhận Java, .Net, C/C++)
    public static String checkInputCourse(String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine().trim();
            // So sánh không phân biệt hoa thường để dễ nhập
            if (input.equalsIgnoreCase("Java") || 
                input.equalsIgnoreCase(".Net") || 
                input.equalsIgnoreCase("C/C++")) {
                return input; // Trả về môn học hợp lệ
            }
            System.err.println("There are only three courses: Java, .Net, C/C++");
        }
    }

    // Kiểm tra Yes/No (Dùng khi hỏi tiếp tục hay không)
    public static boolean checkInputYN(String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine().trim();
            if (input.equalsIgnoreCase("Y")) return true;
            if (input.equalsIgnoreCase("N")) return false;
            System.err.println("Please input Y or N.");
        }
    }
}
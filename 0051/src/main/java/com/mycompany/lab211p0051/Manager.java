/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab211p0051;
public class Manager {

    // --- FUNCTION 1: NORMAL CALCULATOR ---

    /**
     * Thực hiện phép tính dựa trên Operator
     * @param a số thứ nhất
     * @param op toán tử (Enum)
     * @param b số thứ hai
     * @return kết quả phép tính
     */
    public double calculate(double a, Operator op, double b) {
        double result = 0;
        switch (op) {
            case ADD:
                result = a + b;
                break;
            case SUBTRACT:
                result = a - b;
                break;
            case MULTIPLY:
                result = a * b;
                break;
            case DIVIDE:
                if (b == 0) { // Catch arithmetic logic manually for double
                    System.err.println("Cannot divide by zero"); // [cite: 80]
                    return a; // Trả về số cũ nếu lỗi
                }
                result = a / b;
                break;
            case EXPONENT:
                result = Math.pow(a, b); // [cite: 79]
                break;
            default:
                break;
        }
        return result;
    }

    /**
     * Hàm điều khiển luồng Normal Calculator
     * Nhập số -> Nhập dấu -> Tính -> Lặp lại đến khi nhập '=' [cite: 67, 72]
     */
    public void normalCalculator() {
        System.out.println("----- Normal Calculator -----");
        
        // 1. Nhập số đầu tiên
        double memory = Validation.checkInputDouble("Enter number: ");
        // Loop until '=' is entered
        while (true) {
            // 2. Nhập toán tử
            Operator op = Validation.checkOperator();

            // 3. Nếu là dấu '=' thì in kết quả và thoát [cite: 67]
            if (op == Operator.EQUAL) {
                System.out.println("Result: " + memory);
                break;
            }

            // 4. Nhập số tiếp theo
            double number = Validation.checkInputDouble("Enter number: ");

            // 5. Tính toán và lưu vào bộ nhớ tạm
            memory = calculate(memory, op, number);
            System.out.println("Memory: " + memory);
        }
    }

    // --- FUNCTION 2: BMI CALCULATOR ---

    /**
     * Tính chỉ số BMI và trả về trạng thái
     * @param weight Cân nặng (kg)
     * @param height Chiều cao (cm)
     * @return BMIStatus Enum
     */
    public BMIStatus calculateBMI(double weight, double height) {
        // Đổi cm sang m [cite: 68]
        double heightInMeter = height / 100.0;
        double bmi = weight / (heightInMeter * heightInMeter);
        
        System.out.printf("BMI Number: %.2f\n", bmi);

        // Phân loại theo tiêu chuẩn đề bài [cite: 69]
        if (bmi < 19) return BMIStatus.UNDER_STANDARD;
        if (bmi >= 19 && bmi <= 25) return BMIStatus.STANDARD;
        if (bmi > 25 && bmi <= 30) return BMIStatus.OVERWEIGHT;
        if (bmi > 30 && bmi <= 40) return BMIStatus.FAT;
        return BMIStatus.VERY_FAT;
    }

    /**
     * Hàm điều khiển luồng BMI
     */
    public void bmiCalculator() {
        System.out.println("----- BMI Calculator -----");
        // Validate input: weight, height must be number [cite: 76]
        double weight = Validation.checkInputDouble("Enter Weight(kg): ");
        double height = Validation.checkInputDouble("Enter Height(cm): "); // Input cm [cite: 86]

        BMIStatus status = calculateBMI(weight, height);

        System.out.println("BMI Status: " + status);
    }
}
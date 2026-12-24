/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bt1;
import java.util.Scanner;

/**
 *
 * @author hoahua
 */
public class BT1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
            Scanner sc = new Scanner(System.in);

            System.out.print("Nhap nam: ");
            int year = sc.nextInt();

            System.out.print("Nhap thang (1-12): ");
            int month = sc.nextInt();

            // 1. Kiểm tra năm nhuận
            boolean isLeapYear = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
            if (isLeapYear) {
                System.out.println(year + " la nam nhuan.");
            } else {
                System.out.println(year + " khong phai la nam nhuan.");
            }

            // 2. Tính số ngày của tháng bằng switch-case
            int days;
            switch (month) {
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    days = 31;
                    break;
                case 4:
                case 6:
                case 9:
                case 11:
                    days = 30;
                    break;
                case 2:
                    days = isLeapYear ? 29 : 28;
                    break;
                default:
                    System.out.println("Thang khong hop le!");
                    sc.close();
                    return;
            }

            System.out.println("Thang " + month + "/" + year + " co " + days + " ngay.");
            sc.close();
        }
    }
}

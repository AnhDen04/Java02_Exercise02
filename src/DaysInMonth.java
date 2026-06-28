import java.util.Scanner;

public class DaysInMonth {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập một số nguyên từ 1 đến 12 (tháng): ");
        int month = Integer.parseInt(scanner.nextLine());
        switch (month) {
            // Các tháng có 31 ngày
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("Tháng " + month + " có 31 ngày.");
                break;

            // Các tháng có 30 ngày
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println("Tháng " + month + " có 30 ngày.");
                break;

            // Trường hợp đặc biệt: Tháng 2
            case 2:
                System.out.println("Tháng " + month + " có 28 hoặc 29 ngày.");
                break;

            // Xử lý không hợp lệ
            default:
                System.out.println("Tháng không hợp lệ.");
                break;
        }
        scanner.close();
    }
}
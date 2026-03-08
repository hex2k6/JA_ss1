import java.util.Scanner;

public class DangKyNguoiDung {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Nhập năm sinh: ");
            String input = scanner.nextLine();

            int year = Integer.parseInt(input);
            int age = 2026 - year;

            System.out.println("Tuổi của bạn là: " + age);

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Bạn phải nhập số cho năm sinh!");
        } finally {
            scanner.close();
            System.out.println("Thực hiện dọn dẹp tài nguyên trong finally...");
        }
    }
}
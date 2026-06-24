package session01;
import java.util.Scanner;
public class Bai6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("CHƯƠNG TRÌNH TÍNH QUÃNG ĐƯỜNG");

        // 1. Nhập vận tốc (km/h)
        System.out.print("Nhập vận tốc (km/h): ");
        double velocity = Double.parseDouble(scanner.nextLine());

        // 2. Nhập thời gian đi (giờ)
        System.out.print("Nhập thời gian đi (giờ): ");
        double time = Double.parseDouble(scanner.nextLine());

        // 3. Kiểm tra điều kiện: Vận tốc và Thời gian không được nhỏ hơn 0
        if (velocity < 0 || time < 0) {
            System.out.println("Lỗi: Vận tốc và thời gian không được nhỏ hơn 0!");
        } else {
            // Nếu dữ liệu hợp lệ, tiến hành tính quãng đường
            double distance = velocity * time;

            // 4. In kết quả ra màn hình
            // Mẹo: Kiểm tra xem quãng đường có phải là số nguyên tròn trĩnh không (như 100.0)
            // để in ra cho đẹp giống test case (100) thay vì in 100.0
            if (distance == (long) distance) {
                System.out.printf("Quãng đường = %d (km)\n", (long) distance);
            } else {
                System.out.println("Quãng đường = " + distance + " (km)");
            }
        }

        // Đóng Scanner
        scanner.close();
    }
}

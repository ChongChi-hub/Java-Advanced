import presentation.BedPresentation;
import service.DoctorService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DoctorService service = new DoctorService();
        int choice;
        do {
            showMenu();
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    service.displayAllDoctors();
                    break;

                case 2:
                    System.out.print("Nhập họ tên bác sĩ mới: ");
                    String name = scanner.nextLine();

                    System.out.print("Nhập chuyên khoa: ");
                    String spec = scanner.nextLine();

                    service.createNewDoctor(name, spec);
                    break;

                case 3:
                    service.displaySpecialtyStats();
                    break;

                case 4:
                    System.out.println("Đang đóng các luồng kết nối... Tạm biệt!");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("-> Lựa chọn không hợp lệ. Vui lòng chỉ chọn từ 1 đến 4.");
            }
        }while (choice != 4);
    }

    public static void showMenu(){
        System.out.print("""
                
                ========== Bệnh viện ==========
                1. Xem danh sách bác sĩ: In ra Mã số, Họ tên, Chuyên khoa.
                2. Thêm bác sĩ mới: Nhập liệu và lưu vào bảng Doctors.
                3. Thống kê chuyên khoa: In ra số lượng bác sĩ theo từng chuyên khoa (Dùng GROUP BY trong SQL).
                4. Thoát chương trình.
                Lựa chọn của bạn:\s""");
    }
}

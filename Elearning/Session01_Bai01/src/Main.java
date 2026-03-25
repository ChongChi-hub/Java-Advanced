import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {

//        Bài 1: Máy tính bỏ túi đơn giản
//        Viết một chương trình yêu cầu người dùng nhập vào 2 số nguyên a và b từ bàn phím bằng
//        Scanner, sau đó in ra kết quả của phép chia a/b.
//                Yêu cầu: Sử dụng try-catch để bắt và xử lý ngoại lệ ArithmeticException (trường
//        hợp người dùng nhập b = 0). In ra thông báo lỗi thân thiện thay vì để chương trình crash.
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Nhap so a: ");
            double a = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Nhap so b: ");
            double b = scanner.nextInt();
            scanner.nextLine();
            double result = a / b;
            System.out.println("Dang kiem tra...");
            System.out.println(a + " / " + b + " = " + result);
        } catch (ArithmeticException e){
            // xu ly loi nguoi dung nhap so chia cho 0
            System.out.println("Loi!: Khong the chia mot so cho so 0");
        } catch (InputMismatchException e){
            // xu ly loi nguoi dung nhap chu thay vi nhap so
            System.out.println("Loi!: Vui long nhap so thay vi nhap chu");
        } finally {
            scanner.close();
        }
    }
}
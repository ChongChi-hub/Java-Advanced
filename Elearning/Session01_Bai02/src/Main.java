import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
//        Bài 2: Thực đơn nhà hàng
//        Tạo một mảng String chứa tên 5 món ăn có sẵn trong menu. Yêu cầu người dùng nhập vào
//        một con số (từ 0 đến 4) để chọn món.
//        Yêu cầu: Sử dụng try-catch bắt lỗi ArrayIndexOutOfBoundsException nếu người dùng
//        nhập số âm hoặc số lớn hơn 4, và thông báo: "Vị trí món ăn không tồn tại!".
        Scanner sc = new Scanner(System.in);
        String[] food = {"f1", "f2", "f3", "f4", "f5"};
        System.out.println("----- Menu -----");
        for (String s : food) {
            System.out.println(s);
        }

        try{
            System.out.print("Nhap 0 - 4: ");
            int choice = sc.nextInt();
            sc.nextLine();
            String foodChoice = food[choice];
            System.out.println("Mon an: " + foodChoice);
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Mon an khong co trong menu");
        } catch (InputMismatchException e){
            System.out.println("Vui long nhap so tu 0 - 4!");
        } finally {
            sc.close();
        }

    }
}
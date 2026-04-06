package presentation;

import service.BedService;

import java.util.Scanner;

public class BedPresentation {
    private final BedService bedsService = new BedService();

    // phương thức giúp nhận bệnh nhân
    public void admitPatient(){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số giường bệnh nhân nằm: ");
        int targetBedId = Integer.parseInt(scanner.nextLine());

        boolean isSuccess = bedsService.processHospitalAdmission(targetBedId);

        if (isSuccess){
            System.out.println("Đẫ cập nhật trạng thái giường bệnh thành công ( mã giường: " + targetBedId + " )");
        }
        else {
            System.out.println("Không tìm thấy giường bệnh này");
        }
    }
}

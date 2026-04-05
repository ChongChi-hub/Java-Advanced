package service;

import dao.DoctorDAO;
import model.Doctor;

import java.util.List;
import java.util.Map;

public class DoctorService {
    private final DoctorDAO doctorDAO = new DoctorDAO();

    public void displayAllDoctors() {
        List<Doctor> doctors = doctorDAO.getAllDoctor();

        if (doctors.isEmpty()) {
            System.out.println("-> Danh sách bác sĩ hiện đang trống.");
            return;
        }

        System.out.println("\n--- DANH SÁCH BÁC SĨ ---");
        System.out.printf("%-5s | %-25s | %-20s\n", "ID", "Họ và Tên", "Chuyên khoa");
        System.out.println("---------------------------------------------------------");

        for (Doctor d : doctors) {
            System.out.printf("%-5d | %-25s | %-20s\n",
                    d.getDoctorId(),
                    d.getFullName(),
                    d.getSpecialist());
        }
        System.out.println("---------------------------------------------------------");
    }

    public void createNewDoctor(String name, String specialty) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("-> Lỗi: Tên bác sĩ không được để trống!");
            return;
        }
        if (specialty == null || specialty.trim().isEmpty()) {
            System.out.println("-> Lỗi: Chuyên khoa không được để trống!");
            return;
        }

        Doctor newDoctor = new Doctor(0, name.trim(), specialty.trim());

        boolean isSuccess = doctorDAO.addDoctor(newDoctor);

        if (isSuccess) {
            System.out.println("-> Thêm bác sĩ '" + name.trim() + "' thành công!");
        } else {
            System.out.println("-> Thêm bác sĩ thất bại. Vui lòng kiểm tra lại kết nối Database.");
        }
    }

    public void displaySpecialtyStats() {
        Map<String, Integer> stats = doctorDAO.countDoctorBySpecialist();

        if (stats.isEmpty()) {
            System.out.println("-> Chưa có dữ liệu để thống kê.");
            return;
        }

        System.out.println("\n--- THỐNG KÊ BÁC SĨ THEO CHUYÊN KHOA ---");
        System.out.printf("%-25s | %-10s\n", "Chuyên khoa", "Số lượng");
        System.out.println("----------------------------------------");

        for (Map.Entry<String, Integer> entry : stats.entrySet()) {
            System.out.printf("%-25s | %-10d\n", entry.getKey(), entry.getValue());
        }
        System.out.println("----------------------------------------");
    }
}
package dao;

import connection.DBContext;
import model.Doctor;
import java.sql.*;
import java.util.*;

public class DoctorDAO {

    public List<Doctor> getAllDoctor() {
        List<Doctor> list = new ArrayList<>();
        String sql = "SELECT * FROM Doctor";
        try (Connection conn = DBContext.getHospitalConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Doctor d = new Doctor();
                d.setDoctorId(rs.getInt("doctor_id"));
                d.setFullName(rs.getString("full_name"));
                d.setSpecialist(rs.getString("specialist"));
                list.add(d);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy danh sách bác sĩ: " + e.getMessage());
        }
        return list;
    }

    public boolean addDoctor(Doctor doctor) {
        String sql = "INSERT INTO Doctor (full_name, specialist) VALUES (?, ?)";
        try (Connection conn = DBContext.getHospitalConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, doctor.getFullName());
            pstmt.setString(2, doctor.getSpecialist());

            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi thêm bác sĩ: " + e.getMessage());
            return false;
        }
    }

    public Map<String, Integer> countDoctorBySpecialist() {
        Map<String, Integer> stats = new HashMap<>();
        String sql = "SELECT specialist, COUNT(*) AS total FROM Doctor GROUP BY specialist";

        try (Connection conn = DBContext.getHospitalConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                stats.put(rs.getString("specialist"), rs.getInt("total"));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi thống kê: " + e.getMessage());
        }
        return stats;
    }
}
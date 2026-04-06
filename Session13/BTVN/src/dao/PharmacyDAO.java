package dao;

import connection.DBContext;
import model.Pharmacy;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/*
Bài khá 2
Phần 1
- Phân tích: Giải thích tại sao lệnh if không đủ để xử lý yêu cầu "in danh sách".
  Con trỏ của ResultSet sẽ thay đổi như thế nào sau mỗi lần gọi next()?

  -> bởi vì danh cách query trên sẽ trả về nhiều bản ghi nên là dùng if chỉ kiểm tra
  1 lần duy nhất sẽ không đủ để duyệt toàn bộ bản ghi dẫn đến việc truy suất thiếu dữ liệu

  -> con trỏ của ResultSet sẽ bắt đầu trước dòng đầu tiên và khi dùng next() nó sẽ nhảy
  qua dòng tiếp theo có dữ liệu thì trả về true không có thì trả về false cứ vậy cho tới
  cuối table
*/

public class PharmacyDAO {
    public static List<Pharmacy> getAllMedicines() {
        List<Pharmacy> pharmacies = new ArrayList<>();
        String sql = "SELECT medicine_name, stock FROM Pharmacy";

        // sử dụng Try-with-resources để đỡ phải dùng final để close connection - code gọn hơn
        try (Connection connection = DBContext.getHospitalConnection();
             Statement statement = (connection != null) ? connection.createStatement() : null;
             ResultSet resultSet = (statement != null) ? statement.executeQuery(sql) : null) {

            if (resultSet != null) {
                while (resultSet.next()) {
                    Pharmacy pharmacy = new Pharmacy();
                    pharmacy.setMedicineName(resultSet.getString("medicine_name"));
                    pharmacy.setStock(resultSet.getInt("stock"));
                    pharmacies.add(pharmacy);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi truy xuất danh mục thuốc: " + e.getMessage());
        }
        return pharmacies;
    }
}
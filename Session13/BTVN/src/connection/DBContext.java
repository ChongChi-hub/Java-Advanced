package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
Bài khá 1
Phần 1
- Phân tích: Tại sao việc khởi tạo kết nối liên tục mà không có cơ chế đóng (Close)
  hoặc quản lý tập trung lại gây nguy hiểm cho hệ thống y tế (vốn cần hoạt động 24/7)?

-> Do không có cơ chế đóng sẽ làm cạn kiệt tài nguyên truy cập, vì database chỉ cho phép
một số lượng người đăng nhập vào nhất định thôi nên việc quên close sau khi sử dụng sẽ
gây ra nhiều rủi ro về việc tài nguyên bị cạn kiệt
*/

public class DBContext {
    private static final String URL = "jdbc:mysql://localhost:3306/Hospital_DB";
    private static final String USER = "root";
    private static final String PASSWORD = "k121233787";

    public static Connection getHospitalConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
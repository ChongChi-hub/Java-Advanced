import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BedManagement {

    /**
     * @param conn Đối tượng Connection đã được khởi tạo
     * @param inputId Mã giường cần cập nhật do người dùng nhập vào
     */
    public void updateBedStatus(Connection conn, String inputId) {
        String sql = "UPDATE Beds SET bed_status = 'Occupied' WHERE bed_id = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            // Truyền giá trị inputId vào dấu '?' thứ 1
            pstmt.setString(1, inputId);
            // Lấy số dòng bị tác động (rows affected)
            int rowsAffected = pstmt.executeUpdate();
            // Kiểm tra kết quả để đưa ra thông báo chính xác
            if (rowsAffected > 0) {
                System.out.println("Đã cập nhật giường bệnh '" + inputId + "' thành công!");
            } else {
                System.out.println("Lỗi: Mã giường '" + inputId + "' không tồn tại trong hệ thống. Vui lòng kiểm tra lại!");
            }
        } catch (SQLException e) {
            System.err.println("Đã xảy ra lỗi trong quá trình cập nhật CSDL: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
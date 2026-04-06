package dao;

import connection.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/*
Phần 1
    - Phân tích: Giá trị trả về của executeUpdate() có ý nghĩa gì? Làm thế nào để dùng
      giá trị này nhằm phản hồi chính xác cho y tá rằng "Mã giường này không tồn tại"?

    -> executeUpdate() sẽ trả về số lượng bản ghi mà đã được thay đổi, nếu như không
    có bản ghi nào bị thay đổi thì sẽ trả về 0 nên là để thông báo cho y tá chỉ cần
    kiểm tra điều kiện xem có == 0 hay không là được

    -> cách em làm em sẽ chia ra 3 lớp thực hiện  3 tác vụ khác nhau
    trong đó sẽ có 1 lớp là BedsService sẽ thực hiện việc trả về kiểu boolean
    trong đó kiểm tra là từ lớp BedsDAO có thay đổi được số bản ghi khác 0 hay không
    và nếu có thì ở lớp BedsPresentation sẽ hiển thị ra là đã thay đổi ...
    còn nếu chưa thì in ra không có tồn tại giường bệnh này
*/

public class BedDAO {
    // hàm thực hiện câu lệnh update và trả về số bản ghi bị thay đổi
    public int updateBedStatus(int bedId, String status) {
        String sql = "UPDATE Beds SET bed_status = ? WHERE bed_id = ?";

        // Tìm hiểu PreparedStatement -> khác Statement thông thường ( nhanh hơn, bảo mật hơn và có thể thêm tham số thông qua ? trong chuỗi truy vấn )
        try (Connection connection = DBContext.getHospitalConnection();
             PreparedStatement preparedStatement = (connection != null) ? connection.prepareStatement(sql) : null) {

            if (preparedStatement != null){
                preparedStatement.setString(1, status);
                preparedStatement.setInt(2, bedId);

                return preparedStatement.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
}

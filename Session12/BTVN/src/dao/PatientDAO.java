package dao;

import connection.DBContext;
import model.Patient;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/*
Bài giỏi 04
Phần 1:
  - Phân tích luồng thực thi của câu lệnh SQL sau khi bị nối chuỗi.
    Tại sao mệnh đề WHERE lại luôn đúng (true) trong trường hợp này?

    bởi bì trong ví dụ cóa đoạn
    String patientName = "' OR '1' = '1";
    dẫn đến việc điều kiện trong select sẽ luôn đúng nên khi thực hiện
    select sẽ trả về toàn bộ dữ liệu bên trong bảng đang có
*/
public class PatientDAO {
    public static List<Patient> getAllPatient(String targetPatientName) {
        // Ở phần 2 em có 2 cách làm 1 là dùng Statement (với regex) và 2 là dùng PreparedStatement đơn giản hơn ngắn goọn hơn không cần dùng regex
        // Nhưng em sẽ dùng cách 1 cho giống với yêu cầu đề bài
        List<Patient> patients = new ArrayList<>();

        String safePatientName = targetPatientName.replaceAll("[';\\-]", "");
        String sql = "SELECT * FROM Patients WHERE full_name = '" + safePatientName + "'";


        try (Connection connection = DBContext.getHospitalConnection();
             Statement statement = (connection != null) ? connection.createStatement() : null;
             ResultSet resultSet = (statement != null) ? statement.executeQuery(sql) : null;
        ) {
            if (resultSet != null) {
                while (resultSet.next()) {
                    Patient patient = new Patient();

                    patient.setPatientId(resultSet.getInt("patient_id"));
                    patient.setFullName(resultSet.getString("full_name"));
                    patient.setAge(resultSet.getInt("age"));
                    patient.setDiagnosis(resultSet.getString("diagnosis"));

                    patients.add(patient);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return patients;
    }
}

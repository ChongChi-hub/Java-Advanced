//import java.sql.ResultSet;
//
//void main() {
//    // Giả sử stmt (Statement/PreparedStatement) đã được khởi tạo trước đó
//    ResultSet rs = stmt.executeQuery("SELECT medicine_name, stock FROM Pharmacy");
//
//    System.out.println("===== DANH MỤC THUỐC TRONG KHO =====");
//
//    boolean hasData = false; // Cờ kiểm tra dữ liệu
//
//// Sử dụng vòng lặp while để quét toàn bộ ResultSet
//    while (rs.next()) {
//        hasData = true;
//
//        String medicineName = rs.getString("medicine_name");
//        int stock = rs.getInt("stock");
//
//        // In ra Tên thuốc và Số lượng tồn kho
//        System.out.println("- Thuốc: " + medicineName + " | Tồn kho: " + stock);
//    }
//
//// Báo lỗi thân thiện nếu không có dữ liệu
//    if (!hasData) {
//        System.out.println("CẢNH BÁO: Kho thuốc hiện đang trống!");
//    }
//
//    System.out.println("====================================");
//}
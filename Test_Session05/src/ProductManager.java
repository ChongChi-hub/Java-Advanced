import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductManager {
    private List<Product> productList = new ArrayList<>();

    public void addProduct(Product product) throws InvalidProductException {
        boolean isDuplicate = productList.stream().anyMatch(p -> p.getId() == product.getId());

        if (isDuplicate) {
            throw new InvalidProductException("Lỗi: ID " + product.getId() + " đã tồn tại trong danh sách.");
        }
        productList.add(product);
        System.out.println("Thêm sản phẩm thành công!");
    }

    public void displayProducts() {
        if (productList.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống.");
            return;
        }
        System.out.println("-------------------------------------------------------------------------");
        System.out.printf("| %-5s | %-20s | %-10s | %-10s | %-12s |\n", "ID", "Name", "Price", "Quantity", "Category");
        System.out.println("-------------------------------------------------------------------------");
        productList.forEach(Product::display);
        System.out.println("-------------------------------------------------------------------------");
    }

    public void updateQuantity(int id, int newQuantity) throws InvalidProductException {
        Optional<Product> productOpt = productList.stream().filter(p -> p.getId() == id).findFirst();

        if (productOpt.isPresent()) {
            productOpt.get().setQuantity(newQuantity);
            System.out.println("Cập nhật số lượng thành công!");
        } else {
            throw new InvalidProductException("Lỗi: Không tìm thấy sản phẩm với ID " + id);
        }
    }

    public void removeOutOfStock() {
        boolean isRemoved = productList.removeIf(p -> p.getQuantity() == 0);
        if (isRemoved) {
            System.out.println("Đã xóa các sản phẩm hết hàng.");
        } else {
            System.out.println("Không có sản phẩm nào hết hàng.");
        }
    }
}
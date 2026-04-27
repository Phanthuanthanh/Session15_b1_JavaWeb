package b1.repository;

import b1.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Tên hàm đúng theo yêu cầu nghiệp vụ:
    // 1. LessThanEqual: Lọc giá nhỏ hơn hoặc bằng (<=)
    // 2. StockQuantityGreaterThan: Lọc tồn kho lớn hơn (>) một giá trị (thường là 0)
    List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
            String category,
            Double maxPrice,
            Integer minStock
    );
}
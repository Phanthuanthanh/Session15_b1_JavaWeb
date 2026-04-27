### Phần 1 - Phân tích logic

**2 điểm sai sót trong cách đặt tên hàm cũ:**
1. **Sai toán tử so sánh giá:** Từ khóa `LessThan` tương ứng với dấu `<`, trong khi nghiệp vụ yêu cầu "nhỏ hơn hoặc bằng" (<=). Điều này làm mất các sản phẩm có giá bằng đúng mức `maxPrice`.
2. **Thiếu điều kiện tồn kho:** Tên hàm cũ không kiểm tra trường `stockQuantity`. Quy tắc nghiệp vụ bắt buộc sản phẩm phải còn hàng (`stockQuantity > 0`).

**Ví dụ dữ liệu (Test case) chứng minh sai kết quả:**
Giả sử khách hàng tìm sản phẩm danh mục **"Điện thoại"** với giá tối đa là **10.000.000 VNĐ**.

| Tên sản phẩm | Giá bán (Price) | Tồn kho (Stock) | Kết quả code cũ | Kết quả đúng nghiệp vụ |
| :--- | :--- | :--- | :--- | :--- |
| **iPhone 11** | 10.000.000 | 5 | **Bị loại** (Do 10tr không nhỏ hơn 10tr) | **Phải hiển thị** (Vì 10tr <= 10tr) |
| **Samsung A54** | 9.000.000 | 0 | **Hiển thị** (Do 9tr < 10tr) | **Phải loại** (Vì máy đã hết hàng) |



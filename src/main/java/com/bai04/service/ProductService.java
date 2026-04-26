package com.bai04.service;

import com.bai04.exception.BadRequestException;
import com.bai04.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/*
Nhận dữ liệu từ Controller:
    categoryName
    discountPercentage
Bước 1 – Chặn Bẫy dữ liệu 1 (phần trăm giảm giá)
    Nếu discountPercentage < 0 hoặc > 100
    -> Dừng xử lý
    -> Trả về lỗi: "Phần trăm giảm giá không hợp lệ"
Bước 2 – Kiểm tra dữ liệu hợp lệ
    Gọi Repository kiểm tra:
    Có tồn tại sản phẩm với:
    category = categoryName
    status = ACTIVE
Bước 3 – Chặn Bẫy dữ liệu 2 (danh mục rỗng)
    Nếu không có sản phẩm nào thỏa mãn
    -> Dừng xử lý
    -> Trả về lỗi: "Không tìm thấy sản phẩm nào để cập nhật"
Bước 4 – Thực hiện cập nhật
    Gọi hàm UPDATE trong Repository
    Tính toán giá mới trực tiếp trong database
Bước 5 – Trả kết quả
    Trả về số lượng sản phẩm đã được cập nhật
*/
@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public int applyDiscount(String categoryName, double discountPercentage) {

        // ===== Bẫy 1: dữ liệu không hợp lệ =====
        if (discountPercentage < 0 || discountPercentage > 100) {
            throw new BadRequestException("Phần trăm giảm giá không hợp lệ");
        }

        // ===== Bẫy 2: danh mục không tồn tại =====
        boolean exists = productRepository
                .existsByCategoryAndStatus(categoryName, "ACTIVE");

        if (!exists) {
            throw new BadRequestException("Không tìm thấy sản phẩm nào để cập nhật");
        }

        // ===== update =====
        return productRepository.applyDiscount(categoryName, discountPercentage);
    }
}

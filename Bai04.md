Phần A - Phân tích & Đề xuất
1. Input / Output
   - Input (từ Controller)
   - categoryName: tên danh mục
   - discountPercentage: phần trăm giảm giá
   - Output
   - Số lượng sản phẩm đã được cập nhật
   - Hoặc thông báo lỗi nếu dữ liệu không hợp lệ
2. Đề xuất 2 giải pháp
   - Giải pháp 1: Load dữ liệu + cập nhật trong bộ nhớ
   - Lấy toàn bộ sản phẩm theo category + status = ACTIVE
   - Duyệt danh sách và tính lại giá
   - Gọi saveAll() hoặc dùng cơ chế tự động cập nhật
   - Giải pháp 2: Cập nhật trực tiếp bằng query
   - Viết câu lệnh UPDATE bằng JPQL
   - Dùng @Modifying để cập nhật trực tiếp xuống database
   - Không cần load dữ liệu lên RAM
   
Phần B - So sánh & Lựa chọn
   - Tiêu chí	       Giải pháp 1	                     Giải pháp 2
     - RAM	           Tốn nhiều (load 50.000 bản ghi)	 Rất ít
     - Tốc độ	       Chậm (nhiều câu lệnh SQL)	     Nhanh (1 câu lệnh UPDATE)
     - Đồng bộ dữ liệu An toàn	                         Có thể lệch cache
     - Độ phức tạp	   Dễ	                             Trung bình
   - Lựa chọn

     - Chọn Giải pháp 2 (UPDATE trực tiếp) vì:

       - Hiệu năng cao hơn nhiều
       - Không tốn bộ nhớ
       - Phù hợp với dữ liệu lớn (50.000 bản ghi)
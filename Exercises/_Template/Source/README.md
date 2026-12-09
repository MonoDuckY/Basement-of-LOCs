# Source — quy tắc code

Mọi project NetBeans trong folder này phải:

1. Code **100% hướng đối tượng (OOP)** — kể cả bài đơn giản (sort, search...).
2. Chia **5 package**: `bo` (nghiệp vụ) · `controller` (data flow) · `entity` · `ui` · `utils`.
   - Chiều gọi 1 chiều: `ui` → `controller` → `bo` / `utils` / `entity`. `controller` **không** gọi ngược lên `ui`, chỉ trả dữ liệu/kết quả về cho `ui` tự hiển thị.
   - Các method public trong `bo` phải rõ ràng, nhất quán (dễ hiểu để người khác gọi dùng được, không trộn lẫn cơ chế báo lỗi hay làm rối vòng đời state).
3. Theo **coding convention**: PascalCase (class), camelCase (method/biến),
   UPPER_SNAKE_CASE (hằng số), package chữ thường; rà bằng CheckStyle trước khi nộp.

Chi tiết đầy đủ: README.md ở gốc repo.

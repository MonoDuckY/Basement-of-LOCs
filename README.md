# LAB211 — OOP with Java Lab

Kho tài liệu + source code cho môn **LAB211 (Thực hành OOP với Java)**.

## Cấu trúc folder

```
LAB211/
├── Documents/              # Tài liệu chung của môn học (syllabus, slide, cheatsheet...)
├── Exercises/              # Mỗi bài tập một folder riêng
│   ├── _Template/          # Khung chuẩn để copy khi bắt đầu bài mới
│   │   ├── Document/       #   Đề bài (.docx) + báo cáo nếu có
│   │   └── Source/         #   Project NetBeans (code tại đây)
│   └── Lab01/
│       ├── Document/
│       └── Source/
```

**Quy ước:** khi sang bài mới, copy `_Template/` thành `Lab02/`, `Lab03/`...
Đề bài Word bỏ vào `Document/`, mỗi project NetBeans tạo bên trong `Source/`.

## Quy tắc code (bắt buộc với mọi bài)

1. **Mọi bài tập đều lập trình hướng đối tượng (OOP)** — kể cả bài đơn giản như
   Bubble Sort, Heap Sort, Selection Sort... Không dồn logic vào `main`,
   không code kiểu procedural.
2. **Mỗi project trong `Source/` chia 5 package cố định:**

   ```
   src/
   ├── bo/           # Business Object — logic nghiệp vụ (vd: SortBO, StudentBO)
   ├── controller/   # Điều hướng dữ liệu (data flow): nhận yêu cầu từ ui, gọi bo/utils/entity và trả kết quả về ui
   ├── entity/       # Lớp thực thể/model (vd: Student, Product)
   ├── ui/           # User interface — menu, nhập/xuất, gọi xuống controller
   └── utils/        # Tiện ích: validation, input scanner, format...
   ```

   **Chiều phụ thuộc bắt buộc (cập nhật 2026-12-09 sau review bài J1.S.P0054):**
   - Luồng gọi đi **một chiều từ trên xuống**: `ui` → `controller` → `bo` / `utils` / `entity`.
   - **`controller` KHÔNG được giữ tham chiếu hay gọi ngược lên `ui`** (không gọi `ui.prompt...()`, `ui.showMessage(...)`, `ui.displayAll(...)`). `ui` chủ động nhập dữ liệu, gọi xuống `controller`, nhận dữ liệu/kết quả trả về rồi tự hiển thị.
   - **Thiết kế `bo` theo hướng tái sử dụng (cho người khác dùng được):** API public của `bo` phải rõ ràng, nhất quán về kiểu trả về và cách báo lỗi (không trộn lẫn kiểu hàm trả `boolean` với hàm ném `Exception` cùng tên gây hiểu lầm), tránh để các hàm overload mâu thuẫn vòng đời trạng thái bên trong (vd `lastId`, `contacts`).

   **Root package bọc ngoài (vd `contact.entity`) là TUỲ CHỌN** — giảng viên
   bộ môn đã chấp thuận (2026-12-02, bài J1.S.P0054). Ba bài cũ
   (`quicksort.*`, `checkformat.*`, `fruitshop.*`) giữ nguyên root package
   của chúng, không refactor; bài mới có thể để phẳng `entity`, `bo`, ...
   ngay dưới `src/`. Lý do bỏ yêu cầu: mỗi thời điểm chỉ làm 1 project nên
   rủi ro trùng tên class giữa các project là không thực tế.

   **`package-info.java` cũng TUỲ CHỌN** theo cùng quyết định trên (module
   `JavadocPackage` đã gỡ khỏi config CheckStyle).

3. **Coding convention:** Class = `PascalCase`, method/biến = `camelCase`,
   hằng số = `UPPER_SNAKE_CASE`, package = chữ thường; tên rõ nghĩa,
   nhất quán giữa các bài. Rà bằng CheckStyle trước khi nộp với config
   [`Config/checkstyle/lab211_checks.xml`](Config/checkstyle/lab211_checks.xml).

   Config này là `sun_checks.xml` (CheckStyle 6.15 — cùng engine với plugin
   netbeans-checkstyle) **đã bỏ 5 module Javadoc**: `JavadocMethod`,
   `JavadocType`, `JavadocVariable`, `JavadocStyle`, `JavadocPackage`. Lý do:
   đề bài LAB211 và README này đều không yêu cầu Javadoc; bắt Javadoc trên
   field private chỉ thêm boilerplate. Riêng `JavadocPackage` gỡ ngày
   2026-12-02 theo chấp thuận của giảng viên — `package-info.java` chuyển
   sang tuỳ chọn (xem rule #2 ở trên).

   **Giữ nguyên** hai module rẻ mà đáng giữ — `DesignForExtension` (khai báo
   `final` cho class không kế thừa) và `FinalParameters` (`final` trên mọi
   tham số) — cùng toàn bộ nhóm naming, `HiddenField`, `MagicNumber`,
   `AvoidInlineConditionals`, `LineLength` 80 ký tự.

   > Máy chấm có thể vẫn chạy `sun_checks.xml` gốc. Sạch dưới `sun_checks`
   > là tập cha của sạch dưới config này — nếu cần tuyệt đối an toàn thì
   > rà thêm bằng bản gốc.

## Môi trường sử dụng

| Công cụ | Phiên bản | Vị trí cài |
|---|---|---|
| JDK | 8 (Temurin 8u512) | `C:\Tools\jdk8` |
| NetBeans IDE | 8.0.2 | `C:\Tools\netbeans-8.0.2` |
| Apache Tomcat | 8.5.100 | `C:\Tools\apache-tomcat-8.5.100` |
| CheckStyle plugin | netbeans-checkstyle (sickboy.cz) | cài trong NetBeans |
| Javadoc | đi kèm JDK 8 (`javadoc.exe`) | `C:\Tools\jdk8\bin` |

> Lưu ý: JDK 17 vẫn giữ nguyên cho project khác; NetBeans 8.0.2 chạy bằng JDK 8
> (cấu hình `jdkhome` trong `netbeans.conf`), không ảnh hưởng `JAVA_HOME` hệ thống.

## Trạng thái cấu hình NetBeans (đã xong sẵn)

1. **Tomcat đã được đăng ký** trong `Services > Servers` với tên *Apache Tomcat 8.5.100*
   (HTTP 8080, shutdown 8005, user manager `ide` — mật khẩu nằm trong
   `%APPDATA%\NetBeans\8.0.2\config\J2EE\InstalledServers\.nbattrs` và
   `C:\Tools\apache-tomcat-8.5.100\conf\tomcat-users.xml`).
2. **CheckStyle** đã cài sẵn (cz.sickboy.netbeans.checkstyle 4.1.0):
   mở project → chuột phải → menu CheckStyle, hoặc `Window > Other > CheckStyle`.
3. **Javadoc**: chọn project → `Run > Generate Javadoc Project` (dùng `javadoc.exe` của JDK 8).

## Khởi động môi trường

- NetBeans: `C:\Tools\netbeans-8.0.2\bin\netbeans64.exe`
- Tomcat (chạy độc lập, không cần nếu deploy từ NetBeans):
  `C:\Tools\apache-tomcat-8.5.100\bin\startup.bat` → mở http://localhost:8080

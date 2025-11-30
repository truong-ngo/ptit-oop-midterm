# Project Quản lý Khóa học - Lập trình Hướng đối tượng

Đây là dự án giữa kỳ môn Lập trình Hướng đối tượng, xây dựng một ứng dụng desktop bằng Java Swing để quản lý thông tin các khóa học.

## Mã nguồn

-   **GitHub Repository:** [https://github.com/truong-ngo/ptit-oop-midterm.git](https://github.com/truong-ngo/ptit-oop-midterm.git)

## Tính năng chính

-   **Hiển thị danh sách khóa học:** Giao diện chính hiển thị danh sách các khóa học dưới dạng bảng.
-   **Tìm kiếm linh hoạt:** Hỗ trợ tìm kiếm theo nhiều tiêu chí (tên, mã, khoảng học phí).
-   **Thao tác trên từng dòng:** Cung cấp các nút **Xem**, **Sửa**, **Xóa** trực tiếp trên mỗi hàng của bảng.
-   **Thêm mới:** Chức năng thêm một khóa học mới thông qua một cửa sổ popup.
-   **Giao diện popup đa năng:** Một cửa sổ popup duy nhất được sử dụng cho cả 3 chức năng Xem, Sửa và Thêm, tự động điều chỉnh trạng thái (chỉ đọc hoặc cho phép chỉnh sửa).
-   **Xử lý lỗi:** Bắt và xử lý các lỗi phổ biến như nhập sai định dạng, dữ liệu không còn tồn tại (stale data).
-   **Lưu trữ dữ liệu:** Sử dụng cơ sở dữ liệu (thông qua JDBC) để lưu trữ thông tin khóa học.

## Cấu trúc Project

Dự án được tổ chức theo kiến trúc nhiều lớp (multi-layer) và áp dụng các mẫu thiết kế (Design Patterns) như Builder, Singleton, và custom TableModel để giúp mã nguồn trở nên sạch sẽ, dễ bảo trì và mở rộng.

```
G:/Education-Course/PTIT/Java/OOP/n01
├── .idea/         # Thư mục cấu hình của IntelliJ
├── src
│   └── main
│       ├── java
│       │   └── vn
│       │       └── truongngo
│       │           └── ptit
│       │               └── oop
│       │                   └── midterm
│       │                       ├── Application.java      # Điểm khởi đầu của ứng dụng
│       │                       ├── domain                # Chứa các lớp Entity (ví dụ: Course.java)
│       │                       ├── exception             # Chứa các lớp Exception tùy chỉnh (ví dụ: CourseNotFoundException)
│       │                       ├── persistence           # Tầng truy cập dữ liệu (Data Access Layer)
│       │                       │   ├── annotation        # Các annotation tùy chỉnh (@Id, @Table, @Column)
│       │                       │   ├── jdbc              # Các lớp xử lý JDBC (ConnectionPool, JdbcExecutor)
│       │                       │   ├── repository        # Lớp BaseRepository chung cho các thao tác CRUD
│       │                       │   └── specification     # Các lớp xây dựng truy vấn động (Criteria, CriteriaBuilder)
│       │                       ├── presentation          # Tầng giao diện người dùng (View Layer)
│       │                       │   ├── builder           # Các lớp Builder để "xây dựng" giao diện
│       │                       │   ├── config            # Các lớp cấu hình cho giao diện (GuiConfig, CourseTableColumn)
│       │                       │   ├── layer             # Các lớp giao diện chính (JFrame, JDialog)
│       │                       │   └── table             # Các lớp tùy chỉnh cho JTable (TableModel, CellRenderer, CellEditor)
│       │                       ├── service               # Tầng nghiệp vụ (Business Logic Layer)
│       │                       └── utils                 # Các lớp tiện ích (ví dụ: StringUtils)
│       └── resources/                                    # Chứa các tệp tài nguyên như script SQL, file cấu hình
├── .gitignore     # Các tệp và thư mục được Git bỏ qua
├── pom.xml        # Tệp cấu hình của Maven
└── README.md      # Tệp tài liệu này
```

### Giải thích các tầng (Layers)

1.  **`presentation` (Tầng Giao diện):**
    *   Chịu trách nhiệm hiển thị giao diện và bắt các tương tác từ người dùng.
    *   **Không chứa logic nghiệp vụ.** Nó chỉ gọi các phương thức từ tầng `service`.
    *   Sử dụng mẫu **Builder** để tách biệt hoàn toàn code "xây dựng giao diện" ra khỏi code "xử lý sự kiện", giúp các lớp `JFrame` và `JDialog` rất gọn gàng.
    *   Sử dụng **TableModel tùy chỉnh** và **CellRenderer/CellEditor** để tạo ra một `JTable` mạnh mẽ, an toàn và có các nút bấm bên trong.

2.  **`service` (Tầng Nghiệp vụ):**
    *   Là cầu nối giữa tầng `presentation` và `persistence`.
    *   Chứa các logic nghiệp vụ chính (ví dụ: kiểm tra dữ liệu đầu vào, ném ra các exception nghiệp vụ như `CourseNotFoundException`).
    *   Sử dụng mẫu **Singleton** để đảm bảo chỉ có một instance duy nhất trong toàn ứng dụng.

3.  **`persistence` (Tầng Dữ liệu):**
    *   Chịu trách nhiệm hoàn toàn cho việc giao tiếp với cơ sở dữ liệu.
    *   Sử dụng **JDBC** và một **Connection Pool** để quản lý kết nối hiệu quả.
    *   Lớp `BaseRepository` được thiết kế chung chung (generic), sử dụng **Reflection** và các **Annotation** (`@Id`, `@Table`) để có thể tái sử dụng cho nhiều loại đối tượng khác nhau mà không cần viết lại code CRUD.
    *   Sử dụng **CriteriaBuilder** và **Specification Pattern** để xây dựng các truy vấn SQL động một cách an toàn và linh hoạt.

4.  **`domain` (Tầng Miền):**
    *   Chứa các lớp POJO (Plain Old Java Object) đại diện cho các thực thể trong thế giới thực, ví dụ như `Course`.

## Script SQL

Để khởi tạo cơ sở dữ liệu và bảng cần thiết cho dự án, hãy thực thi đoạn script SQL sau. Dự án được thiết kế để hoạt động với MySQL.

```sql
-- Tạo một cơ sở dữ liệu mới (nếu cần)
CREATE DATABASE IF NOT EXISTS course_management;

-- Sử dụng cơ sở dữ liệu vừa tạo
USE course_management;

-- Xóa bảng 'course' nếu nó đã tồn tại để tạo lại từ đầu
DROP TABLE IF EXISTS course;

-- Tạo bảng 'course'
CREATE TABLE course (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(255) NOT NULL,
    fee DOUBLE,
    duration INT,
    description TEXT,
    creator VARCHAR(100)
);

-- Thêm một vài dữ liệu mẫu để kiểm tra
INSERT INTO course (code, name, fee, duration, description, creator) VALUES
('OOP-101', 'Lập trình Hướng đối tượng', 1500000, 45, 'Khóa học cơ bản về các nguyên lý OOP.', 'Admin'),
('DB-102', 'Cơ sở dữ liệu SQL', 1200000, 40, 'Học về truy vấn và thiết kế CSDL quan hệ.', 'Admin'),
('WEB-201', 'Phát triển Web với React', 2500000, 60, 'Xây dựng ứng dụng web hiện đại.', 'Admin');

```

## Hướng dẫn chạy dự án

1.  **Cơ sở dữ liệu:**
    *   Cài đặt MySQL Server.
    *   Chạy đoạn script SQL ở trên để tạo cơ sở dữ liệu và bảng.
    *   Mở tệp `ConnectionPool.java` trong package `persistence.jdbc` và **cập nhật lại thông tin kết nối** (URL, username, password) cho phù hợp với cấu hình MySQL của bạn.

2.  **Build dự án:**
    *   Mở dự án bằng IntelliJ IDEA.
    *   Đảm bảo rằng các thư viện (dependencies), đặc biệt là MySQL Connector/J, đã được thêm vào trong tệp `pom.xml`.
    *   IntelliJ sẽ tự động tải các thư viện cần thiết.

3.  **Chạy ứng dụng:**
    *   Tìm đến lớp `Application.java` trong package `vn.truongngo.ptit.oop.midterm`.
    *   Nhấp chuột phải vào tệp và chọn **Run 'Application.main()'**.

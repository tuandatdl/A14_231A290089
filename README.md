# INT4211 - LẬP TRÌNH TRÊN CÁC THIẾT BỊ DI ĐỘNG
## BÁO CÁO THỰC HÀNH LAB A14: GỠ LỖI, KIỂM THỬ & ĐÓNG GÓI ỨNG DỤNG

---

### THÔNG TIN SINH VIÊN
* **Họ và tên:** Đỗ Lê Tuấn Đạt
* **Mã số sinh viên (MSSV):** 231A290089
* **Lớp học phần:** Lập trình thiết bị di động (INT4211)
* **Môi trường thực thi:** Android Studio trên macOS (Apple Silicon)
* **Thiết bị thử nghiệm:** Máy ảo Pixel 8 (Android API 34 – arm64)

---

### CÁC MỤC ĐÃ HOÀN THÀNH

#### 1. Tách 2 lớp logic thuần Java & chuẩn hóa Logcat (`TAG = "A14_231A290089"`)
* **`DiemUtil.java`:** Tách thuần Java (không import `android.*`) gồm `trungBinhCoTrongSo`, `xepLoai`, `demDat`, `tiLeDat`.
* **`ValidateUtil.java`:** Tách thuần Java gồm `kiemTraMaSv`, `kiemTraHoTen`, `kiemTraEmail`, `kiemTraDiem`.
* Tích hợp vào `FormActivity.java` và `MainActivity.java` (hiển thị xếp loại & tỉ lệ đạt trên `tvThongKe`), chuẩn hóa toàn bộ Logcat với `TAG = "A14_231A290089"`, loại bỏ hoàn toàn `System.out.println`.

#### 2. Bộ 22 hàm Unit Test JUnit (`./gradlew testDebugUnitTest`)
* **`DiemUtilTest.java`:** 11 hàm `@Test` kiểm tra trung bình có trọng số, ngoại lệ (`assertThrows`), các mốc biên xếp loại, xử lý phần tử `null` và chia thực `100.0`.
* **`ValidateUtilTest.java`:** 11 hàm `@Test` dùng `@Before` kiểm tra dữ liệu hợp lệ, khoảng trắng hai đầu, sai định dạng, `null`/rỗng.
* Kết quả: **22/22 passed (100%)**.

#### 3. Gỡ lỗi Android Studio (Breakpoint, Variables & Evaluate Expression)
* Đặt Breakpoint tại `tvThongKe.setText(...)` trong `MainActivity.napLai()`, kiểm tra giá trị biến thật trong cửa sổ **Variables** và thử nghiệm `DiemUtil.xepLoai(9.0)` bằng **Evaluate Expression** (`"Xuất sắc"`).

#### 4. Ký số Release APK, cấu hình ProGuard/R8 & đo kích thước
* Tạo khóa ký RSA 2048-bit (`doan-int4211.jks` ngoài thư mục Git), bảo mật `keystore.properties` và `*.jks` trong `.gitignore`.
* Cấu hình `versionCode = 2`, `versionName = "1.1"`, `debug.applicationIdSuffix = ".debug"`, bật `isMinifyEnabled = true`, `isShrinkResources = true` và quy tắc giữ lớp trong `app/proguard-rules.pro`.
* **Hiệu quả R8:** giảm kích thước `app-release.apk` từ `5,616,988 bytes` (`5.36 MiB`) xuống `2,372,364 bytes` (`2.26 MiB`) — giảm **57.76%**.

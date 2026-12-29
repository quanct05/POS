# Phân Công Công Việc — Dự Án POS Desktop (4 Dev)

> **Kiến trúc:** Java Swing (FlatLaf + MigLayout) + JDBC thuần (`HikariCP`) + MySQL 8+  
> **Cơ sở dữ liệu:** 18 bảng (`V1__init_pos_schema.sql`, `V2__seed_initial_data.sql`)  
> **Nguyên tắc chia việc:** Dev 1 & Dev 2 phụ trách các màn hình **CRUD & giao diện cơ bản**; Dev 3 & Dev 4 phụ trách các phần **nghiệp vụ phức tạp, Transaction, quy đổi thùng/lô và báo cáo**.

---

## 1. Tổng quan phân chia theo phân hệ

| Thành viên | Phân hệ phụ trách | Mức độ | Bảng DB chính | Nhánh Git |
|---|---|---|---|---|
| **Dev 1** | Đăng nhập, Đổi mật khẩu, CRUD Nhân viên, Thông tin cửa hàng | Dễ | `vai_tro`, `tai_khoan`, `cau_hinh_cua_hang` | `feat/auth-staff` |
| **Dev 2** | CRUD Danh mục, Loại sản phẩm, Sản phẩm | Dễ | `danh_muc`, `loai_san_pham`, `san_pham` | `feat/catalog` |
| **Dev 3** | Quy cách thùng, Khách hàng, Bán hàng (POS), Hóa đơn & Trả hàng | Khó | `thung_san_pham`, `khach_hang`, `hoa_don`, `chi_tiet_hoa_don`, `thanh_toan`, `phieu_tra_hang`, `chi_tiet_tra_hang` | `feat/pos-sales` |
| **Dev 4** | Nhà cung cấp, Kho & Lô hàng, Dashboard, Báo cáo & Phân quyền `sys_role` | Khó | `nha_cung_cap`, `lo_hang`, `phieu_kho`, `chi_tiet_phieu_kho`, `sys_role` | `feat/inventory-report` |

---

## 2. Chi tiết đầu việc từng thành viên

### Dev 1 — Đăng nhập, Nhân viên & Thông tin cửa hàng *(Cơ bản)*
- [ ] Tạo `SessionContext` lưu user đang đăng nhập và kiểm tra vai trò cơ bản (`ADMIN`, `THU_NGAN`, `THU_KHO`).
- [ ] Tạo `LoginDialog` + `AuthService` (đăng nhập BCrypt, cập nhật `lan_dang_nhap_cuoi`), Đăng xuất và Đổi mật khẩu cá nhân.
- [ ] Nâng cấp `MainFrame`, `HeaderPanel`, `SidebarPanel`: ẩn/hiện menu theo vai trò, hiển thị tên nhân viên, nút Đăng xuất.
- [ ] Làm màn hình **Quản lý nhân viên** (`tai_khoan`: xem, tìm kiếm, thêm, sửa, khóa/mở khóa tài khoản).
- [ ] Làm màn hình **Thông tin cửa hàng** (`cau_hinh_cua_hang`: tên cửa hàng, SĐT, địa chỉ, VAT mặc định, % giảm tối đa, lời cảm ơn cuối hóa đơn).

---

### Dev 2 — Danh mục, Loại sản phẩm & Sản phẩm *(Cơ bản)*
- [ ] Làm màn hình + CRUD **Danh mục** (`danh_muc`: xem, tìm kiếm, thêm, sửa, ẩn `dang_hoat_dong`).
- [ ] Làm màn hình + CRUD **Loại sản phẩm** (`loai_san_pham`: chọn danh mục cha, tìm kiếm, thêm/sửa/ẩn).
- [ ] Làm màn hình + CRUD **Sản phẩm** (`san_pham` JOIN `loai_san_pham`: xem, tìm theo tên/mã vạch, lọc theo loại/danh mục, thêm, sửa giá nhập/bán, ngưỡng cảnh báo, chọn ảnh, ngừng kinh doanh).

---

### Dev 3 — Quy cách thùng, Khách hàng, Bán hàng POS, Hóa đơn & Trả hàng *(Nâng cao)*
- [ ] Làm phần **Quy cách thùng/lốc** (`thung_san_pham`: thêm/sửa/tắt quy cách thùng) và hàm tra cứu nhanh mã vạch lẻ/thùng.
- [ ] Làm màn hình + CRUD **Khách hàng** (`khach_hang`: tìm theo SĐT, xem điểm & lịch sử mua, **chặn xóa** bản ghi `la_mac_dinh = TRUE` `KHACH_LE`).
- [ ] Làm màn hình **Bán hàng (POS)**: quét mã vạch lẻ/thùng, giỏ hàng (`+` / `-` / xóa), chọn khách (mặc định `KHACH_LE`), giảm giá/VAT (`BigDecimal`), thanh toán & xem/in bill.
- [ ] Viết `PosCheckoutService` trong **1 JDBC Transaction** (`SELECT ... FOR UPDATE`, trừ tồn `san_pham` + `lo_hang` theo FEFO, lưu snapshot `chi_tiet_hoa_don` & `thanh_toan`, cộng điểm).
- [ ] Làm màn hình **Quản lý hóa đơn & Trả hàng** (`ReturnService`: tra cứu, xem chi tiết, in lại bill, trả hàng từng phần/toàn phần, hủy hóa đơn, hoàn tồn SP/lô).

---

### Dev 4 — Kho, Lô hàng, Nhà cung cấp, Dashboard, Báo cáo & Phân quyền chi tiết *(Nâng cao)*
- [ ] Làm màn hình + CRUD **Nhà cung cấp** (`nha_cung_cap`: thông tin liên hệ, mã số thuế, lịch sử nhập hàng).
- [ ] Làm màn hình **Quản lý kho & Lô hàng** (`InventoryService` trong **1 JDBC Transaction**):
  - Lập phiếu `NHAP_KHO` (bắt buộc NCC, hỗ trợ nhập lẻ/thùng và nhập theo lô NSX/HSD).
  - Lập phiếu `KIEM_KE`, `XUAT_HUY` (chặn tồn âm trên SP và lô).
  - Cảnh báo hàng sắp hết (`so_luong_ton <= nguong_canh_bao_ton`) và lô sắp hết hạn (`han_su_dung`).
- [ ] Hoàn thiện **Dashboard** (`HomePanel`): doanh thu hôm nay, số hóa đơn, SP sắp hết/hết hạn, top sản phẩm bán chạy.
- [ ] Làm màn hình **Báo cáo & Thống kê**: lọc ngày/tháng/năm, doanh thu, lợi nhuận (`gia_von_luu`), tồn kho và xuất Excel `.xlsx` bằng Apache POI.
- [ ] Làm màn hình **Phân quyền chi tiết** (`sys_role`: cấu hình quyền `VIEW / CREATE / UPDATE / DELETE / EXPORT` theo từng menu cho mỗi vai trò).

-- =========================================================
-- V2: Dữ liệu khởi tạo mặc định (MySQL 8+)
-- =========================================================

INSERT IGNORE INTO vai_tro (ma_code, ten_vai_tro) VALUES
    ('ADMIN', 'Quản trị viên'),
    ('THU_NGAN', 'Nhân viên thu ngân'),
    ('THU_KHO', 'Nhân viên thủ kho');

INSERT IGNORE INTO khach_hang (ma_code, ho_ten, la_mac_dinh) VALUES
    ('KHACH_LE', 'Khách lẻ', TRUE);

INSERT INTO cau_hinh_cua_hang (ten_cua_hang, thue_suat_mac_dinh, giam_gia_toi_da, kho_giay, chan_trang_hoa_don)
SELECT 'Cửa hàng POS', 0.00, 100.00, '80MM', 'Cảm ơn quý khách và hẹn gặp lại!'
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM cau_hinh_cua_hang);

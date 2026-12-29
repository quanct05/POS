
-- 1. NHÓM HỆ THỐNG, TÀI KHOẢN & CẤU HÌNH

CREATE TABLE IF NOT EXISTS vai_tro (
    ma_vai_tro  INT AUTO_INCREMENT PRIMARY KEY,
    ma_code     VARCHAR(30)  NOT NULL UNIQUE,
    ten_vai_tro VARCHAR(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS sys_role (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    ma_menu    VARCHAR(50) NOT NULL,
    `function` VARCHAR(50) NOT NULL,
    vai_tro_id INT         NOT NULL,
    CONSTRAINT fk_sys_role_vai_tro   FOREIGN KEY (vai_tro_id) REFERENCES vai_tro(ma_vai_tro),
    CONSTRAINT uq_sys_role_menu_func UNIQUE (vai_tro_id, ma_menu, `function`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS sys_role (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    ma_menu    VARCHAR(50) NOT NULL,
    `function` VARCHAR(50) NOT NULL,
    vai_tro_id INT         NOT NULL,
    CONSTRAINT fk_sys_role_vai_tro   FOREIGN KEY (vai_tro_id) REFERENCES vai_tro(ma_vai_tro),
    CONSTRAINT uq_sys_role_menu_func UNIQUE (vai_tro_id, ma_menu, `function`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;


CREATE TABLE IF NOT EXISTS tai_khoan (
    ma_tai_khoan       BIGINT AUTO_INCREMENT PRIMARY KEY,
    ma_vai_tro         INT          NOT NULL,
    ma_code            VARCHAR(30)  NOT NULL UNIQUE,
    ho_ten             VARCHAR(120) NOT NULL,
    so_dien_thoai      VARCHAR(20),
    email              VARCHAR(120),
    ten_dang_nhap      VARCHAR(60)  NOT NULL UNIQUE,
    mat_khau_ma_hoa    VARCHAR(255) NOT NULL,
    trang_thai         VARCHAR(20)  NOT NULL DEFAULT 'HOAT_DONG',
    dang_hoat_dong     BOOLEAN      NOT NULL DEFAULT TRUE,
    lan_dang_nhap_cuoi DATETIME,
    ngay_tao           DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_tai_khoan_vai_tro FOREIGN KEY (ma_vai_tro) REFERENCES vai_tro(ma_vai_tro)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS cau_hinh_cua_hang (
    ma_cau_hinh        BIGINT AUTO_INCREMENT PRIMARY KEY,
    ten_cua_hang       VARCHAR(180)  NOT NULL,
    so_dien_thoai      VARCHAR(20),
    email              VARCHAR(120),
    dia_chi            VARCHAR(255),
    ma_so_thue         VARCHAR(40),
    thue_suat_mac_dinh DECIMAL(5,2)  NOT NULL DEFAULT 0.00,
    giam_gia_toi_da    DECIMAL(5,2)  NOT NULL DEFAULT 100.00,
    ten_may_in         VARCHAR(120),
    kho_giay           VARCHAR(20)   NOT NULL DEFAULT '80MM',
    chan_trang_hoa_don VARCHAR(255),
    ngay_cap_nhat      DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 2. NHÓM DANH MỤC, SẢN PHẨM, QUY CÁCH THÙNG & LÔ HÀNG

CREATE TABLE IF NOT EXISTS danh_muc (
    ma_danh_muc    BIGINT AUTO_INCREMENT PRIMARY KEY,
    ma_code        VARCHAR(30)  NOT NULL UNIQUE,
    ten_danh_muc   VARCHAR(120) NOT NULL,
    mo_ta          VARCHAR(255),
    dang_hoat_dong BOOLEAN      NOT NULL DEFAULT TRUE,
    ngay_tao       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS loai_san_pham (
    ma_loai        BIGINT AUTO_INCREMENT PRIMARY KEY,
    ma_danh_muc    BIGINT       NOT NULL,
    ma_code        VARCHAR(30)  NOT NULL UNIQUE,
    ten_loai       VARCHAR(120) NOT NULL,
    mo_ta          VARCHAR(255),
    dang_hoat_dong BOOLEAN      NOT NULL DEFAULT TRUE,
    ngay_tao       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_loai_sp_danh_muc FOREIGN KEY (ma_danh_muc) REFERENCES danh_muc(ma_danh_muc)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS san_pham (
    ma_san_pham         BIGINT AUTO_INCREMENT PRIMARY KEY,
    ma_loai             BIGINT        NOT NULL,
    loai_lo             VARCHAR(30)   NOT NULL DEFAULT 'KHONG',
    ma_vach             VARCHAR(64)   UNIQUE,
    ten_san_pham        VARCHAR(200)  NOT NULL,
    don_vi_tinh         VARCHAR(30)   NOT NULL DEFAULT 'Cái',
    gia_nhap            DECIMAL(15,2) NOT NULL DEFAULT 0.00,
    gia_ban             DECIMAL(15,2) NOT NULL DEFAULT 0.00,
    so_luong_ton        INT           NOT NULL DEFAULT 0,
    nguong_canh_bao_ton INT           NOT NULL DEFAULT 5,
    duong_dan_anh       VARCHAR(255),
    dang_hoat_dong      BOOLEAN       NOT NULL DEFAULT TRUE,
    ngay_tao            DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    ngay_cap_nhat       DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_san_pham_loai FOREIGN KEY (ma_loai) REFERENCES loai_san_pham(ma_loai),
    INDEX idx_san_pham_ten (ten_san_pham),
    INDEX idx_san_pham_loai (ma_loai)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS thung_san_pham (
    ma_thung       BIGINT AUTO_INCREMENT PRIMARY KEY,
    ma_san_pham    BIGINT        NOT NULL,
    ma_vach_thung  VARCHAR(64)   UNIQUE,
    ten_thung      VARCHAR(100)  NOT NULL,
    so_luong_con   INT           NOT NULL CHECK (so_luong_con > 0),
    gia_ban_thung  DECIMAL(15,2) NOT NULL DEFAULT 0.00,
    dang_hoat_dong BOOLEAN       NOT NULL DEFAULT TRUE,
    CONSTRAINT fk_thung_san_pham FOREIGN KEY (ma_san_pham) REFERENCES san_pham(ma_san_pham),
    INDEX idx_thung_san_pham_sp (ma_san_pham)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS lo_hang (
    ma_lo         BIGINT AUTO_INCREMENT PRIMARY KEY,
    ma_san_pham   BIGINT        NOT NULL,
    so_lo         VARCHAR(60)   NOT NULL,
    ngay_san_xuat DATE,
    han_su_dung   DATE,
    gia_nhap      DECIMAL(15,2) NOT NULL DEFAULT 0.00,
    so_luong_ton  INT           NOT NULL DEFAULT 0,
    trang_thai    VARCHAR(20)   NOT NULL DEFAULT 'HOAT_DONG',
    ngay_tao      DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_lo_hang_san_pham FOREIGN KEY (ma_san_pham) REFERENCES san_pham(ma_san_pham),
    CONSTRAINT uq_lo_hang_sp_so_lo UNIQUE (ma_san_pham, so_lo),
    INDEX idx_lo_hang_hsd (han_su_dung)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 3. NHÓM ĐỐI TÁC (KHÁCH HÀNG & NHÀ CUNG CẤP)

CREATE TABLE IF NOT EXISTS khach_hang (
    ma_khach_hang BIGINT AUTO_INCREMENT PRIMARY KEY,
    ma_code       VARCHAR(30)  NOT NULL UNIQUE,
    ho_ten        VARCHAR(120) NOT NULL,
    so_dien_thoai VARCHAR(20),
    email         VARCHAR(120),
    dia_chi       VARCHAR(255),
    diem_tich_luy INT          NOT NULL DEFAULT 0,
    la_mac_dinh   BOOLEAN      NOT NULL DEFAULT FALSE,
    ngay_tao      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_khach_hang_sdt (so_dien_thoai)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS nha_cung_cap (
    ma_nha_cung_cap  BIGINT AUTO_INCREMENT PRIMARY KEY,
    ma_code          VARCHAR(30)  NOT NULL UNIQUE,
    ten_nha_cung_cap VARCHAR(180) NOT NULL,
    nguoi_lien_he    VARCHAR(120),
    so_dien_thoai    VARCHAR(20),
    email            VARCHAR(120),
    dia_chi          VARCHAR(255),
    ma_so_thue       VARCHAR(40),
    dang_hoat_dong   BOOLEAN      NOT NULL DEFAULT TRUE,
    ngay_tao         DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 4. NHÓM BÁN HÀNG POS & THANH TOÁN

CREATE TABLE IF NOT EXISTS hoa_don (
    ma_hoa_don            BIGINT AUTO_INCREMENT PRIMARY KEY,
    so_hoa_don            VARCHAR(40)   NOT NULL UNIQUE,
    ma_khach_hang         BIGINT        NOT NULL,
    ma_tai_khoan_thu_ngan BIGINT        NOT NULL,
    tong_tien_hang        DECIMAL(15,2) NOT NULL,
    tien_giam_gia         DECIMAL(15,2) NOT NULL DEFAULT 0.00,
    tien_thue             DECIMAL(15,2) NOT NULL DEFAULT 0.00,
    tong_thanh_toan       DECIMAL(15,2) NOT NULL,
    trang_thai            VARCHAR(20)   NOT NULL DEFAULT 'DA_THANH_TOAN',
    ghi_chu               VARCHAR(255),
    ngay_tao              DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_hoa_don_khach_hang FOREIGN KEY (ma_khach_hang) REFERENCES khach_hang(ma_khach_hang),
    CONSTRAINT fk_hoa_don_thu_ngan   FOREIGN KEY (ma_tai_khoan_thu_ngan) REFERENCES tai_khoan(ma_tai_khoan),
    INDEX idx_hoa_don_ngay_trang_thai (ngay_tao, trang_thai)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS chi_tiet_hoa_don (
    ma_chi_tiet          BIGINT AUTO_INCREMENT PRIMARY KEY,
    ma_hoa_don           BIGINT        NOT NULL,
    ma_san_pham          BIGINT        NOT NULL,
    ma_thung             BIGINT        NULL,
    ma_lo                BIGINT        NULL,
    ten_san_pham_luu     VARCHAR(200)  NOT NULL,
    ma_vach_luu          VARCHAR(64),
    so_luong             INT           NOT NULL,
    so_luong_con_quy_doi INT           NOT NULL DEFAULT 1,
    gia_von_luu          DECIMAL(15,2) NOT NULL,
    don_gia_ban          DECIMAL(15,2) NOT NULL,
    tien_giam_gia        DECIMAL(15,2) NOT NULL DEFAULT 0.00,
    thanh_tien           DECIMAL(15,2) NOT NULL,
    CONSTRAINT fk_cthd_hoa_don  FOREIGN KEY (ma_hoa_don)  REFERENCES hoa_don(ma_hoa_don),
    CONSTRAINT fk_cthd_san_pham FOREIGN KEY (ma_san_pham) REFERENCES san_pham(ma_san_pham),
    CONSTRAINT fk_cthd_thung    FOREIGN KEY (ma_thung)    REFERENCES thung_san_pham(ma_thung),
    CONSTRAINT fk_cthd_lo       FOREIGN KEY (ma_lo)       REFERENCES lo_hang(ma_lo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS thanh_toan (
    ma_thanh_toan        BIGINT AUTO_INCREMENT PRIMARY KEY,
    ma_hoa_don           BIGINT        NOT NULL,
    phuong_thuc          VARCHAR(30)   NOT NULL,
    so_tien              DECIMAL(15,2) NOT NULL,
    thoi_gian_thanh_toan DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_thanh_toan_hoa_don FOREIGN KEY (ma_hoa_don) REFERENCES hoa_don(ma_hoa_don)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 5. NHÓM NHẬP XUẤT KHO & TRẢ HÀNG

CREATE TABLE IF NOT EXISTS phieu_kho (
    ma_phieu_kho         BIGINT AUTO_INCREMENT PRIMARY KEY,
    so_phieu             VARCHAR(40)   NOT NULL UNIQUE,
    loai_phieu           VARCHAR(20)   NOT NULL,
    ma_nha_cung_cap      BIGINT        NULL,
    ma_tai_khoan_lap     BIGINT        NOT NULL,
    ma_hoa_don_lien_quan BIGINT        NULL,
    tong_gia_tri         DECIMAL(15,2) NOT NULL DEFAULT 0.00,
    ghi_chu              VARCHAR(255),
    trang_thai           VARCHAR(20)   NOT NULL DEFAULT 'HOAN_TAT',
    ngay_tao             DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_phieu_kho_ncc       FOREIGN KEY (ma_nha_cung_cap)      REFERENCES nha_cung_cap(ma_nha_cung_cap),
    CONSTRAINT fk_phieu_kho_tai_khoan FOREIGN KEY (ma_tai_khoan_lap)     REFERENCES tai_khoan(ma_tai_khoan),
    CONSTRAINT fk_phieu_kho_hoa_don   FOREIGN KEY (ma_hoa_don_lien_quan) REFERENCES hoa_don(ma_hoa_don),
    INDEX idx_phieu_kho_loai_ngay (loai_phieu, ngay_tao),
    INDEX idx_phieu_kho_ncc (ma_nha_cung_cap)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS chi_tiet_phieu_kho (
    ma_chi_tiet_phieu  BIGINT AUTO_INCREMENT PRIMARY KEY,
    ma_phieu_kho       BIGINT        NOT NULL,
    ma_san_pham        BIGINT        NOT NULL,
    ma_thung           BIGINT        NULL,
    ma_lo              BIGINT        NULL,
    bien_dong_so_luong INT           NOT NULL,
    don_gia_von        DECIMAL(15,2) NOT NULL DEFAULT 0.00,
    thanh_tien         DECIMAL(15,2) NOT NULL DEFAULT 0.00,
    ly_do              VARCHAR(120),
    CONSTRAINT fk_ctpk_phieu_kho FOREIGN KEY (ma_phieu_kho) REFERENCES phieu_kho(ma_phieu_kho),
    CONSTRAINT fk_ctpk_san_pham  FOREIGN KEY (ma_san_pham)  REFERENCES san_pham(ma_san_pham),
    CONSTRAINT fk_ctpk_thung     FOREIGN KEY (ma_thung)     REFERENCES thung_san_pham(ma_thung),
    CONSTRAINT fk_ctpk_lo        FOREIGN KEY (ma_lo)        REFERENCES lo_hang(ma_lo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS phieu_tra_hang (
    ma_phieu_tra          BIGINT AUTO_INCREMENT PRIMARY KEY,
    so_phieu_tra          VARCHAR(40)   NOT NULL UNIQUE,
    ma_hoa_don            BIGINT        NOT NULL,
    ma_tai_khoan_xu_ly    BIGINT        NOT NULL,
    phuong_thuc_hoan_tien VARCHAR(30)   NOT NULL,
    so_tien_hoan          DECIMAL(15,2) NOT NULL,
    ly_do                 VARCHAR(255),
    ngay_tao              DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_pth_hoa_don   FOREIGN KEY (ma_hoa_don)         REFERENCES hoa_don(ma_hoa_don),
    CONSTRAINT fk_pth_tai_khoan FOREIGN KEY (ma_tai_khoan_xu_ly) REFERENCES tai_khoan(ma_tai_khoan),
    INDEX idx_phieu_tra_hang_hoa_don (ma_hoa_don)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS chi_tiet_tra_hang (
    ma_chi_tiet_tra     BIGINT AUTO_INCREMENT PRIMARY KEY,
    ma_phieu_tra        BIGINT        NOT NULL,
    ma_chi_tiet_hoa_don BIGINT        NOT NULL,
    so_luong_tra        INT           NOT NULL,
    tien_hoan_dong      DECIMAL(15,2) NOT NULL,
    nhap_lai_kho        BOOLEAN       NOT NULL DEFAULT TRUE,
    CONSTRAINT fk_ctth_phieu_tra FOREIGN KEY (ma_phieu_tra)        REFERENCES phieu_tra_hang(ma_phieu_tra),
    CONSTRAINT fk_ctth_cthd      FOREIGN KEY (ma_chi_tiet_hoa_don) REFERENCES chi_tiet_hoa_don(ma_chi_tiet)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

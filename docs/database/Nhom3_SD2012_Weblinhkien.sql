CREATE DATABASE Nhom3_SD2012_Weblinhkien;
GO

USE Nhom3_SD2012_Weblinhkien;
GO

-- ADMIN
CREATE TABLE Admin (
    MaAdmin INT IDENTITY(1,1) PRIMARY KEY,
    HoTen NVARCHAR(100) NOT NULL,
    Username VARCHAR(50) NOT NULL UNIQUE,
    Email VARCHAR(100) UNIQUE,
    Password VARCHAR(255) NOT NULL,
    SDT VARCHAR(15),
    NgayTao DATETIME DEFAULT GETDATE(),
    TrangThai BIT DEFAULT 1
);

-- EMPLOYEE
CREATE TABLE Employee (
    MaNV INT IDENTITY(1,1) PRIMARY KEY,
    HoTen NVARCHAR(100) NOT NULL,
    Username VARCHAR(50) NOT NULL UNIQUE,
    Email VARCHAR(100) UNIQUE,
    Password VARCHAR(255) NOT NULL,
    SDT VARCHAR(15),
    NgayTao DATETIME DEFAULT GETDATE(),
    TrangThai BIT DEFAULT 1
);

-- USER
CREATE TABLE Users (
    MaKH INT IDENTITY(1,1) PRIMARY KEY,
    FullName NVARCHAR(100) NOT NULL,
    SDT VARCHAR(15) UNIQUE,
    Email VARCHAR(100) UNIQUE,
    Password VARCHAR(255) NOT NULL,
    Address NVARCHAR(MAX),
    TrangThai BIT DEFAULT 1
);

-- DANH MUC
CREATE TABLE DanhMuc (
    MaDM INT IDENTITY(1,1) PRIMARY KEY,
    TenDanhMuc NVARCHAR(100) NOT NULL,
    GhiChu NVARCHAR(MAX)
);

-- KHUYEN MAI
CREATE TABLE KhuyenMai (
    MaKM INT IDENTITY(1,1) PRIMARY KEY,
    LoaiKM NVARCHAR(100),
    PhanTramGiam DECIMAL(5,2),
    NgayBatDau DATE,
    NgayKetThuc DATE,
    MoTa NVARCHAR(MAX),
    TrangThai BIT DEFAULT 1
);

-- SAN PHAM
CREATE TABLE SanPham (
    MaSP INT IDENTITY(1,1) PRIMARY KEY,
    TenSP NVARCHAR(255) NOT NULL,
    SoLuong INT DEFAULT 0,
    MoTa NVARCHAR(MAX),
    GiaThanh DECIMAL(15,2),
    UrlHinhAnh NVARCHAR(MAX),
    MaDM INT,
    MaNV INT,
    MaKM INT,
    NguonGoc NVARCHAR(100),
    TrangThai BIT DEFAULT 1,

    CONSTRAINT FK_SP_DM FOREIGN KEY (MaDM) REFERENCES DanhMuc(MaDM),
    CONSTRAINT FK_SP_NV FOREIGN KEY (MaNV) REFERENCES Employee(MaNV),
    CONSTRAINT FK_SP_KM FOREIGN KEY (MaKM) REFERENCES KhuyenMai(MaKM)
);

-- THANH TOAN
CREATE TABLE ThanhToan (
    MaThanhToan INT IDENTITY(1,1) PRIMARY KEY,
    PhuongThuc NVARCHAR(100),
    TrangThai NVARCHAR(50),
    ThoiGian DATETIME,
    MaGiaoDich VARCHAR(100)
);

-- HOA DON
CREATE TABLE HoaDon (
    MaHD INT IDENTITY(1,1) PRIMARY KEY,
    MaKH INT,
    MaThanhToan INT,
    TongGia DECIMAL(15,2),
    QRThanhToan NVARCHAR(MAX),
    NgayThanhToan DATETIME,
    TrangThai NVARCHAR(50),

    CONSTRAINT FK_HD_KH FOREIGN KEY (MaKH) REFERENCES Users(MaKH),
    CONSTRAINT FK_HD_TT FOREIGN KEY (MaThanhToan) REFERENCES ThanhToan(MaThanhToan)
);

-- HOA DON CHI TIET
CREATE TABLE HoaDonChiTiet (
    MaHDCT INT IDENTITY(1,1) PRIMARY KEY,
    MaHD INT,
    MaSP INT,
    SoLuong INT,
    DonGia DECIMAL(15,2),
    TongGia DECIMAL(15,2),

    CONSTRAINT FK_HDCT_HD FOREIGN KEY (MaHD) REFERENCES HoaDon(MaHD),
    CONSTRAINT FK_HDCT_SP FOREIGN KEY (MaSP) REFERENCES SanPham(MaSP)
);

-- DANH GIA
CREATE TABLE DanhGia (
    MaDG INT IDENTITY(1,1) PRIMARY KEY,
    MaKH INT,
    MaSP INT,
    SoSao INT CHECK (SoSao BETWEEN 1 AND 5),
    NoiDungDanhGia NVARCHAR(MAX),
    Anh NVARCHAR(MAX),
    ThoiGian DATETIME,

    CONSTRAINT FK_DG_KH FOREIGN KEY (MaKH) REFERENCES Users(MaKH),
    CONSTRAINT FK_DG_SP FOREIGN KEY (MaSP) REFERENCES SanPham(MaSP)
);

-- NHAT KY
CREATE TABLE NhatKy (
    MaNK INT IDENTITY(1,1) PRIMARY KEY,
    MaNV INT,
    MaAdmin INT,
    HanhDong NVARCHAR(255),
    MoTa NVARCHAR(MAX),
    ThoiGian DATETIME DEFAULT GETDATE(),

    CONSTRAINT FK_NK_NV FOREIGN KEY (MaNV) REFERENCES Employee(MaNV),
    CONSTRAINT FK_NK_ADMIN FOREIGN KEY (MaAdmin) REFERENCES Admin(MaAdmin)
);

-- GIO HANG
CREATE TABLE GioHang (
    MaGH INT IDENTITY(1,1) PRIMARY KEY,
    MaKH INT,
    NgayTao DATETIME,
    TrangThai BIT DEFAULT 1,

    CONSTRAINT FK_GH_KH FOREIGN KEY (MaKH) REFERENCES Users(MaKH)
);

-- GIO HANG CHI TIET
CREATE TABLE GioHangChiTiet (
    MaGHCT INT IDENTITY(1,1) PRIMARY KEY,
    MaGH INT,
    MaSP INT,
    SoLuong INT,
    DonGia DECIMAL(15,2),
    TongGia DECIMAL(15,2),

    CONSTRAINT FK_GHCT_GH FOREIGN KEY (MaGH) REFERENCES GioHang(MaGH),
    CONSTRAINT FK_GHCT_SP FOREIGN KEY (MaSP) REFERENCES SanPham(MaSP)
);

-- THONG KE
CREATE TABLE ThongKe (
    MaThongKe INT IDENTITY(1,1) PRIMARY KEY,
    TongSanPham INT DEFAULT 0,
    TongKhachHang INT DEFAULT 0,
    TongNhanVien INT DEFAULT 0,
    TongHoaDon INT DEFAULT 0,
    ThoiGianCapNhat DATETIME DEFAULT GETDATE()
);

-- SEED DATA
INSERT INTO Admin (HoTen, Username, Email, Password, SDT)
VALUES
(N'Nguyễn Văn A', 'admin01', 'admin@gmail.com', '123456', '0901234567'),
(N'Nguyễn Ngọc Minh Anh', 'admin02', 'anhnguyen@gmail.com', '123', '0962025259');

INSERT INTO Employee (HoTen, Username, Email, Password, SDT)
VALUES
(N'Nguyễn Văn A', 'employee01', 'employee1@gmail.com', '123456', '0911111111');

INSERT INTO Users (FullName, SDT, Email, Password, Address)
VALUES
(N'Lê Hoàng User', '0987654321', 'user@gmail.com', '123456', N'TP Hồ Chí Minh'),
(N'Nguyễn Văn C', '0988888888', 'user2@gmail.com', '123456', N'Hà Nội');

INSERT INTO DanhMuc (TenDanhMuc, GhiChu)
VALUES
(N'CPU', N'Bộ xử lý máy tính'),
(N'Mainboard', N'Bo mạch chủ'),
(N'RAM', N'Bộ nhớ RAM'),
(N'SSD', N'Ổ cứng SSD'),
(N'HDD', N'Ổ cứng HDD'),
(N'VGA', N'Card đồ họa'),
(N'Nguồn', N'Bộ nguồn máy tính'),
(N'Case', N'Vỏ máy tính');

INSERT INTO KhuyenMai (LoaiKM, PhanTramGiam, NgayBatDau, NgayKetThuc, MoTa)
VALUES
(N'Giảm giá hè', 10, '2026-06-01', '2026-07-30', N'Khuyến mãi mùa hè');

INSERT INTO SanPham
(TenSP, SoLuong, MoTa, GiaThanh, UrlHinhAnh, MaDM, MaNV, MaKM, NguonGoc)
VALUES
(N'Intel Core i5-14400F', 30, N'CPU Intel Core i5 thế hệ 14', 5490000, 'https://cdn.tgdd.vn/Products/Images/2162/320845/intel-core-i5-14400f-thumb-600x600.jpg', 1, 1, 1, N'Việt Nam'),
(N'ASUS Prime B760M-K', 15, N'Mainboard Intel B760', 2890000, 'https://dlcdnwebimgs.asus.com/gain/0C5B34A4-5C4D-4E70-8A9E-2A5A73D49F08', 2, 1, 1, N'Trung Quốc'),
(N'Kingston Fury Beast 16GB DDR4', 50, N'RAM DDR4 Bus 3200', 1090000, 'https://media.kingston.com/kingston/product/ktc-product-memory-fury-beast-ddr4-rgb-1-lg.jpg', 3, 1, 1, N'Trung Quốc'),
(N'Samsung 990 EVO 1TB', 25, N'SSD NVMe PCIe Gen4', 2390000, 'https://images.samsung.com/is/image/samsung/p6pim/vn/mz-v9e1t0bw/gallery/vn-990-evo-1tb-mz-v9e1t0bw-540319246', 4, 1, 1, N'Hàn Quốc'),
(N'WD Blue 1TB', 20, N'Ổ cứng HDD', 1190000, 'https://shop.westerndigital.com/content/dam/store/en-us/assets/products/internal-storage/wd-blue-hdd/gallery/wd-blue-hdd.png', 5, 1, 1, N'Thái Lan'),
(N'ASUS Dual RTX 4060 OC', 10, N'Card đồ họa RTX 4060', 8990000, 'https://dlcdnwebimgs.asus.com/gain/B4D5A3CB-70D8-4386-97D8-C38C89359D0D', 6, 1, 1, N'Trung Quốc'),
(N'Corsair CV650', 18, N'Nguồn 650W 80 Plus Bronze', 1490000, 'https://www.corsair.com/medias/sys_master/images/images/hb4/hfe/9115075733534/base-cv-series-config/Gallery/CV650-01.png', 7, 1, 1, N'Trung Quốc'),
(N'Xigmatek Gaming X', 12, N'Case Mid Tower', 990000, 'https://www.xigmatek.com/product_images/case/Gaming-X/Gaming-X-01.png', 8, 1, 1, N'Trung Quốc');

INSERT INTO ThanhToan (PhuongThuc, TrangThai, ThoiGian, MaGiaoDich)
VALUES
(N'Momo', N'Thành công', GETDATE(), 'GD001');

INSERT INTO HoaDon (MaKH, MaThanhToan, TongGia, QRThanhToan, NgayThanhToan, TrangThai)
VALUES
(1, 1, 5490000, N'QR001', GETDATE(), N'Đã thanh toán');

INSERT INTO HoaDonChiTiet (MaHD, MaSP, SoLuong, DonGia, TongGia)
VALUES
(1, 1, 1, 5490000, 5490000);

INSERT INTO DanhGia (MaKH, MaSP, SoSao, NoiDungDanhGia, Anh, ThoiGian)
VALUES
(1, 1, 5, N'Sản phẩm rất tốt', 'https://i.imgur.com/example.jpg', GETDATE());

INSERT INTO NhatKy (MaNV, MaAdmin, HanhDong, MoTa, ThoiGian)
VALUES
(1, 1, N'Thêm sản phẩm', N'Thêm Intel Core i5-14400F', GETDATE());

INSERT INTO GioHang (MaKH, NgayTao)
VALUES
(1, GETDATE());

INSERT INTO GioHangChiTiet (MaGH, MaSP, SoLuong, DonGia, TongGia)
VALUES
(1, 1, 1, 5490000, 5490000);

INSERT INTO ThongKe (TongSanPham, TongKhachHang, TongNhanVien, TongHoaDon)
VALUES
(8, 2, 2, 1);

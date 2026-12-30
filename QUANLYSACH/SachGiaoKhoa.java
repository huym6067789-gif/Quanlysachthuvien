public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan, String ngayNhap,
                        double donGia, int soLuong, String tinhTrang) {
        super(maSach, tenSach, nhaXuatBan, ngayNhap, donGia, soLuong);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    @Override
    public void nhapThongTin() {
        System.out.print("Nhap ma sach: ");
        maSach = sc.nextLine().trim();
        System.out.print("Nhap ten sach: ");
        tenSach = sc.nextLine().trim();
        System.out.print("Nhap nha xuat ban: ");
        nhaXuatBan = sc.nextLine().trim();
        System.out.print("Nhap ngay nhap: ");
        ngayNhap = sc.nextLine().trim();
        System.out.print("Nhap don gia: ");
        donGia = Double.parseDouble(sc.nextLine().trim().replace(",", "."));
        System.out.print("Nhap so luong: ");
        soLuong = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nhap tinh trang (Moi/Cu): ");
        tinhTrang = sc.nextLine().trim();
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi") || tinhTrang.equalsIgnoreCase("mới")) {
            return soLuong * donGia;
        }
        return soLuong * donGia * 0.5;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("--- Sach Giao Khoa ---");
        super.hienThiThongTin();
        System.out.println("Tinh trang: " + tinhTrang);
        System.out.printf("Thanh tien: %.2f%n", tinhThanhTien());
    }
}

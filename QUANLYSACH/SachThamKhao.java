public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tenSach, String nhaXuatBan, String ngayNhap,
                        double donGia, int soLuong, double thue) {
        super(maSach, tenSach, nhaXuatBan, ngayNhap, donGia, soLuong);
        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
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
        System.out.print("Nhap thue: ");
        thue = Double.parseDouble(sc.nextLine().trim().replace(",", "."));
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("--- Sach Tham Khao ---");
        super.hienThiThongTin();
        System.out.printf("Thue: %.2f%n", thue);
        System.out.printf("Thanh tien: %.2f%n", tinhThanhTien());
    }
}

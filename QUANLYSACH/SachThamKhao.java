public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tenSach, String nhaXuatBan, int namXuatBan,
                        String ngayNhap, double donGia, int soLuong, double thue)
            throws DuLieuKhongHopLeException {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, ngayNhap, donGia, soLuong);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) throws DuLieuKhongHopLeException {
        if (thue < 0) {
            throw new DuLieuKhongHopLeException("Thue khong duoc am!");
        }
        this.thue = thue;
    }

    @Override
    public void nhapThongTin() throws DuLieuKhongHopLeException {
        nhapThongTinChung(true);
        try {
            System.out.print("Nhap thue: ");
            setThue(Double.parseDouble(sc.nextLine().trim().replace(",", ".")));
        } catch (NumberFormatException e) {
            throw new DuLieuKhongHopLeException("Thue nhap vao khong hop le!");
        }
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

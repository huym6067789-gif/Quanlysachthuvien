public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan, int namXuatBan,
                        String ngayNhap, double donGia, int soLuong, String tinhTrang)
            throws DuLieuKhongHopLeException {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, ngayNhap, donGia, soLuong);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) throws DuLieuKhongHopLeException {
        if (tinhTrang == null) {
            throw new DuLieuKhongHopLeException("Tinh trang khong duoc de trong!");
        }
        String chuanHoa = tinhTrang.trim().toLowerCase();
        if (!chuanHoa.equals("moi") && !chuanHoa.equals("mới")
                && !chuanHoa.equals("cu") && !chuanHoa.equals("cũ")) {
            throw new DuLieuKhongHopLeException("Tinh trang chi duoc nhap 'Moi' hoac 'Cu'!");
        }
        this.tinhTrang = tinhTrang.trim();
    }

    @Override
    public void nhapThongTin() throws DuLieuKhongHopLeException {
        nhapThongTinChung(true);
        System.out.print("Nhap tinh trang (Moi/Cu): ");
        setTinhTrang(sc.nextLine());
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

import java.time.Year;
import java.util.Scanner;

public abstract class Sach implements IThanhtien {
    public static final Scanner sc = new Scanner(System.in);

    protected String maSach;
    protected String tenSach;
    protected String nhaXuatBan;
    protected int namXuatBan;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String nhaXuatBan, int namXuatBan,
                String ngayNhap, double donGia, int soLuong) throws DuLieuKhongHopLeException {
        setMaSach(maSach);
        setTenSach(tenSach);
        setNhaXuatBan(nhaXuatBan);
        setNamXuatBan(namXuatBan);
        setNgayNhap(ngayNhap);
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) throws DuLieuKhongHopLeException {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException("Ma sach khong duoc de trong!");
        }
        this.maSach = maSach.trim();
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) throws DuLieuKhongHopLeException {
        if (tenSach == null || tenSach.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException("Ten sach khong duoc de trong!");
        }
        this.tenSach = tenSach.trim();
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) throws DuLieuKhongHopLeException {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException("Nha xuat ban khong duoc de trong!");
        }
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) throws DuLieuKhongHopLeException {
        int namHienTai = Year.now().getValue();
        if (namXuatBan < 1900 || namXuatBan > namHienTai) {
            throw new DuLieuKhongHopLeException(
                    "Nam xuat ban phai nam trong khoang 1900 den " + namHienTai + "!");
        }
        this.namXuatBan = namXuatBan;
    }

    public String getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(String ngayNhap) throws DuLieuKhongHopLeException {
        if (ngayNhap == null || ngayNhap.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException("Ngay nhap khong duoc de trong!");
        }
        this.ngayNhap = ngayNhap.trim();
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) throws DuLieuKhongHopLeException {
        if (donGia < 0) {
            throw new DuLieuKhongHopLeException("Don gia khong duoc am!");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) throws DuLieuKhongHopLeException {
        if (soLuong <= 0) {
            throw new DuLieuKhongHopLeException("So luong phai lon hon 0!");
        }
        this.soLuong = soLuong;
    }

    protected void nhapThongTinChung(boolean nhapMa) throws DuLieuKhongHopLeException {
        try {
            if (nhapMa) {
                System.out.print("Nhap ma sach: ");
                setMaSach(sc.nextLine());
            }
            System.out.print("Nhap ten sach: ");
            setTenSach(sc.nextLine());
            System.out.print("Nhap nha xuat ban: ");
            setNhaXuatBan(sc.nextLine());
            System.out.print("Nhap nam xuat ban: ");
            setNamXuatBan(Integer.parseInt(sc.nextLine().trim()));
            System.out.print("Nhap ngay nhap: ");
            setNgayNhap(sc.nextLine());
            System.out.print("Nhap don gia: ");
            setDonGia(Double.parseDouble(sc.nextLine().trim().replace(",", ".")));
            System.out.print("Nhap so luong: ");
            setSoLuong(Integer.parseInt(sc.nextLine().trim()));
        } catch (NumberFormatException e) {
            throw new DuLieuKhongHopLeException("Du lieu so nhap vao khong hop le!");
        }
    }

    public abstract void nhapThongTin() throws DuLieuKhongHopLeException;

    public void hienThiThongTin() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ten sach: " + tenSach);
        System.out.println("Nha xuat ban: " + nhaXuatBan);
        System.out.println("Nam xuat ban: " + namXuatBan);
        System.out.println("Ngay nhap: " + ngayNhap);
        System.out.printf("Don gia: %.2f%n", donGia);
        System.out.println("So luong: " + soLuong);
    }

    @Override
    public abstract double tinhThanhTien();
}

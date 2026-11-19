import java.time.Year;

class Sach {
    // Yêu cầu 1: tất cả thuộc tính khai báo với từ khóa private
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private int soLuong;

    // Yêu cầu 4: constructor đầy đủ tham số
    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong) {
        this.maSach = maSach;
        this.tieuDe = tieuDe;
        this.tacGia = tacGia;
        setNamXuatBan(namXuatBan);
        setSoLuong(soLuong);
    }

    // Yêu cầu 2: getters (phương thức truy cập)
    public String getMaSach() {
        return maSach;
    }

    public String getTieuDe() {
        return tieuDe;
    }

    public String getTacGia() {
        return tacGia;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public int getSoLuong() {
        return soLuong;
    }

    // Yêu cầu 2: setters (phương thức sửa đổi)
    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public void setTieuDe(String tieuDe) {
        this.tieuDe = tieuDe;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    // Yêu cầu 3: namXuatBan phải > 0 và không lớn hơn năm hiện tại
    public void setNamXuatBan(int namXuatBan) {
        int currentYear = Year.now().getValue();
        if (namXuatBan > 0 && namXuatBan <= currentYear) {
            this.namXuatBan = namXuatBan;
        } else {
            System.out.println("=> Lỗi: năm xuất bản " + namXuatBan + " không hợp lệ (phải từ 1 đến " + currentYear + ").");
        }
    }

    // Yêu cầu 3: soLuong không được âm
    public void setSoLuong(int soLuong) {
        if (soLuong >= 0) {
            this.soLuong = soLuong;
        } else {
            System.out.println("=> Lỗi: số lượng " + soLuong + " không hợp lệ (phải >= 0).");
        }
    }
    public void hienThiThongTin() {
        System.out.println("Mã sách     : " + getMaSach());
        System.out.println("Tiêu đề     : " + getTieuDe());
        System.out.println("Tác giả     : " + getTacGia());
        System.out.println("Năm xuất bản: " + getNamXuatBan());
        System.out.println("Số lượng    : " + getSoLuong());
    }
}
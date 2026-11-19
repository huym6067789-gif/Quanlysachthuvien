public class main_BTT7_8 {
    public static void main(String[] args) {
        // Yêu cầu 4: tạo đối tượng bằng constructor đầy đủ tham số
        Sach sach1 = new Sach("S01", "Lập trình Java cơ bản", "Nguyễn Văn A", 2022, 10);
        sach1.hienThiThongTin();

        // Yêu cầu 2: dùng getter để đọc dữ liệu
        System.out.println("\nTiêu đề: " + sach1.getTieuDe() + " | Số lượng: " + sach1.getSoLuong());

        // Yêu cầu 3: dữ liệu sai bị setter từ chối, giá trị cũ được giữ nguyên
        System.out.println();
        sach1.setSoLuong(-5);
        sach1.setNamXuatBan(3000);

        // Yêu cầu 2: dùng setter để sửa dữ liệu hợp lệ
        sach1.setSoLuong(20);
        sach1.setNamXuatBan(2023);
        System.out.println();
        sach1.hienThiThongTin();

        // Yêu cầu 3 + 4: constructor cũng kiểm tra dữ liệu thông qua setter
        System.out.println();
        Sach sach2 = new Sach("S02", "Cấu trúc dữ liệu", "Trần Văn B", 2030, -2);
        sach2.hienThiThongTin();
    }
}
//yêu cầu 1:
class Sach{
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private int soLuong;

    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong){
        this.maSach = maSach;
        this.tieuDe = tieuDe;
        this.tacGia = tacGia;
        this.namXuatBan = namXuatBan;
        this.soLuong = soLuong;
   }
//yêu cầu 2:
public void hienthithongtin(){
    System.out.println("Mã Sách  : " + maSach);
    System.out.println("Tiêu đề  : " + tieuDe);
    System.out.println("Tác giả  : " + tacGia);
    System.out.println("Năm xuất bản  : " + namXuatBan);
    System.out.println("Số lượng  : " + soLuong);
}
}


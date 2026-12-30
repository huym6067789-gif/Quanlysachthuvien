public class Main {
    public static void main(String[] args) {
        DSSach dsSach = new DSSach();
        String tenFile = "sach.txt";
        int chon;
        do {
            System.out.println("\nMENU QUAN LY SACH :");
            System.out.println("1. Them sach");
            System.out.println("2. Hien thi danh sach");
            System.out.println("3. Tim kiem sach theo ma");
            System.out.println("4. Xoa sach theo ma");
            System.out.println("5. Cap nhat sach theo ma");
            System.out.println("6. Tinh tong thanh tien");
            System.out.println("7. Thong ke so luong");
            System.out.println("8. Ghi file");
            System.out.println("9. Doc file");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            chon = Integer.parseInt(Sach.sc.nextLine().trim());

            switch (chon) {
                case 1:
                    System.out.println("1. Sach giao khoa");
                    System.out.println("2. Sach tham khao");
                    System.out.print("Chon loai: ");
                    int loai = Integer.parseInt(Sach.sc.nextLine().trim());
                    Sach s;
                    if (loai == 1) {
                        s = new SachGiaoKhoa();
                    } else if (loai == 2) {
                        s = new SachThamKhao();
                    } else {
                        System.out.println("Loai sach khong hop le!");
                        break;
                    }
                    s.nhapThongTin();
                    dsSach.themSach(s);
                    break;

                case 2:
                    dsSach.hienThiDanhSach();
                    break;

                case 3:
                    System.out.print("Nhap ma sach can tim: ");
                    Sach kq = dsSach.timKiemTheoMa(Sach.sc.nextLine());
                    if (kq != null) {
                        kq.hienThiThongTin();
                    } else {
                        System.out.println("Khong tim thay sach!");
                    }
                    break;

                case 4:
                    System.out.print("Nhap ma sach can xoa: ");
                    if (dsSach.xoaTheoMa(Sach.sc.nextLine())) {
                        System.out.println("Xoa thanh cong!");
                    } else {
                        System.out.println("Khong tim thay sach!");
                    }
                    break;

                case 5:
                    System.out.print("Nhap ma sach can cap nhat: ");
                    if (dsSach.capNhatTheoMa(Sach.sc.nextLine())) {
                        System.out.println("Cap nhat thanh cong!");
                    } else {
                        System.out.println("Khong tim thay sach!");
                    }
                    break;

                case 6:
                    System.out.printf("Tong thanh tien: %.2f%n", dsSach.tinhTongThanhTien());
                    break;

                case 7:
                    dsSach.thongKeSoLuong();
                    break;

                case 8:
                    dsSach.ghiFile(tenFile);
                    break;

                case 9:
                    dsSach.docFile(tenFile);
                    break;

                case 0:
                    System.out.println("Thoat chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }
}

public class Main {
    public static void main(String[] args) {
        DSSach dsSach = new DSSach();
        String tenFile = "sach.txt";
        int chon = -1;

        do {
            System.out.println("\n QUAN LY SACH ");
            System.out.println("1. Them sach");
            System.out.println("2. Hien thi danh sach");
            System.out.println("3. Tim kiem sach theo ma");
            System.out.println("4. Xoa sach theo ma");
            System.out.println("5. Cap nhat sach theo ma");
            System.out.println("6. Thong ke tong tien tung loai va tat ca sach");
            System.out.println("7. Thong ke so luong sach");
            System.out.println("8. Tinh trung binh don gia sach tham khao");
            System.out.println("9. Xuat sach giao khoa theo nha xuat ban");
            System.out.println("10. Ghi file");
            System.out.println("11. Doc file");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            try {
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
                            throw new DuLieuKhongHopLeException("Loai sach khong hop le!");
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
                        kq.hienThiThongTin();
                        break;

                    case 4:
                        System.out.print("Nhap ma sach can xoa: ");
                        dsSach.xoaTheoMa(Sach.sc.nextLine());
                        break;

                    case 5:
                        System.out.print("Nhap ma sach can cap nhat: ");
                        dsSach.capNhatTheoMa(Sach.sc.nextLine());
                        break;

                    case 6:
                        dsSach.thongKeTongTien();
                        break;

                    case 7:
                        dsSach.thongKeSoLuong();
                        break;

                    case 8:
                        System.out.printf("Trung binh don gia sach tham khao: %.2f%n",
                                dsSach.tinhTrungBinhDonGiaSachThamKhao());
                        break;

                    case 9:
                        System.out.print("Nhap ten nha xuat ban: ");
                        dsSach.xuatSachGiaoKhoaTheoNXB(Sach.sc.nextLine());
                        break;

                    case 10:
                        dsSach.ghiFile(tenFile);
                        break;

                    case 11:
                        dsSach.docFile(tenFile);
                        break;

                    case 0:
                        System.out.println("Thoat chuong trinh!");
                        break;

                    default:
                        System.out.println("Lua chon khong hop le!");
                }
            } catch (DuLieuKhongHopLeException | KhongTimThaySachException e) {
                System.out.println("Loi: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap dung dinh dang so!");
            }
        } while (chon != 0);
    }
}

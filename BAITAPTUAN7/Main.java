import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Sach> ds = new ArrayList<>();

    public static void main(String[] args) {

        int chon;

        do {
            System.out.println("1. Them sach");
            System.out.println("2. Hien thi sach");
            System.out.println("3. Sua sach");
            System.out.println("4. Xoa sach");
            System.out.println("5. Tinh tong tien");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    themSach();
                    break;

                case 2:
                    hienThi();
                    break;

                case 3:
                    suaSach();
                    break;

                case 4:
                    xoaSach();
                    break;

                case 5:
                    tinhTong();
                    break;

                case 0:
                    System.out.println("Thoat chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (chon != 0);
    }
    static void themSach() {

        System.out.println("1. Sach giao khoa");
        System.out.println("2. Sach tham khao");
        System.out.print("Chon loai sach: ");
        int loai = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap ma sach: ");
        String ma = sc.nextLine();

        System.out.print("Nhap ten sach: ");
        String ten = sc.nextLine();

        System.out.print("Nhap so luong: ");
        int sl = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap don gia: ");
        double dg = Double.parseDouble(sc.nextLine());

        if (loai == 1) {
            ds.add(new SachGiaoKhoa(ma, ten, sl, dongia));
        } else if (loai == 2) {
            ds.add(new SachThamKhao(ma, ten, sl, dongia));
        } else {
            System.out.println("Loai sach khong hop le!");
            return;
        }

        System.out.println("Them sach thanh cong!");
    }
    static void hienThi() {

        if (ds.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }

        for (Sach s : ds) {
            s.xuat();
            System.out.println("Thanh tien: " + s.tinhThanhTien());
        }
    }
    static void suaSach() {

        System.out.print("Nhap ma sach can sua: ");
        String ma = sc.nextLine();

        for (Sach s : ds) {

            if (s.getMa().equalsIgnoreCase(ma)) {

                System.out.print("Nhap ten sach moi: ");
                s.setTen(sc.nextLine());

                System.out.print("Nhap so luong moi: ");
                s.setSl(Integer.parseInt(sc.nextLine()));

                System.out.print("Nhap don gia moi: ");
                s.setDg(Double.parseDouble(sc.nextLine()));

                System.out.println("Sua sach thanh cong!");
                return;
            }
        }

        System.out.println("Khong tim thay sach!");
    }
    static void xoaSach() {

        System.out.print("Nhap ma sach can xoa: ");
        String ma = sc.nextLine();

        for (int i = 0; i < ds.size(); i++) {

            if (ds.get(i).getMa().equalsIgnoreCase(ma)) {

                ds.remove(i);

                System.out.println("Xoa sach thanh cong!");
                return;
            }
        }

        System.out.println("Khong tim thay sach!");
    }
    static void tinhTong() {

        double tong = 0;

        for (Sach s : ds) {
            tong += s.tinhThanhTien();
        }

        System.out.println("Tong tien tat ca sach: " + tong);
    }
}
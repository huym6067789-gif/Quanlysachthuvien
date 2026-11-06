import java.util.ArrayList;
import java.util.Scanner;

class Sach {
    String maSach;
    String tenSach;
    int soLuong;
    double donGia;

    public Sach(String maSach, String tenSach, int soLuong, double donGia) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public void hienThi() {
        System.out.println("Mã: " + maSach + " | Tên: " + tenSach + 
                           " | Số lượng: " + soLuong + " | Đơn giá: " + donGia);
    }
}

public class TGH_BTT5_6 {
    public static int timViTriSach(ArrayList<Sach> list, String ma) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).maSach.equals(ma)) {
                return i;
            }
        }
        return -1;
    }

    // [BÀI 1] Tạo mảng int[] soLuong cho phép nhập số lượng 5 cuốn sách. 
    // Hiển thị số lượng, tính tổng, tìm số lượng LỚN NHẤT.
    public static void bai1_MangInt(Scanner scanner) {
        int[] soLuongMang = new int[5];
        System.out.println("Vui lòng nhập số lượng của 5 cuốn sách đầu tiên:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Sách " + (i + 1) + ": ");
            soLuongMang[i] = Integer.parseInt(scanner.nextLine());
        }
        
        int tongSL = 0;
        int maxSL = soLuongMang[0]; 
        
        for (int sl : soLuongMang) {
            tongSL += sl;
            if (sl > maxSL) {
                maxSL = sl;
            }
        }
        System.out.println("=> Tổng số lượng: " + tongSL + " | Số lượng LỚN NHẤT: " + maxSL);
    }

    // [BÀI 2] Sử dụng ArrayList<String> để lưu mã sách. 
    // Thực hiện: thêm, hiển thị, tìm, xóa mã sách.
    public static void bai2_ArrayListString(Scanner scanner) {
        System.out.println("\n--- [BÀI 2] ARRAYLIST STRING (MÃ SÁCH) ---");
        ArrayList<String> listMaSach = new ArrayList<>();
        
        System.out.print("Nhập số lượng mã sách muốn thêm: ");
        int n = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.print("Nhập mã sách thứ " + (i + 1) + ": ");
            listMaSach.add(scanner.nextLine());
        }
        System.out.println("Danh sách mã sách: " + listMaSach);
        System.out.print("Nhập mã sách cần tìm: ");
        String maTim = scanner.nextLine();
        if (listMaSach.contains(maTim)) {
            System.out.println("=> Có tồn tại mã sách: " + maTim);
        } else {
            System.out.println("=> Không tìm thấy mã sách: " + maTim);
        }
        
        System.out.print("Nhập mã sách cần xóa: ");
        String maXoa = scanner.nextLine();
        if (listMaSach.remove(maXoa)) {
            System.out.println("=> Đã xóa mã sách: " + maXoa);
        } else {
            System.out.println("=> Không tìm thấy mã sách để xóa!");
        }
        System.out.println("Danh sách mã sách sau khi xóa: " + listMaSach);
        System.out.println("------------------------------------------");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // [BÀI 3 & 4] Sử dụng ArrayList để quản lý danh sách sách (Menu hoàn chỉnh)
        ArrayList<Sach> danhSachSach = new ArrayList<>();
        int luaChon = -1;

        do {
            System.out.println("\n========== MENU QUẢN LÝ SÁCH ==========");
            System.out.println("1. Thêm sách");
            System.out.println("2. Hiển thị sách");
            System.out.println("3. Tìm sách theo mã");
            System.out.println("4. Xóa sách theo mã");
            System.out.println("5. Sửa sách theo mã");
            System.out.println("6. Tính tổng số lượng sách");
            System.out.println("7. Tính tổng giá trị sách");
            System.out.println("0. Thoát");
            System.out.print("Vui lòng chọn chức năng (0-7): ");
            
            luaChon = Integer.parseInt(scanner.nextLine());

            switch (luaChon) {
                case 1:
                    System.out.print("Nhập mã sách: ");
                    String ma = scanner.nextLine();
                    
                    if (timViTriSach(danhSachSach, ma) != -1) {
                        System.out.println("=> Lỗi: Mã sách này đã tồn tại!");
                        break;
                    }
                    
                    System.out.print("Nhập tên sách: ");
                    String ten = scanner.nextLine();
                    System.out.print("Nhập số lượng: ");
                    int sl = Integer.parseInt(scanner.nextLine());
                    System.out.print("Nhập đơn giá: ");
                    double gia = Double.parseDouble(scanner.nextLine());

                    danhSachSach.add(new Sach(ma, ten, sl, gia)); 
                    System.out.println("=> Đã thêm sách thành công!");
                    break;

                case 2:
                    if (danhSachSach.isEmpty()) { 
                        System.out.println("=> Danh sách trống!");
                    } else {
                        System.out.println("--- DANH SÁCH SÁCH ---");
                        for (int i = 0; i < danhSachSach.size(); i++) {
                            danhSachSach.get(i).hienThi();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Nhập mã sách cần tìm: ");
                    String maTim = scanner.nextLine();
                    int viTriTim = timViTriSach(danhSachSach, maTim); 
                    
                    if (viTriTim != -1) {
                        System.out.println("=> Tìm thấy sách:");
                        danhSachSach.get(viTriTim).hienThi();
                    } else {
                        System.out.println("=> Không tìm thấy sách có mã: " + maTim);
                    }
                    break;

                case 4:
                    System.out.print("Nhập mã sách cần xóa: ");
                    String maXoa = scanner.nextLine();
                    int viTriXoa = timViTriSach(danhSachSach, maXoa);
                    
                    if (viTriXoa != -1) {
                        danhSachSach.remove(viTriXoa); 
                        System.out.println("=> Đã xóa sách có mã: " + maXoa);
                    } else {
                        System.out.println("=> Không tìm thấy sách để xóa!");
                    }
                    break;

                case 5:
                    System.out.print("Nhập mã sách cần sửa: ");
                    String maSua = scanner.nextLine();
                    int viTriSua = timViTriSach(danhSachSach, maSua);
                    
                    if (viTriSua != -1) {
                        Sach sachCanSua = danhSachSach.get(viTriSua); 
                        
                        System.out.print("Nhập tên sách mới: ");
                        sachCanSua.tenSach = scanner.nextLine();
                        System.out.print("Nhập số lượng mới: ");
                        sachCanSua.soLuong = Integer.parseInt(scanner.nextLine());
                        System.out.print("Nhập đơn giá mới: ");
                        sachCanSua.donGia = Double.parseDouble(scanner.nextLine());
                        
                        danhSachSach.set(viTriSua, sachCanSua); 
                        System.out.println("=> Đã cập nhật thông tin sách!");
                    } else {
                        System.out.println("=> Không tìm thấy sách để sửa!");
                    }
                    break;

                case 6:
                    if (danhSachSach.isEmpty()) {
                        System.out.println("=> Danh sách trống!");
                    } else {
                        int tongSoLuong = 0;
                        for (Sach s : danhSachSach) { 
                            tongSoLuong += s.soLuong;
                        }
                        System.out.println("=> Tổng số lượng sách: " + tongSoLuong);
                    }
                    break;

                case 7:
                    if (danhSachSach.isEmpty()) {
                        System.out.println("=> Danh sách trống!");
                    } else {
                        double tongGiaTri = 0;
                        for (Sach s : danhSachSach) {
                            tongGiaTri += (s.soLuong * s.donGia);
                        }
                        System.out.println("=> Tổng giá trị sách: " + tongGiaTri);
                    }
                    break;

                case 0:
                    System.out.println("=> Đã thoát chương trình. Tạm biệt!");
                    break;

                default:
                    System.out.println("=> Lựa chọn không hợp lệ!");
                    break;
            }

        } while (luaChon != 0);

        scanner.close();
    }
}
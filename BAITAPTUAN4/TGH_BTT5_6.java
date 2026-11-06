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
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        Sach[] danhSachSach = null;
        int soLuongHienTai = 0;
        int luaChon = -1;

        // Bài 3: Menu 
        do {
            System.out.println("\n========== MENU QUẢN LÝ SÁCH ==========");
            System.out.println("1. Nhập n sách");
            System.out.println("2. Tính tổng số lượng và tổng giá trị sách");
            System.out.println("3. Tìm sách theo mã");
            System.out.println("0. Thoát");
            System.out.print("Vui lòng chọn chức năng (0-3): ");
            
            luaChon = Integer.parseInt(scanner.nextLine());

            switch (luaChon) {
                case 1:
                    // Bài 1: Nhập n sách bằng vòng lặp
                    System.out.print("Nhập số lượng sách muốn thêm (n): ");
                    int n = Integer.parseInt(scanner.nextLine());
                    danhSachSach = new Sach[n]; 
                    
                    for (int i = 0; i < n; i++) {
                        System.out.println("\n--- Nhập thông tin sách thứ " + (i + 1) + " ---");
                        System.out.print("Nhập mã sách: ");
                        String ma = scanner.nextLine();
                        System.out.print("Nhập tên sách: ");
                        String ten = scanner.nextLine();
                        System.out.print("Nhập số lượng: ");
                        int sl = Integer.parseInt(scanner.nextLine());
                        System.out.print("Nhập đơn giá: ");
                        double gia = Double.parseDouble(scanner.nextLine());
                        danhSachSach[i] = new Sach(ma, ten, sl, gia);
                    }
                    soLuongHienTai = n; 
                    System.out.println("=> Đã nhập xong " + n + " cuốn sách!");
                    break;

                case 2:
                    // Bài 2: Tính tổng số lượng và tổng giá trị sách
                    if (soLuongHienTai == 0) {
                        System.out.println("=> Thư viện chưa có sách, vui lòng nhập sách trước (Chức năng 1)!");
                    } else {
                        int tongSoLuong = 0;
                        double tongGiaTri = 0;
                        
                        for (int i = 0; i < soLuongHienTai; i++) {
                            tongSoLuong = tongSoLuong + danhSachSach[i].soLuong;
                            tongGiaTri = tongGiaTri + (danhSachSach[i].soLuong * danhSachSach[i].donGia);
                        }
                        
                        System.out.println("=> Tổng số lượng sách: " + tongSoLuong);
                        System.out.println("=> Tổng giá trị sách: " + tongGiaTri);
                    }
                    break;

                case 3:
                    // Bài 4: Tìm sách theo mã
                    if (soLuongHienTai == 0) {
                        System.out.println("=> Thư viện chưa có sách, vui lòng nhập sách trước (Chức năng 1)!");
                    } else {
                        System.out.print("Nhập mã sách cần tìm: ");
                        String maTimKiem = scanner.nextLine();
                        boolean timThay = false; 
                        
                        for (int i = 0; i < soLuongHienTai; i++) {
                            if (danhSachSach[i].maSach.equals(maTimKiem)) {
                                System.out.println("=> Đã tìm thấy sách:");
                                danhSachSach[i].hienThi();
                                timThay = true;
                                break; 
                            }
                        }
                        
                        if (timThay == false) {
                            System.out.println("=> Không tìm thấy sách có mã: " + maTimKiem);
                        }
                    }
                    break;

                case 0:
                    System.out.println("=> Đã thoát chương trình. Tạm biệt!");
                    break;

                default:
                    System.out.println("=> Lựa chọn không hợp lệ, vui lòng chọn lại!");
                    break;
            }
        } while (luaChon != 0); 
        scanner.close();
    }
}
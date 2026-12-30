import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    public void themSach(Sach s) {
        if (timKiemTheoMa(s.getMaSach()) != null) {
            System.out.println("Ma sach da ton tai!");
            return;
        }
        ds.add(s);
        System.out.println("Them sach thanh cong!");
    }

    public void hienThiDanhSach() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        for (Sach s : ds) {
            s.hienThiThongTin();
            System.out.println("----------------------");
        }
    }

    public Sach timKiemTheoMa(String maSach) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(maSach.trim())) {
                return s;
            }
        }
        return null;
    }

    public boolean xoaTheoMa(String maSach) {
        return ds.removeIf(s -> s.getMaSach().equalsIgnoreCase(maSach.trim()));
    }

    public boolean capNhatTheoMa(String maSach) {
        Sach s = timKiemTheoMa(maSach);
        if (s == null) {
            return false;
        }

        System.out.print("Nhap ten sach moi: ");
        s.setTenSach(Sach.sc.nextLine().trim());
        System.out.print("Nhap nha xuat ban moi: ");
        s.setNhaXuatBan(Sach.sc.nextLine().trim());
        System.out.print("Nhap ngay nhap moi: ");
        s.setNgayNhap(Sach.sc.nextLine().trim());
        System.out.print("Nhap don gia moi: ");
        s.setDonGia(Double.parseDouble(Sach.sc.nextLine().trim().replace(",", ".")));
        System.out.print("Nhap so luong moi: ");
        s.setSoLuong(Integer.parseInt(Sach.sc.nextLine().trim()));

        if (s instanceof SachGiaoKhoa) {
            System.out.print("Nhap tinh trang moi (Moi/Cu): ");
            ((SachGiaoKhoa) s).setTinhTrang(Sach.sc.nextLine().trim());
        } else if (s instanceof SachThamKhao) {
            System.out.print("Nhap thue moi: ");
            ((SachThamKhao) s).setThue(Double.parseDouble(Sach.sc.nextLine().trim().replace(",", ".")));
        }
        return true;
    }

    public double tinhTongThanhTien() {
        double tong = 0;
        for (Sach s : ds) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public void thongKeSoLuong() {
        int sgk = 0, stk = 0;
        int tongSLSGK = 0, tongSLSTK = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                sgk++;
                tongSLSGK += s.getSoLuong();
            } else if (s instanceof SachThamKhao) {
                stk++;
                tongSLSTK += s.getSoLuong();
            }
        }
        System.out.println("Sach giao khoa: " + sgk + " dau sach (" + tongSLSGK + " cuon)");
        System.out.println("Sach tham khao: " + stk + " dau sach (" + tongSLSTK + " cuon)");
    }

    public void ghiFile(String tenFile) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach s : ds) {
                if (s instanceof SachGiaoKhoa) {
                    bw.write("SGK|" + s.getMaSach() + "|" + s.getTenSach() + "|" + s.getNhaXuatBan()
                            + "|" + s.getNgayNhap() + "|" + s.getDonGia() + "|" + s.getSoLuong()
                            + "|" + ((SachGiaoKhoa) s).getTinhTrang());
                } else if (s instanceof SachThamKhao) {
                    bw.write("STK|" + s.getMaSach() + "|" + s.getTenSach() + "|" + s.getNhaXuatBan()
                            + "|" + s.getNgayNhap() + "|" + s.getDonGia() + "|" + s.getSoLuong()
                            + "|" + ((SachThamKhao) s).getThue());
                }
                bw.newLine();
            }
            System.out.println("Ghi file thanh cong: " + tenFile);
        } catch (IOException e) {
            System.out.println("Loi ghi file: " + e.getMessage());
        }
    }

    public void docFile(String tenFile) {
        ds.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] p = line.split("\\|");
                String ma = p[1], ten = p[2], nxb = p[3], ngay = p[4];
                double donGia = Double.parseDouble(p[5]);
                int soLuong = Integer.parseInt(p[6]);
                if (p[0].equals("SGK")) {
                    ds.add(new SachGiaoKhoa(ma, ten, nxb, ngay, donGia, soLuong, p[7]));
                } else if (p[0].equals("STK")) {
                    ds.add(new SachThamKhao(ma, ten, nxb, ngay, donGia, soLuong, Double.parseDouble(p[7])));
                }
            }
            System.out.println("Doc file thanh cong! Tong so sach: " + ds.size());
        } catch (IOException e) {
            System.out.println("Loi doc file: " + e.getMessage());
        }
    }
}

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    public void themSach(Sach s) throws DuLieuKhongHopLeException {
        if (s == null) {
            throw new DuLieuKhongHopLeException("Sach khong hop le!");
        }
        for (Sach item : ds) {
            if (item.getMaSach().equalsIgnoreCase(s.getMaSach())) {
                throw new DuLieuKhongHopLeException("Ma sach '" + s.getMaSach() + "' da ton tai!");
            }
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

    public Sach timKiemTheoMa(String maSach) throws KhongTimThaySachException {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new KhongTimThaySachException("Ma sach can tim khong duoc de trong!");
        }
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(maSach.trim())) {
                return s;
            }
        }
        throw new KhongTimThaySachException("Khong tim thay sach co ma: " + maSach);
    }

    public void xoaTheoMa(String maSach) throws KhongTimThaySachException {
        Sach s = timKiemTheoMa(maSach);
        ds.remove(s);
        System.out.println("Xoa thanh cong!");
    }

    public void capNhatTheoMa(String maSach)
            throws KhongTimThaySachException, DuLieuKhongHopLeException {
        Sach s = timKiemTheoMa(maSach);
        System.out.println("Nhap thong tin moi cho sach co ma " + s.getMaSach() + ":");
        s.nhapThongTinChung(false);
        if (s instanceof SachGiaoKhoa) {
            System.out.print("Nhap tinh trang moi (Moi/Cu): ");
            ((SachGiaoKhoa) s).setTinhTrang(Sach.sc.nextLine());
        } else if (s instanceof SachThamKhao) {
            try {
                System.out.print("Nhap thue moi: ");
                ((SachThamKhao) s).setThue(
                        Double.parseDouble(Sach.sc.nextLine().trim().replace(",", ".")));
            } catch (NumberFormatException e) {
                throw new DuLieuKhongHopLeException("Thue nhap vao khong hop le!");
            }
        }
        System.out.println("Cap nhat thanh cong!");
    }

    public void thongKeTongTien() {
        double tongSGK = 0;
        double tongSTK = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                tongSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongSTK += s.tinhThanhTien();
            }
        }
        System.out.printf("Tong tien sach giao khoa: %.2f%n", tongSGK);
        System.out.printf("Tong tien sach tham khao: %.2f%n", tongSTK);
        System.out.printf("Tong tien tat ca sach: %.2f%n", tongSGK + tongSTK);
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

    public double tinhTrungBinhDonGiaSachThamKhao() throws KhongTimThaySachException {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            throw new KhongTimThaySachException("Khong co sach tham khao nao trong danh sach!");
        }
        return tongDonGia / dem;
    }

    public void xuatSachGiaoKhoaTheoNXB(String nhaXuatBan) throws KhongTimThaySachException {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new KhongTimThaySachException("Ten nha xuat ban khong duoc de trong!");
        }
        boolean timThay = false;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa
                    && s.getNhaXuatBan().equalsIgnoreCase(nhaXuatBan.trim())) {
                s.hienThiThongTin();
                System.out.println("----------------------");
                timThay = true;
            }
        }
        if (!timThay) {
            throw new KhongTimThaySachException(
                    "Khong tim thay sach giao khoa cua NXB: " + nhaXuatBan);
        }
    }

    public void ghiFile(String tenFile) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach s : ds) {
                if (s instanceof SachGiaoKhoa) {
                    bw.write("SGK|" + s.getMaSach() + "|" + s.getTenSach() + "|" + s.getNhaXuatBan()
                            + "|" + s.getNamXuatBan() + "|" + s.getNgayNhap() + "|" + s.getDonGia()
                            + "|" + s.getSoLuong() + "|" + ((SachGiaoKhoa) s).getTinhTrang());
                } else if (s instanceof SachThamKhao) {
                    bw.write("STK|" + s.getMaSach() + "|" + s.getTenSach() + "|" + s.getNhaXuatBan()
                            + "|" + s.getNamXuatBan() + "|" + s.getNgayNhap() + "|" + s.getDonGia()
                            + "|" + s.getSoLuong() + "|" + ((SachThamKhao) s).getThue());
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
                String ma = p[1], ten = p[2], nxb = p[3];
                int namXB = Integer.parseInt(p[4]);
                String ngay = p[5];
                double donGia = Double.parseDouble(p[6]);
                int soLuong = Integer.parseInt(p[7]);
                if (p[0].equals("SGK")) {
                    ds.add(new SachGiaoKhoa(ma, ten, nxb, namXB, ngay, donGia, soLuong, p[8]));
                } else if (p[0].equals("STK")) {
                    ds.add(new SachThamKhao(ma, ten, nxb, namXB, ngay, donGia, soLuong,
                            Double.parseDouble(p[8])));
                }
            }
            System.out.println("Doc file thanh cong! Tong so sach: " + ds.size());
        } catch (IOException | NumberFormatException | DuLieuKhongHopLeException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Loi doc file: " + e.getMessage());
        }
    }
}

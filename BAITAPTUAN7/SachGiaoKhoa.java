public class SachGiaoKhoa extends Sach{
    public SachGiaoKhoa(String ma,String ten,int sl ,double dongia){
        super(ma,ten,sl,dongia);
    }
    @Override
    public double tinhThanhTien() {
        return sl * dongia;
    }
}

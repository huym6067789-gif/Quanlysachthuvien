public class SachThamKhao extends Sach{
    public SachThamKhao(String ma,String ten,int sl, double dongia){
        super(ma,ten,sl,dongia);
    }
    @Override
    public double tinhThanhTien(){
        return sl*dongia;
    }

}
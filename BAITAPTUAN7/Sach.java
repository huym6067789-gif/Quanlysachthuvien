public abstract class Sach implements IThanhTien{
    protected String ma, ten;
    protected int sl;
    protected double dongia;

public Sach(String ma,String ten,int sl,double dongia){
    this.ma = ma;
    this.ten = ten;
    this.sl = sl;
    this.dongia =dongia;
}
public abstract double tinhThanhTien();

public String getMa(){
    return ma;
}
public void setTen(String ten) {
        this.ten = ten;
    }

    public void setSl(int sl) {
        this.sl = sl;
    }

    public void setDg(double dg) {
        this.dongia = dongia;
    }
    public void xuat() {
        System.out.println("Ma sach: " + ma);
        System.out.println("Ten sach: " + ten);
        System.out.println("So luong: " + sl);
        System.out.println("Don gia: " + dongia);
    }
}
 public class Hinhchunhat extends Hinh 
{
    private int chieudai;
    private int chieurong;

    public Hinhchunhat(String color,int chieudai,int chieurong){
        super(color);
        this.chieudai=chieudai;
        this.chieurong=chieurong;
    }

    @Override
    public double tinhDientich(){
        return chieudai * chieurong;
    }
   @Override
    public String toString() {
        return "Hình chữ nhật [" + super.toString() + ", Dài: " + chieudai + ", Rộng: " + chieurong + ", Diện tích: " + tinhDientich() + "]";
    }
}
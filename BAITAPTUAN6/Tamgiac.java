
public class Tamgiac extends Hinh{
    private int day;
    private int chieucao;

    public Tamgiac(String color, int day,int chieucao){
        super(color);
        this.day = day;
        this.chieucao =chieucao;
    }
    @Override
    public double tinhDientich(){
        return 0.5 * day * chieucao;
    }
    @Override
    public String toString(){
        return "Hình tam giác [" + super.toString() + ", Đáy: " + day + ", Chiều cao: " + chieucao + ", Diện tích: " + tinhDientich() + "]";
    }
    }
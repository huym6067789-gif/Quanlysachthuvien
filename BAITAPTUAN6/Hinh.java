abstract class Hinh
{
    private String color;

    public Hinh(String color){
        this.color = color;
    }

    public String getColor(){
        return color;
    }
    public void setColor(String color){
        this.color = color;
    }

    public abstract double tinhDientich();

    @Override
    public String toString(){
        return "Màu sắc:" + color;
    }
}


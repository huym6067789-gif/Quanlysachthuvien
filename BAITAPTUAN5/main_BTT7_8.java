import java.util.ArrayList;

//yêu cầu 3:
public class main_BTT7_8 {
    public static void main(String[] args){
        Sach sach1 = new Sach("S01","Lạp trình JAVA cơ bản","Nguyễn Văn A", 2022,10);
        Sach sach2 = new Sach("S02","Cấu trúc dữ liệu và giải thuật","Trần Văn B", 2020,5);

        System.out.println("THONG TIN TUNG CUON SACH");

        sach1.hienthithongtin();
        System.out.println();
        sach2.hienthithongtin();


        // yêu cầu 4:

        ArrayList<Sach> danhsachSach = new ArrayList<>();
        danhsachSach.add(sach1);
        danhsachSach.add(sach2);
        danhsachSach.add(new Sach("S03","Cơ sở dữ liệu","lê thị D",2021,8));

        System.out.println("Tổng số sách trong thư viện:" + danhsachSach.size() +"cuốn) ");
            for(Sach s : danhsachSach){
                s.hienthithongtin();
                System.out.println();
            }
    }
}
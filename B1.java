import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class B1 {
    public static int[] Iinput(int n){
        Scanner sc = new Scanner(System.in);
        int[] ar = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap diem sinh vien");
            while (true){
                try {
                    ar[i] = Integer.parseInt(sc.nextLine());
                    break;
                }catch (Exception e){
                    System.out.println("diem chi co the la so nguyen");continue;
                }
            }
        }
        return ar;
    }

    public static double DiemTrungBinh(int[] ar, int n){
        int min = 10; int max = 0;
        int dau = 0; int xs = 0;
        double diemtrungbinh = 0;
        for (int i = 0; i < n; i++) {
            diemtrungbinh += ar[i];
            if(ar[i]>=8){
                xs+=1;
            }
            if(ar[i] > 5){
                dau+=1;
            }

            if(ar[i] < min){
                min = ar[i];
            }
            if(ar[i]> max){
                max = ar[i];
            }
        }
        diemtrungbinh/=n;
        return diemtrungbinh;
    }
    public static int[] MinMax(int[] ar, int n){
        int min = 10; int max = 0;
        int dau = 0; int xs = 0;
        double diemtrungbinh = 0;
        for (int i = 0; i < n; i++) {
            diemtrungbinh += ar[i];
            if(ar[i]>=8){
                xs+=1;
            }
            if(ar[i] > 5){
                dau+=1;
            }

            if(ar[i] < min){
                min = ar[i];
            }
            if(ar[i]> max){
                max = ar[i];
            }
        }
        diemtrungbinh/=n;
        int[] arr = {min, max};
        return arr;
    }
    public static int Dau(int[] ar, int n){
        int min = 10; int max = 0;
        int dau = 0; int xs = 0;
        double diemtrungbinh = 0;
        for (int i = 0; i < n; i++) {
            diemtrungbinh += ar[i];
            if(ar[i]>=8){
                xs+=1;
            }
            if(ar[i] >= 5){
                dau+=1;
            }

            if(ar[i] < min){
                min = ar[i];
            }
            if(ar[i]> max){
                max = ar[i];
            }
        }
        diemtrungbinh/=n;
        return dau;
    }
    public static int Xuatsac(int[] ar, int n){
        int min = 10; int max = 0;
        int dau = 0; int xs = 0;
        double diemtrungbinh = 0;
        for (int i = 0; i < n; i++) {
            diemtrungbinh += ar[i];
            if(ar[i]>=8){
                xs+=1;
            }
            if(ar[i] > 5){
                dau+=1;
            }

            if(ar[i] < min){
                min = ar[i];
            }
            if(ar[i]> max){
                max = ar[i];
            }
        }
        diemtrungbinh/=n;
        return xs;
    }
    public static ArrayList<Integer> sapxep(int[] ar){
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < ar.length; i++) {
            list.add(ar[i]);
        }
        list.sort((o1, o2) -> o1.compareTo(o2));
        return list;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int n;
        while (true){
            try {
                System.out.println("Nhap so luong sinh vien");
                n = Integer.parseInt(sc.nextLine());
                break;
            }catch (Exception e){
                System.out.println("n khong hop le");continue;
            }
        }
        int[] ar = new int[n];
        System.out.println("_______________Menu________________");
        System.out.println("1. Nhập danh sách điểm sinh viên\n" +
                "\n" +
                "2. In danh sách điểm\n" +
                "\n" +
                "3. Tính điểm trung bình của các sinh viên\n" +
                "\n" +
                "4. Tìm điểm cao nhất và thấp nhất\n" +
                "\n" +
                "5. Đếm số lượng sinh viên đạt và trượt\n" +
                "\n" +
                "6. Sắp xếp điểm tăng dần\n" +
                "\n" +
                "7. Thống kê số lượng sinh viên giỏi và xuất sắc\n" +
                "\n" +
                "8. Thoát\n" +
                "\n" +
                "Lựa chọn của bạn:");

        while (true){

            int choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1: ar = Iinput(n);break;
                case 3:
                    System.out.println(DiemTrungBinh(ar,ar.length));break;
                case 4:
                    System.out.println(MinMax(ar, ar.length)[0]);
                    System.out.println(MinMax(ar, ar.length)[1]);break;
                case 5:
                    System.out.println(Dau(ar, ar.length));
                    System.out.println(ar.length - Dau(ar, ar.length));break;
                case 2:
                    System.out.println(Arrays.toString(ar));break;
                case 6:
                    System.out.println(sapxep(ar).toString());break;
                case 7:
                    System.out.println(Xuatsac(ar, ar.length));
                    System.out.println(ar.length - Xuatsac(ar, ar.length));break;
                case 8: return;
                default :
                    System.out.println("Vui long nhap dung lua chon");
            }
        }

    }
}
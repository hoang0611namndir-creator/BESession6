import java.util.Scanner;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class B2 {

    public static String[] Input(){
        Scanner sc = new Scanner(System.in);
        String[] str = new String[4];
        System.out.println("Nhap ho ten");
        str[0] = sc.nextLine();
        System.out.println("Nhap mail");
        str[1] = sc.nextLine();
        System.out.println("Nhap sdt");
        str[2] = sc.nextLine();
        System.out.println("tao mat khau");
        str[3] = sc.nextLine();
        return str;
    }
    public static void chuanhoa(String str){
        if(str == null){
            System.out.println("Vui long nhap ho ten truoc");return;

        }

        str = str.trim().replaceAll("[^\\p{L}\\s]", " ");
        String[] stri = str.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String w : stri) {
            if (w != null) {
                sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1).toLowerCase()).append(" ");
            }
        }
        System.out.println(sb.toString());
    }

    public static void mail(String mail){
        String regex = "^[A-Za-z0-9._]+@[A-Za-z_.]+\\.[A-Za-z]{2,6}$";

            if (!mail.matches(regex)) {
                System.out.println("email khong hop le");

            } else {
                System.out.println("thanh cong");

            }

    }
        public static void sdt(String sdt){
            String phoneRegex = "^0[35789]\\d{8}$";
            if (Pattern.matches(phoneRegex, sdt)) {
                System.out.println("=> Số điện thoại HỢP LỆ!");
            } else {
                System.out.println("=> Số điện thoại KHÔNG hợp lệ!");
                System.out.println("(Gợi ý: Phải có 10 chữ số và bắt đầu bằng các đầu số: 03, 05, 07, 08, 09)");
            }
        }

        public static void matkhau(String password){
            String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^!&*]).{8,}$";

                if (password.matches(regex)) {
                    System.out.println("Mat khau hop le");
                } else {
                    System.out.println("Mat khau khong hop le");
                }
        }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] str = new String[4];

        while (true){
            System.out.println("*\n" +
                    "\n" +
                    "**** QUẢN LÝ NGƯỜI DÙNG\n" +
                    "\n" +
                    "**********\n" +
                    "\n" +
                    "**\n" +
                    "\n" +
                    "1. Nhập thông tin người dùng\n" +
                    "\n" +
                    "2. Chuẩn hóa họ tên\n" +
                    "\n" +
                    "3. Kiểm tra email hợp lệ\n" +
                    "\n" +
                    "4. Kiểm tra số điện thoại hợp lệ\n" +
                    "\n" +
                    "5. Kiểm tra mật khẩu hợp lệ\n" +
                    "\n" +
                    "6. Thoát\n" +
                    "\n" +
                    "Lựa chọn của bạn:");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1: str = Input();break;
                case 2: chuanhoa(str[0]);break;
                case 3: mail(str[1]);break;
                case 4: sdt(str[2]); break;
                case 5: matkhau(str[3]);break;
                case 6: return;
                default:
                    System.out.println("Vui long nhap lua chon hop le");
            }
        }

    }
}
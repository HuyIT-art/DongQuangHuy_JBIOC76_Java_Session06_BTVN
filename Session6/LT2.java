package Session6;

import java.util.Scanner;

public class LT2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String hoTen = "";
        String email = "";
        String sdt = "";
        String matKhau = "";

        int choice;

        do {
            System.out.println("*************** QUẢN LÝ NGƯỜI DÙNG ***************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Nhập họ tên: ");
                    hoTen = sc.nextLine();

                    System.out.print("Nhập email: ");
                    email = sc.nextLine();

                    System.out.print("Nhập số điện thoại: ");
                    sdt = sc.nextLine();

                    System.out.print("Nhập mật khẩu: ");
                    matKhau = sc.nextLine();
                    break;

                case 2:
                    // chuẩn hóa họ tên
                    hoTen = hoTen.trim().toLowerCase();
                    String[] words = hoTen.split("\\s+");

                    StringBuilder sb = new StringBuilder();

                    for (String w : words) {
                        sb.append(Character.toUpperCase(w.charAt(0)))
                                .append(w.substring(1))
                                .append(" ");
                    }

                    hoTen = sb.toString().trim();
                    System.out.println("Họ tên sau chuẩn hóa: " + hoTen);
                    break;

                case 3:
                    // regex email
                    if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))
                        System.out.println("Email hợp lệ");
                    else
                        System.out.println("Email không hợp lệ");
                    break;

                case 4:
                    // regex số điện thoại VN
                    if (sdt.matches("^(03|05|07|08|09)\\d{8}$"))
                        System.out.println("Số điện thoại hợp lệ");
                    else
                        System.out.println("Số điện thoại không hợp lệ");
                    break;

                case 5:
                    // regex mật khẩu
                    if (matKhau.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$"))
                        System.out.println("Mật khẩu hợp lệ");
                    else
                        System.out.println("Mật khẩu không hợp lệ");
                    break;

                case 6:
                    System.out.println("Thoát chương trình");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 6);
    }
}

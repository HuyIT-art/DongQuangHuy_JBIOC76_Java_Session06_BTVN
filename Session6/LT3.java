package Session6;

import java.util.*;

public class LT3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        int choice;

        do {
            System.out.println("*************** QUẢN LÝ BIỂN SỐ XE ***************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Nhập số lượng biển số: ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhập biển số: ");
                        String plate = sc.nextLine();

                        if (plate.matches("\\d{2}[A-Z]-\\d{3}\\.\\d{2}")) {
                            list.add(plate);
                        } else {
                            System.out.println("Biển số không đúng định dạng!");
                            i--;
                        }
                    }
                    break;

                case 2:
                    System.out.println("Danh sách biển số xe:");
                    for (String p : list) {
                        System.out.println(p);
                    }
                    break;

                case 3:
                    System.out.print("Nhập biển số cần tìm: ");
                    String search = sc.nextLine();

                    if (list.contains(search))
                        System.out.println("Tìm thấy biển số xe");
                    else
                        System.out.println("Không tìm thấy");
                    break;

                case 4:
                    System.out.print("Nhập mã tỉnh: ");
                    String code = sc.nextLine();

                    System.out.println("Các biển số thuộc tỉnh:");
                    for (String p : list) {
                        if (p.startsWith(code)) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 5:
                    Collections.sort(list);
                    System.out.println("Danh sách sau khi sắp xếp:");
                    for (String p : list) {
                        System.out.println(p);
                    }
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

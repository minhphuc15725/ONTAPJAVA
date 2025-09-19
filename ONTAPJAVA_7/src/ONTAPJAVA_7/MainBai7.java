package ONTAPJAVA_7;

import java.util.ArrayList;
import java.util.Scanner;

public class MainBai7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<HSHocSinh> dsHS = new ArrayList<>();

        System.out.print("Nhập số học sinh: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("==> Nhập thông tin học sinh thứ " + (i + 1));
            HSHocSinh hs = new HSHocSinh();
            hs.nhap(sc);
            dsHS.add(hs);
        }

        System.out.println("\n--- Danh sách học sinh sinh năm 1985 và quê ở Thái Nguyên ---");
        for (HSHocSinh hs : dsHS) {
            if (hs.laHocSinh1985ThaiNguyen()) {
                hs.hienThi();
            }
        }

        System.out.println("\n--- Danh sách học sinh lớp 10A1 ---");
        for (HSHocSinh hs : dsHS) {
            if (hs.laHocSinhLop10A1()) {
                hs.hienThi();
            }
        }

        sc.close();
    }
}

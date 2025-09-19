package ONTAPJAVA_8;

import java.util.ArrayList;
import java.util.Scanner;

public class MainBai8 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<CBGV> dsCB = new ArrayList<>();

		System.out.print("Nhập số cán bộ giáo viên: ");
		int n = sc.nextInt();

		for (int i = 0; i < n; i++) {
			System.out.println("==> Nhập thông tin cán bộ giáo viên thứ " + (i + 1));
			CBGV cb = new CBGV();
			cb.nhap(sc);
			dsCB.add(cb);
		}

		System.out.println("\n--- Danh sách cán bộ giáo viên ---");
		for (CBGV cb : dsCB) {
			cb.hienThi();
		}

		System.out.println("\n--- Danh sách cán bộ có lương >= 8 triệu ---");
		for (CBGV cb : dsCB) {
			if (cb.getLuongThucLinh() >= 8000000) {
				cb.hienThi();
			}
		}

		sc.close();
	}
}

package ONTAPJAVA_5;

import java.util.ArrayList;
import java.util.Scanner;

public class KhuPho {
	private ArrayList<HoDan> dsHoDan231;

	public KhuPho() {
		dsHoDan231 = new ArrayList<>();
	}

	public void nhap(Scanner sc) {
		System.out.print("Nhập số hộ dân: ");
		int n = sc.nextInt();
		for (int i = 0; i < n; i++) {
			System.out.println("==> Nhập thông tin hộ dân thứ " + (i + 1));
			HoDan hd = new HoDan();
			hd.nhap(sc);
			dsHoDan231.add(hd);
		}
	}

	public void hienThiThongTin() {
		for (HoDan hd : dsHoDan231) {
			hd.hienThi();
		}
	}

	public void hienThiNguoi80Tuoi(int namHienTai) {
		System.out.println("\nCác hộ có người 80 tuổi:");
		for (HoDan hd : dsHoDan231) {
			if (hd.coNguoi80Tuoi(namHienTai)) {
				hd.hienThi();
			}
		}
	}
}

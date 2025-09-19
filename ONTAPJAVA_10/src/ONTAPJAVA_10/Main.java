package ONTAPJAVA_10;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Nhập số lượng hộ sử dụng điện: ");
		int n = sc.nextInt();

		BienLai[] ds = new BienLai[n];

		for (int i = 0; i < n; i++) {
			System.out.println("\nNhập thông tin hộ thứ " + (i + 1) + ": ");
			ds[i] = new BienLai();
			ds[i].nhap();
		}

		System.out.println("\n=== DANH SÁCH BIÊN LAI ===");
		for (BienLai bl : ds) {
			bl.hienThi();
			System.out.println("---------------------------");
		}
	}
}

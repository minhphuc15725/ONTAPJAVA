package ONTAPJAVA_5;

import java.util.Scanner;

public class MainBai5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		KhuPho kp = new KhuPho();

		kp.nhap(sc);
		System.out.println("\n--- Thông tin các hộ dân ---");
		kp.hienThiThongTin();

		kp.hienThiNguoi80Tuoi(2025);

		sc.close();
	}
}

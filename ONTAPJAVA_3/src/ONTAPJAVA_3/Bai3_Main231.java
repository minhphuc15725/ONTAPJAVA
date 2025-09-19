package ONTAPJAVA_3;

import java.util.Scanner;

public class Bai3_Main231 {
	public static void main(String[] args) {
		QuanLySach ql = new QuanLySach();
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("\n--- MENU ---");
			System.out.println("1. Thêm tài liệu");
			System.out.println("2. Tìm theo mã");
			System.out.println("3. Hiển thị tất cả");
			System.out.println("0. Thoát");
			System.out.print("Chọn: ");
			int chon = sc.nextInt();
			sc.nextLine();

			switch (chon) {
			case 1:
				ql.themTaiLieu();
				break;
			case 2:
				ql.timTheoMa();
				break;
			case 3:
				ql.hienThiTatCa();
				break;
			case 0:
				return;
			default:
				System.out.println("Sai lựa chọn!");
			}
		}
	}
}

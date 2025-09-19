package ONTAPJAVA_4;

import java.util.Scanner;

public class Bai4_Main231 {
	public static void main(String[] args) {
		TuyenSinh ql = new TuyenSinh();
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("\n--- MENU ---");
			System.out.println("1. Nhập thí sinh");
			System.out.println("2. Hiển thị theo SBD");
			System.out.println("3. Hiển thị tất cả");
			System.out.println("0. Thoát");
			System.out.print("Chọn: ");
			int chon = sc.nextInt();
			sc.nextLine();

			switch (chon) {
			case 1:
				ql.nhapThiSinh();
				break;
			case 2:
				ql.hienThiTheoSBD();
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

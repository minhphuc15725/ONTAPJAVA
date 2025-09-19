package ONTAPJAVA_2;

import java.util.Scanner;

public class Main231 {
	public static void main(String[] args) {
		Scanner sc231 = new Scanner(System.in);
		QLCB231 ql = new QLCB231();
		int choice231;

		do {
			System.out.println("\n===== MENU QUẢN LÝ CÁN BỘ =====");
			System.out.println("1. Nhập cán bộ mới");
			System.out.println("2. Tìm kiếm theo họ tên");
			System.out.println("3. Hiển thị tất cả cán bộ");
			System.out.println("0. Thoát");
			System.out.print("Chọn: ");
			choice231 = sc231.nextInt();
			sc231.nextLine();

			switch (choice231) {
			case 1:
				ql.nhapCanBo231(sc231);
				break;
			case 2:
				System.out.print("Nhập tên cần tìm: ");
				String ten = sc231.nextLine();
				ql.timKiemTheoTen231(ten);
				break;
			case 3:
				ql.hienThiTatCa231();
				break;
			case 0:
				System.out.println("Thoát chương trình!");
				break;
			default:
				System.out.println("Chọn sai, mời chọn lại!");
			}
		} while (choice231 != 0);

		sc231.close();
	}
}

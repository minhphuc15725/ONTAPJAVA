package ONTAPJAVA_10;

import java.util.Scanner;

public class KhachHang {
	private String hoTenChuHo231;
	private String soNha231;
	private String maCongTo231;

	public void nhap() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Nhập họ tên chủ hộ: ");
		hoTenChuHo231 = sc.nextLine();
		System.out.print("Nhập số nhà: ");
		soNha231 = sc.nextLine();
		System.out.print("Nhập mã số công tơ: ");
		maCongTo231 = sc.nextLine();
	}

	public void hienThi() {
		System.out.println("Họ tên chủ hộ: " + hoTenChuHo231);
		System.out.println("Số nhà: " + soNha231);
		System.out.println("Mã số công tơ: " + maCongTo231);
	}
}

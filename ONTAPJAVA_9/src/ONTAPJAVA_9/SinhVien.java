package ONTAPJAVA_9;

import java.util.Scanner;

public class SinhVien {
	private String hoTen231;
	private String maSV231;
	private String ngaySinh231;
	private String lop231;

	public void nhap() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Nhập họ tên: ");
		hoTen231 = sc.nextLine();
		System.out.print("Nhập mã SV: ");
		maSV231 = sc.nextLine();
		System.out.print("Nhập ngày sinh: ");
		ngaySinh231 = sc.nextLine();
		System.out.print("Nhập lớp: ");
		lop231 = sc.nextLine();
	}

	public void hienThi() {
		System.out.println("Họ tên: " + hoTen231);
		System.out.println("Mã SV: " + maSV231);
		System.out.println("Ngày sinh: " + ngaySinh231);
		System.out.println("Lớp: " + lop231);
	}

	public String getHoTen() {
		return hoTen231;
	}
}

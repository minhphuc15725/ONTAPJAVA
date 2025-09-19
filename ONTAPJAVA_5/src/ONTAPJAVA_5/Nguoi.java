package ONTAPJAVA_5;

import java.util.Scanner;

public class Nguoi {
	private String hoTen231;
	private String ngaySinh231; // để đơn giản: nhập năm sinh (yyyy)
	private String ngheNghiep231;

	public Nguoi() {
	}

	public Nguoi(String hoTen, String ngaySinh, String ngheNghiep) {
		this.hoTen231 = hoTen;
		this.ngaySinh231 = ngaySinh;
		this.ngheNghiep231 = ngheNghiep;
	}

	public void nhap(Scanner sc) {
		sc.nextLine();
		System.out.print("Nhập họ tên: ");
		hoTen231 = sc.nextLine();
		System.out.print("Nhập năm sinh (yyyy): ");
		ngaySinh231 = sc.nextLine();
		System.out.print("Nhập nghề nghiệp: ");
		ngheNghiep231 = sc.nextLine();
	}

	public void hienThi() {
		System.out.println("Họ tên: " + hoTen231 + ", Năm sinh: " + ngaySinh231 + ", Nghề nghiệp: " + ngheNghiep231);
	}

	public int getTuoi(int namHienTai) {
		try {
			int namSinh231 = Integer.parseInt(ngaySinh231);
			return namHienTai - namSinh231;
		} catch (Exception e) {
			return -1; // nếu nhập sai định dạng
		}
	}
}

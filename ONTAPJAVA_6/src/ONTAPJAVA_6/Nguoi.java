package ONTAPJAVA_6;

import java.util.Scanner;

public class Nguoi {
	private String hoTen231;
	private String ngaySinh231;
	private String soCMND231;

	public Nguoi() {
	}

	public Nguoi(String hoTen, String ngaySinh, String soCMND) {
		this.hoTen231 = hoTen;
		this.ngaySinh231 = ngaySinh;
		this.soCMND231 = soCMND;
	}

	public void nhap(Scanner sc) {
		sc.nextLine();
		System.out.print("Nhập họ tên: ");
		hoTen231 = sc.nextLine();
		System.out.print("Nhập ngày sinh: ");
		ngaySinh231 = sc.nextLine();
		System.out.print("Nhập số CMND: ");
		soCMND231 = sc.nextLine();
	}

	public void hienThi() {
		System.out.println("Họ tên: " + hoTen231 + ", Ngày sinh: " + ngaySinh231 + ", CMND: " + soCMND231);
	}

	public String getSoCMND() {
		return soCMND231;
	}
}

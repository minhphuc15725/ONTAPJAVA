package ONTAPJAVA_7;

import java.util.Scanner;

public class Nguoi {
	private String hoTen231;
	private String ngaySinh231; // để đơn giản chỉ nhập năm sinh
	private String queQuan231;

	public Nguoi() {
	}

	public Nguoi(String hoTen, String ngaySinh, String queQuan) {
		this.hoTen231 = hoTen;
		this.ngaySinh231 = ngaySinh;
		this.queQuan231 = queQuan;
	}

	public void nhap(Scanner sc) {
		sc.nextLine();
		System.out.print("Nhập họ tên: ");
		hoTen231 = sc.nextLine();
		System.out.print("Nhập năm sinh: ");
		ngaySinh231 = sc.nextLine();
		System.out.print("Nhập quê quán: ");
		queQuan231 = sc.nextLine();
	}

	public void hienThi() {
		System.out.println("Họ tên: " + hoTen231 + ", Năm sinh: " + ngaySinh231 + ", Quê quán: " + queQuan231);
	}

	public String getNamSinh() {
		return ngaySinh231;
	}

	public String getQueQuan() {
		return queQuan231;
	}
}

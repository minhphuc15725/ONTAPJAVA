package ONTAPJAVA_5;

import java.util.ArrayList;
import java.util.Scanner;

public class HoDan {
	private int soThanhVien;
	private String soNha;
	private ArrayList<Nguoi> thanhVien;

	public HoDan() {
		thanhVien = new ArrayList<>();
	}

	public void nhap(Scanner sc) {
		System.out.print("Nhập số nhà: ");
		soNha = sc.next();
		System.out.print("Nhập số thành viên: ");
		soThanhVien = sc.nextInt();

		thanhVien.clear();
		for (int i = 0; i < soThanhVien; i++) {
			System.out.println("Nhập thông tin thành viên thứ " + (i + 1));
			Nguoi n = new Nguoi();
			n.nhap(sc);
			thanhVien.add(n);
		}
	}

	public void hienThi() {
		System.out.println("Hộ dân - Số nhà: " + soNha + ", Số thành viên: " + soThanhVien);
		for (Nguoi n : thanhVien) {
			n.hienThi();
		}
	}

	public boolean coNguoi80Tuoi(int namHienTai) {
		for (Nguoi n : thanhVien) {
			if (n.getTuoi(namHienTai) == 80) {
				return true;
			}
		}
		return false;
	}
}

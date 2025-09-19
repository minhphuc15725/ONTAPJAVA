package ONTAPJAVA_6;

import java.util.Scanner;

public class KhachTro {
	private Nguoi nguoi231;
	private int soNgayTro231;
	private String loaiPhong231;
	private double giaPhong231;

	public KhachTro() {
		nguoi231 = new Nguoi();
	}

	public void nhap(Scanner sc) {
		nguoi231.nhap(sc);
		System.out.print("Nhập số ngày trọ: ");
		soNgayTro231 = sc.nextInt();
		sc.nextLine();
		System.out.print("Nhập loại phòng: ");
		loaiPhong231 = sc.nextLine();
		System.out.print("Nhập giá phòng/ngày: ");
		giaPhong231 = sc.nextDouble();
	}

	public void hienThi() {
		nguoi231.hienThi();
		System.out.println(
				"Số ngày trọ: " + soNgayTro231 + ", Loại phòng: " + loaiPhong231 + ", Giá phòng/ngày: " + giaPhong231);
	}

	public String getSoCMND() {
		return nguoi231.getSoCMND();
	}

	public double tinhTien() {
		return soNgayTro231 * giaPhong231;
	}
}

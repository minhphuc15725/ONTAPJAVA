package ONTAPJAVA_8;

import java.util.Scanner;

public class CBGV {
	private Nguoi thongTinCaNhan;
	private double luongCung;
	private double thuong;
	private double phat;
	private double luongThucLinh;

	public CBGV() {
		thongTinCaNhan = new Nguoi();
	}

	public void nhap(Scanner sc) {
		thongTinCaNhan.nhap(sc);
		System.out.print("Nhập lương cứng: ");
		luongCung = sc.nextDouble();
		System.out.print("Nhập tiền thưởng: ");
		thuong = sc.nextDouble();
		System.out.print("Nhập tiền phạt: ");
		phat = sc.nextDouble();
		tinhLuong();
	}

	public void hienThi() {
		thongTinCaNhan.hienThi();
		System.out.println("Lương cứng: " + luongCung + ", Thưởng: " + thuong + ", Phạt: " + phat
				+ ", Lương thực lĩnh: " + luongThucLinh);
	}

	public void tinhLuong() {
		luongThucLinh = luongCung + thuong - phat;
	}

	public double getLuongThucLinh() {
		return luongThucLinh;
	}
}

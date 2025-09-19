package ONTAPJAVA_7;

import java.util.Scanner;

public class HSHocSinh {
	private Nguoi thongTinCaNhan;
	private String lop;
	private String khoaHoc;
	private String kyHoc;

	public HSHocSinh() {
		thongTinCaNhan = new Nguoi();
	}

	public void nhap(Scanner sc) {
		thongTinCaNhan.nhap(sc);
		System.out.print("Nhập lớp: ");
		lop = sc.nextLine();
		System.out.print("Nhập khóa học: ");
		khoaHoc = sc.nextLine();
		System.out.print("Nhập kỳ học: ");
		kyHoc = sc.nextLine();
	}

	public void hienThi() {
		thongTinCaNhan.hienThi();
		System.out.println("Lớp: " + lop + ", Khóa học: " + khoaHoc + ", Kỳ học: " + kyHoc);
	}

	public boolean laHocSinh1985ThaiNguyen() {
		return thongTinCaNhan.getNamSinh().equals("1985")
				&& thongTinCaNhan.getQueQuan().equalsIgnoreCase("Thái Nguyên");
	}

	public boolean laHocSinhLop10A1() {
		return lop.equalsIgnoreCase("10A1");
	}
}

package ONTAPJAVA_10;

import java.util.Scanner;

public class BienLai {
	private KhachHang kh;
	private int chiSoCu231;
	private int chiSoMoi231;

	public void nhap() {
		Scanner sc = new Scanner(System.in);
		kh = new KhachHang();
		System.out.println("Nhập thông tin khách hàng:");
		kh.nhap();

		System.out.print("Nhập chỉ số cũ: ");
		chiSoCu231 = sc.nextInt();
		System.out.print("Nhập chỉ số mới: ");
		chiSoMoi231 = sc.nextInt();
	}

	public void hienThi() {
		System.out.println("=== Biên lai thu tiền điện ===");
		kh.hienThi();
		System.out.println("Chỉ số cũ: " + chiSoCu231);
		System.out.println("Chỉ số mới: " + chiSoMoi231);
		System.out.println("Số tiền phải trả: " + tinhTien() + " VND");
	}

	public int tinhTien() {
		return (chiSoMoi231 - chiSoCu231) * 750;
	}
}

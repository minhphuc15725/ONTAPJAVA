package ONTAPJAVA_9;

import java.util.Scanner;

public class TheMuon {
	private String soPhieuMuon;
	private String ngayMuon;
	private String hanTra;
	private String soHieuSach;
	private SinhVien sv;

	public void nhap() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Nhập số phiếu mượn: ");
		soPhieuMuon = sc.nextLine();
		System.out.print("Nhập ngày mượn: ");
		ngayMuon = sc.nextLine();
		System.out.print("Nhập hạn trả: ");
		hanTra = sc.nextLine();
		System.out.print("Nhập số hiệu sách: ");
		soHieuSach = sc.nextLine();
		System.out.println("Nhập thông tin sinh viên mượn sách: ");
		sv = new SinhVien();
		sv.nhap();
	}

	public void hienThi() {
		System.out.println("=== Thông tin thẻ mượn ===");
		System.out.println("Số phiếu mượn: " + soPhieuMuon);
		System.out.println("Ngày mượn: " + ngayMuon);
		System.out.println("Hạn trả: " + hanTra);
		System.out.println("Số hiệu sách: " + soHieuSach);
		sv.hienThi();
	}

	public String getHanTra() {
		return hanTra;
	}

	public SinhVien getSinhVien() {
		return sv;
	}

	public String getSoHieuSach() {
		return soHieuSach;
	}
}

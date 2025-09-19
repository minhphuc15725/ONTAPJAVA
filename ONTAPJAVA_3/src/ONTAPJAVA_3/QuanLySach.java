package ONTAPJAVA_3;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySach {
	private ArrayList<TaiLieu> danhSach = new ArrayList<>();
	private Scanner sc = new Scanner(System.in);

	// Nhập thông tin tài liệu
	public void themTaiLieu() {
		System.out.println("Chọn loại: 1.Sách  2.Tạp chí  3.Báo");
		int loai = sc.nextInt();
		sc.nextLine();

		System.out.print("Mã tài liệu: ");
		String ma = sc.nextLine();
		System.out.print("NXB: ");
		String nxb = sc.nextLine();
		System.out.print("Số bản phát hành: ");
		int soBan = sc.nextInt();
		sc.nextLine();

		switch (loai) {
		case 1:
			System.out.print("Tên tác giả: ");
			String tg = sc.nextLine();
			System.out.print("Số trang: ");
			int st = sc.nextInt();
			danhSach.add(new Sach(ma, nxb, soBan, tg, st));
			break;
		case 2:
			System.out.print("Số phát hành: ");
			int sph = sc.nextInt();
			System.out.print("Tháng phát hành: ");
			int th = sc.nextInt();
			danhSach.add(new TapChi(ma, nxb, soBan, sph, th));
			break;
		case 3:
			System.out.print("Ngày phát hành: ");
			String ngay = sc.nextLine();
			danhSach.add(new Bao(ma, nxb, soBan, ngay));
			break;
		default:
			System.out.println("Loại không hợp lệ!");
		}
	}

	// Tìm kiếm theo mã
	public void timTheoMa() {
		System.out.print("Nhập mã tài liệu cần tìm: ");
		String ma = sc.nextLine();
		for (TaiLieu tl : danhSach) {
			if (tl.getMaTaiLieu().equalsIgnoreCase(ma)) {
				tl.hienThi();
				return;
			}
		}
		System.out.println("Không tìm thấy!");
	}

	// Hiển thị tất cả
	public void hienThiTatCa() {
		for (TaiLieu tl : danhSach) {
			tl.hienThi();
		}
	}
}

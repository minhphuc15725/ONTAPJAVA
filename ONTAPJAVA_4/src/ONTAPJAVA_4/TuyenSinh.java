package ONTAPJAVA_4;

import java.util.ArrayList;
import java.util.Scanner;

public class TuyenSinh {
	private ArrayList<ThiSinh> danhSach = new ArrayList<>();
	private Scanner sc = new Scanner(System.in);

	// Nhập thí sinh
	public void nhapThiSinh() {
		System.out.println("Chọn khối: 1.Khối A  2.Khối B  3.Khối C");
		int loai = sc.nextInt();
		sc.nextLine();

		System.out.print("Số báo danh: ");
		String sbd = sc.nextLine();
		System.out.print("Họ tên: ");
		String ht = sc.nextLine();
		System.out.print("Địa chỉ: ");
		String dc = sc.nextLine();
		System.out.print("Khu vực ưu tiên: ");
		String kv = sc.nextLine();

		switch (loai) {
		case 1:
			danhSach.add(new ThiSinhKhoiA(sbd, ht, dc, kv));
			break;
		case 2:
			danhSach.add(new ThiSinhKhoiB(sbd, ht, dc, kv));
			break;
		case 3:
			danhSach.add(new ThiSinhKhoiC(sbd, ht, dc, kv));
			break;
		default:
			System.out.println("Lựa chọn không hợp lệ!");
		}
	}

	// Hiển thị 1 thí sinh theo SBD
	public void hienThiTheoSBD() {
		System.out.print("Nhập SBD cần tìm: ");
		String sbd = sc.nextLine();
		for (ThiSinh ts : danhSach) {
			if (ts.getSoBaoDanh().equalsIgnoreCase(sbd)) {
				ts.hienThi();
				return;
			}
		}
		System.out.println("Không tìm thấy!");
	}

	// Hiển thị toàn bộ
	public void hienThiTatCa() {
		for (ThiSinh ts : danhSach) {
			ts.hienThi();
		}
	}
}

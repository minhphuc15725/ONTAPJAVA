package ONTAPJAVA_6;

import java.util.ArrayList;
import java.util.Scanner;

public class KhachSan {
	private ArrayList<KhachTro> dsKhach231;

	public KhachSan() {
		dsKhach231 = new ArrayList<>();
	}

	public void nhap(Scanner sc) {
		System.out.print("Nhập số khách trọ: ");
		int n = sc.nextInt();
		for (int i = 0; i < n; i++) {
			System.out.println("==> Nhập thông tin khách trọ thứ " + (i + 1));
			KhachTro kt = new KhachTro();
			kt.nhap(sc);
			dsKhach231.add(kt);
		}
	}

	public void hienThi() {
		System.out.println("\n--- Danh sách khách trọ ---");
		for (KhachTro kt : dsKhach231) {
			kt.hienThi();
		}
	}

	public void traPhong(Scanner sc) {
		sc.nextLine();
		System.out.print("\nNhập số CMND khách muốn trả phòng: ");
		String cmnd = sc.nextLine();
		KhachTro canXoa = null;

		for (KhachTro kt : dsKhach231) {
			if (kt.getSoCMND().equals(cmnd)) {
				System.out.println("Thông tin khách hàng:");
				kt.hienThi();
				System.out.println("Số tiền phải trả: " + kt.tinhTien());
				canXoa = kt;
				break;
			}
		}

		if (canXoa != null) {
			dsKhach231.remove(canXoa);
			System.out.println("==> Khách đã trả phòng!");
		} else {
			System.out.println("Không tìm thấy khách có CMND: " + cmnd);
		}
	}
}

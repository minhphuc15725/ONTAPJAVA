package ONTAPJAVA_2;

import java.util.ArrayList;
import java.util.Scanner;

public class QLCB231 {
	private ArrayList<CanBo231> danhSach231 = new ArrayList<>();

	public void nhapCanBo231(Scanner sc231) {
		System.out.println("Chọn loại cán bộ: 1-Công nhân, 2-Kỹ sư, 3-Nhân viên");
		int loai231 = sc231.nextInt();
		sc231.nextLine();

		System.out.print("Họ tên: ");
		String hoTen = sc231.nextLine();
		System.out.print("Ngày sinh: ");
		String ngaySinh = sc231.nextLine();
		System.out.print("Giới tính: ");
		String gioiTinh = sc231.nextLine();
		System.out.print("Địa chỉ: ");
		String diaChi = sc231.nextLine();

		switch (loai231) {
		case 1:
			System.out.print("Bậc công nhân: ");
			int bac = sc231.nextInt();
			CongNhan231 cn = new CongNhan231(hoTen, ngaySinh, gioiTinh, diaChi, bac);
			danhSach231.add(cn);
			break;
		case 2:
			System.out.print("Ngành đào tạo: ");
			String nganh = sc231.nextLine();
			KySu231 ks = new KySu231(hoTen, ngaySinh, gioiTinh, diaChi, nganh);
			danhSach231.add(ks);
			break;
		case 3:
			System.out.print("Công việc: ");
			String cv = sc231.nextLine();
			NhanVien231 nv = new NhanVien231(hoTen, ngaySinh, gioiTinh, diaChi, cv);
			danhSach231.add(nv);
			break;
		default:
			System.out.println("Lựa chọn không hợp lệ!");
		}
	}

	public void timKiemTheoTen231(String ten231) {
		for (CanBo231 cb : danhSach231) {
			if (cb.getHoTen231().equalsIgnoreCase(ten231)) {
				cb.hienThiThongTin231();
				return;
			}
		}
		System.out.println("Không tìm thấy cán bộ tên: " + ten231);
	}

	public void hienThiTatCa231() {
		for (CanBo231 cb : danhSach231) {
			cb.hienThiThongTin231();
			System.out.println("---------------");
		}
	}
}

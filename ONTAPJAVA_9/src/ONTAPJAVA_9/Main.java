package ONTAPJAVA_9;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Nhập số lượng thẻ mượn: ");
		int n = Integer.parseInt(sc.nextLine());

		TheMuon[] ds = new TheMuon[n];
		for (int i = 0; i < n; i++) {
			System.out.println("\nNhập thông tin thẻ mượn thứ " + (i + 1) + ": ");
			ds[i] = new TheMuon();
			ds[i].nhap();
		}

		System.out.println("\n=== Danh sách sinh viên cần trả sách vào ngày cuối tháng ===");
		for (TheMuon tm : ds) {
			if (tm.getHanTra().endsWith("30") || tm.getHanTra().endsWith("31")) {
				tm.getSinhVien().hienThi();
				System.out.println("Sách mượn: " + tm.getSoHieuSach());
				System.out.println("-------------------------");
			}
		}
	}
}

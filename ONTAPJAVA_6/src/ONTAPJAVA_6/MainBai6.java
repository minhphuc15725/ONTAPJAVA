package ONTAPJAVA_6;

import java.util.Scanner;

public class MainBai6 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		KhachSan ks = new KhachSan();

		ks.nhap(sc);
		ks.hienThi();

		ks.traPhong(sc);

		System.out.println("\n--- Danh sách khách trọ sau khi trả phòng ---");
		ks.hienThi();

		sc.close();
	}
}

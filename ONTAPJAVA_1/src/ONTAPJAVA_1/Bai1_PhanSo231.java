package ONTAPJAVA_1;

import java.util.Scanner;

public class Bai1_PhanSo231 {
	private int tu231;
	private int mau231;

	// ===== Constructor =====
	public Bai1_PhanSo231() {
		this.tu231 = 0;
		this.mau231 = 1;
	}

	public Bai1_PhanSo231(int tu231, int mau231) {
		if (mau231 == 0) {
			throw new IllegalArgumentException("Mẫu số không được bằng 0");
		}
		this.tu231 = tu231;
		this.mau231 = mau231;
		this.rutGon231();
	}

	// ===== Nhập phân số =====
	public void nhap231(Scanner sc231) {
		System.out.print("Nhập tử số: ");
		tu231 = sc231.nextInt();
		do {
			System.out.print("Nhập mẫu số (khác 0): ");
			mau231 = sc231.nextInt();
		} while (mau231 == 0);
		rutGon231();
	}

	// ===== UCLN =====
	public int gcd231(int a231, int b231) {
		a231 = Math.abs(a231);
		b231 = Math.abs(b231);
		while (b231 != 0) {
			int tmp231 = b231;
			b231 = a231 % b231;
			a231 = tmp231;
		}
		return a231;
	}

	// ===== Rút gọn =====
	public void rutGon231() {
		int ucln231 = gcd231(tu231, mau231);
		tu231 /= ucln231;
		mau231 /= ucln231;
		if (mau231 < 0) {
			tu231 = -tu231;
			mau231 = -mau231;
		}
	}

	// ===== Kiểm tra tối giản =====
	public boolean laToiGian231() {
		return gcd231(tu231, mau231) == 1;
	}

	// ===== Các phép toán =====
	public Bai1_PhanSo231 cong231(Bai1_PhanSo231 ps231) {
		int tuMoi231 = this.tu231 * ps231.mau231 + ps231.tu231 * this.mau231;
		int mauMoi231 = this.mau231 * ps231.mau231;
		return new Bai1_PhanSo231(tuMoi231, mauMoi231);
	}

	public Bai1_PhanSo231 tru231(Bai1_PhanSo231 ps231) {
		int tuMoi231 = this.tu231 * ps231.mau231 - ps231.tu231 * this.mau231;
		int mauMoi231 = this.mau231 * ps231.mau231;
		return new Bai1_PhanSo231(tuMoi231, mauMoi231);
	}

	public Bai1_PhanSo231 nhan231(Bai1_PhanSo231 ps231) {
		int tuMoi231 = this.tu231 * ps231.tu231;
		int mauMoi231 = this.mau231 * ps231.mau231;
		return new Bai1_PhanSo231(tuMoi231, mauMoi231);
	}

	public Bai1_PhanSo231 chia231(Bai1_PhanSo231 ps231) {
		if (ps231.tu231 == 0) {
			throw new ArithmeticException("Không thể chia cho phân số có tử số = 0");
		}
		int tuMoi231 = this.tu231 * ps231.mau231;
		int mauMoi231 = this.mau231 * ps231.tu231;
		return new Bai1_PhanSo231(tuMoi231, mauMoi231);
	}

	@Override
	public String toString() {
		if (mau231 == 1)
			return String.valueOf(tu231);
		return tu231 + "/" + mau231;
	}

	// ===== Main có menu =====
	public static void main(String[] args) {
		Scanner sc231 = new Scanner(System.in);

		int choice231;
		do {
			System.out.println("\n===== MENU =====");
			System.out.println("1. Cộng 2 phân số");
			System.out.println("2. Trừ 2 phân số");
			System.out.println("3. Nhân 2 phân số");
			System.out.println("4. Chia 2 phân số");
			System.out.println("5. Kiểm tra phân số có tối giản không");
			System.out.println("6. Rút gọn phân số");
			System.out.println("0. Thoát");
			System.out.print("Chọn chức năng: ");
			choice231 = sc231.nextInt();

			switch (choice231) {
			case 1: {
				System.out.println("Nhập phân số thứ nhất:");
				Bai1_PhanSo231 ps1 = new Bai1_PhanSo231();
				ps1.nhap231(sc231);

				System.out.println("Nhập phân số thứ hai:");
				Bai1_PhanSo231 ps2 = new Bai1_PhanSo231();
				ps2.nhap231(sc231);

				System.out.println("Kết quả: " + ps1 + " + " + ps2 + " = " + ps1.cong231(ps2));
				break;
			}
			case 2: {
				System.out.println("Nhập phân số thứ nhất:");
				Bai1_PhanSo231 ps1 = new Bai1_PhanSo231();
				ps1.nhap231(sc231);

				System.out.println("Nhập phân số thứ hai:");
				Bai1_PhanSo231 ps2 = new Bai1_PhanSo231();
				ps2.nhap231(sc231);

				System.out.println("Kết quả: " + ps1 + " - " + ps2 + " = " + ps1.tru231(ps2));
				break;
			}
			case 3: {
				System.out.println("Nhập phân số thứ nhất:");
				Bai1_PhanSo231 ps1 = new Bai1_PhanSo231();
				ps1.nhap231(sc231);

				System.out.println("Nhập phân số thứ hai:");
				Bai1_PhanSo231 ps2 = new Bai1_PhanSo231();
				ps2.nhap231(sc231);

				System.out.println("Kết quả: " + ps1 + " * " + ps2 + " = " + ps1.nhan231(ps2));
				break;
			}
			case 4: {
				System.out.println("Nhập phân số thứ nhất:");
				Bai1_PhanSo231 ps1 = new Bai1_PhanSo231();
				ps1.nhap231(sc231);

				System.out.println("Nhập phân số thứ hai:");
				Bai1_PhanSo231 ps2 = new Bai1_PhanSo231();
				ps2.nhap231(sc231);

				System.out.println("Kết quả: " + ps1 + " / " + ps2 + " = " + ps1.chia231(ps2));
				break;
			}
			case 5: {
				Bai1_PhanSo231 ps = new Bai1_PhanSo231();
				System.out.println("Nhập phân số cần kiểm tra:");
				ps.nhap231(sc231);
				System.out.println("Phân số " + ps + (ps.laToiGian231() ? " là tối giản" : " chưa tối giản"));
				break;
			}
			case 6: {
				Bai1_PhanSo231 ps = new Bai1_PhanSo231();
				System.out.println("Nhập phân số cần rút gọn:");
				ps.nhap231(sc231);
				System.out.println("Phân số sau rút gọn = " + ps);
				break;
			}
			case 0:
				System.out.println("Thoát chương trình!");
				break;
			default:
				System.out.println("Lựa chọn không hợp lệ!");
			}
		} while (choice231 != 0);

		sc231.close();
	}
}

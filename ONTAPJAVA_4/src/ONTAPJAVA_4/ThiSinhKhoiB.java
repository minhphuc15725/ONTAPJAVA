package ONTAPJAVA_4;

public class ThiSinhKhoiB extends ThiSinh {
	private final String[] monThi = { "Toán", "Hóa", "Sinh" };

	public ThiSinhKhoiB(String soBaoDanh, String hoTen, String diaChi, String khuVuc) {
		super(soBaoDanh, hoTen, diaChi, khuVuc);
	}

	@Override
	public void hienThi() {
		super.hienThi();
		System.out.print("Khối B - Môn thi: ");
		for (String m : monThi) {
			System.out.print(m + " ");
		}
		System.out.println();
	}
}

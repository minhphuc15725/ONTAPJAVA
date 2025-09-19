package ONTAPJAVA_4;

public class ThiSinhKhoiA extends ThiSinh {
	private final String[] monThi = { "Toán", "Lý", "Hóa" };

	public ThiSinhKhoiA(String soBaoDanh, String hoTen, String diaChi, String khuVuc) {
		super(soBaoDanh, hoTen, diaChi, khuVuc);
	}

	@Override
	public void hienThi() {
		super.hienThi();
		System.out.print("Khối A - Môn thi: ");
		for (String m : monThi) {
			System.out.print(m + " ");
		}
		System.out.println();
	}
}

package ONTAPJAVA_4;

public class ThiSinhKhoiC extends ThiSinh {
	private final String[] monThi = { "Văn", "Sử", "Địa" };

	public ThiSinhKhoiC(String soBaoDanh, String hoTen, String diaChi, String khuVuc) {
		super(soBaoDanh, hoTen, diaChi, khuVuc);
	}

	@Override
	public void hienThi() {
		super.hienThi();
		System.out.print("Khối C - Môn thi: ");
		for (String m : monThi) {
			System.out.print(m + " ");
		}
		System.out.println();
	}
}

package ONTAPJAVA_4;

public class ThiSinh {
	private String soBaoDanh;
	private String hoTen;
	private String diaChi;
	private String khuVuc;

	public ThiSinh(String soBaoDanh, String hoTen, String diaChi, String khuVuc) {
		this.soBaoDanh = soBaoDanh;
		this.hoTen = hoTen;
		this.diaChi = diaChi;
		this.khuVuc = khuVuc;
	}

	public String getSoBaoDanh() {
		return soBaoDanh;
	}

	public void hienThi() {
		System.out.println("SBD: " + soBaoDanh + ", Họ tên: " + hoTen + ", Địa chỉ: " + diaChi + ", KVƯT: " + khuVuc);
	}
}

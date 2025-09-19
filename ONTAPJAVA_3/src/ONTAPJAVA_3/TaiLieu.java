package ONTAPJAVA_3;

public class TaiLieu {
	private String maTaiLieu;
	private String nhaXuatBan;
	private int soBanPhatHanh;

	public TaiLieu(String maTaiLieu, String nhaXuatBan, int soBanPhatHanh) {
		this.maTaiLieu = maTaiLieu;
		this.nhaXuatBan = nhaXuatBan;
		this.soBanPhatHanh = soBanPhatHanh;
	}

	public String getMaTaiLieu() {
		return maTaiLieu;
	}

	public void hienThi() {
		System.out.println("Mã: " + maTaiLieu + ", NXB: " + nhaXuatBan + ", Số bản: " + soBanPhatHanh);
	}
}

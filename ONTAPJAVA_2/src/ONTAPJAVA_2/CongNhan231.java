package ONTAPJAVA_2;

public class CongNhan231 extends CanBo231 {
	private int bac231;

	public CongNhan231() {
	}

	public CongNhan231(String hoTen231, String ngaySinh231, String gioiTinh231, String diaChi231, int bac231) {
		super(hoTen231, ngaySinh231, gioiTinh231, diaChi231);
		this.bac231 = bac231;
	}

	public int getBac231() {
		return bac231;
	}

	public void setBac231(int bac231) {
		this.bac231 = bac231;
	}

	@Override
	public void hienThiThongTin231() {
		super.hienThiThongTin231();
		System.out.println("Bậc: " + bac231 + "/7");
	}
}

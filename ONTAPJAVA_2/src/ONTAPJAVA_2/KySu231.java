package ONTAPJAVA_2;

public class KySu231 extends CanBo231 {
	private String nganhDaoTao231;

	public KySu231() {
	}

	public KySu231(String hoTen231, String ngaySinh231, String gioiTinh231, String diaChi231, String nganhDaoTao231) {
		super(hoTen231, ngaySinh231, gioiTinh231, diaChi231);
		this.nganhDaoTao231 = nganhDaoTao231;
	}

	public String getNganhDaoTao231() {
		return nganhDaoTao231;
	}

	public void setNganhDaoTao231(String nganhDaoTao231) {
		this.nganhDaoTao231 = nganhDaoTao231;
	}

	@Override
	public void hienThiThongTin231() {
		super.hienThiThongTin231();
		System.out.println("Ngành đào tạo: " + nganhDaoTao231);
	}
}

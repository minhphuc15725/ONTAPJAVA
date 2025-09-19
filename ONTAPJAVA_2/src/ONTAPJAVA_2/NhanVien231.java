package ONTAPJAVA_2;

public class NhanVien231 extends CanBo231 {
	private String congViec231;

	public NhanVien231() {
	}

	public NhanVien231(String hoTen231, String ngaySinh231, String gioiTinh231, String diaChi231, String congViec231) {
		super(hoTen231, ngaySinh231, gioiTinh231, diaChi231);
		this.congViec231 = congViec231;
	}

	public String getCongViec231() {
		return congViec231;
	}

	public void setCongViec231(String congViec231) {
		this.congViec231 = congViec231;
	}

	@Override
	public void hienThiThongTin231() {
		super.hienThiThongTin231();
		System.out.println("Công việc: " + congViec231);
	}
}

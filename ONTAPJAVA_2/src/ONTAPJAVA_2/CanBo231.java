package ONTAPJAVA_2;

public class CanBo231 {
	private String hoTen231;
	private String ngaySinh231;
	private String gioiTinh231;
	private String diaChi231;

	public CanBo231() {
	}

	public CanBo231(String hoTen231, String ngaySinh231, String gioiTinh231, String diaChi231) {
		this.hoTen231 = hoTen231;
		this.ngaySinh231 = ngaySinh231;
		this.gioiTinh231 = gioiTinh231;
		this.diaChi231 = diaChi231;
	}

	public String getHoTen231() {
		return hoTen231;
	}

	public void setHoTen231(String hoTen231) {
		this.hoTen231 = hoTen231;
	}

	public String getNgaySinh231() {
		return ngaySinh231;
	}

	public void setNgaySinh231(String ngaySinh231) {
		this.ngaySinh231 = ngaySinh231;
	}

	public String getGioiTinh231() {
		return gioiTinh231;
	}

	public void setGioiTinh231(String gioiTinh231) {
		this.gioiTinh231 = gioiTinh231;
	}

	public String getDiaChi231() {
		return diaChi231;
	}

	public void setDiaChi231(String diaChi231) {
		this.diaChi231 = diaChi231;
	}

	public void hienThiThongTin231() {
		System.out.println("Họ tên: " + hoTen231);
		System.out.println("Ngày sinh: " + ngaySinh231);
		System.out.println("Giới tính: " + gioiTinh231);
		System.out.println("Địa chỉ: " + diaChi231);
	}
}

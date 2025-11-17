package entity;

public class KhachHang {

	private String maKH, tenKH;
	private int namSinh;
	private String sdt, gioiTinh, diaChi;
	private int diemTichLuy;

	public KhachHang(String maKH, String tenKH, int namSinh, String sdt, String gioiTinh, String diaChi,
			int diemTichLuy) {
		this.maKH = maKH;
		this.tenKH = tenKH;
		this.namSinh = namSinh;
		this.sdt = sdt;
		this.gioiTinh = gioiTinh;
		this.diaChi = diaChi;
		this.diemTichLuy = diemTichLuy;
	}

	public KhachHang(String maKH, String tenKH, int namSinh, String sdt, String gioiTinh, String diaChi) {
		this.maKH = maKH;
		this.tenKH = tenKH;
		this.namSinh = namSinh;
		this.sdt = sdt;
		this.gioiTinh = gioiTinh;
		this.diaChi = diaChi;
	}
	
	
	
	public KhachHang() {
	}

	public String getMaKH() {
		return maKH;
	}

	public void setMaKH(String maKH) {
		this.maKH = maKH;
	}

	public String getTenKH() {
		return tenKH;
	}

	public void setTenKH(String tenKH) {
		this.tenKH = tenKH;
	}

	public int getNamSinh() {
		return namSinh;
	}

	public void setNamSinh(int namSinh) {
		this.namSinh = namSinh;
	}

	public String getSdt() {
		return sdt;
	}

	public void setSdt(String sdt) {
		this.sdt = sdt;
	}

	public String getGioiTinh() {
		return gioiTinh;
	}

	public void setGioiTinh(String gioiTinh) {
		this.gioiTinh = gioiTinh;
	}

	public String getDiaChi() {
		return diaChi;
	}

	public void setDiaChi(String diaChi) {
		this.diaChi = diaChi;
	}

	public int getDiemTichLuy() {
		return diemTichLuy;
	}

	public void setDiemTichLuy(int diemTichLuy) {
		this.diemTichLuy = diemTichLuy;
	}

}

package entity;

public class TaiKhoan {
	private String tenDangNhap, matKhau, vaiTro;
	private NhanVien nhanVien;
	private boolean trangThaiOnline;

	public TaiKhoan(String tenDangNhap, String matKhau, String vaiTro, NhanVien nhanVien, boolean trangThaiOnline) {
		super();
		this.tenDangNhap = tenDangNhap;
		this.matKhau = matKhau;
		this.vaiTro = vaiTro;
		this.nhanVien = nhanVien;
		this.trangThaiOnline = trangThaiOnline;
	}

	public TaiKhoan() {
		super();
	}

	public boolean isTrangThaiOnline() {
		return trangThaiOnline;
	}

	public void setTrangThaiOnline(boolean trangThaiOnline) {
		this.trangThaiOnline = trangThaiOnline;
	}

	public String getTenDangNhap() {
		return tenDangNhap;
	}

	public void setTenDangNhap(String tenDangNhap) {
		this.tenDangNhap = tenDangNhap;
	}

	public String getMatKhau() {
		return matKhau;
	}

	public void setMatKhau(String matKhau) {
		this.matKhau = matKhau;
	}

	public String getVaiTro() {
		return vaiTro;
	}

	public void setVaiTro(String vaiTro) {
		this.vaiTro = vaiTro;
	}

	public NhanVien getNhanVien() {
		return nhanVien;
	}

	public void setNhanVien(NhanVien nhanVien) {
		this.nhanVien = nhanVien;
	}

}

package entity;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class PhieuNhap {
	private String maPhieuNhap;
	private LocalDate ngayNhap;
	private NhaCungCap nhaCungCap;
	private NhanVien nhanVien;
	private double tongTien;
	private String ghiChu;

	public PhieuNhap(String maPhieuNhap, LocalDate ngayNhap, NhaCungCap nhaCungCap, NhanVien nhanVien, String ghiChu) {
		this.maPhieuNhap = maPhieuNhap;
		this.ngayNhap = ngayNhap;
		this.nhaCungCap = nhaCungCap;
		this.nhanVien = nhanVien;
		this.ghiChu = ghiChu;
	}

	public void setTongTien(double tongTien) {
		this.tongTien = tongTien;
	}

	public PhieuNhap() {
		// TODO Auto-generated constructor stub
	}

	public String getMaPhieuNhap() {
		return maPhieuNhap;
	}

	public void setMaPhieuNhap(String maPhieuNhap) {
		this.maPhieuNhap = maPhieuNhap;
	}

	public LocalDate getNgayNhap() {
		return ngayNhap;
	}

	public void setNgayNhap(LocalDate ngayNhap) {
		this.ngayNhap = ngayNhap;
	}

	public NhaCungCap getNhaCungCap() {
		return nhaCungCap;
	}

	public void setNhaCungCap(NhaCungCap nhaCungCap) {
		this.nhaCungCap = nhaCungCap;
	}

	public NhanVien getNhanVien() {
		return nhanVien;
	}

	public void setNhanVien(NhanVien nhanVien) {
		this.nhanVien = nhanVien;
	}

	public String getGhiChu() {
		return ghiChu;
	}

	public void setGhiChu(String ghiChu) {
		this.ghiChu = ghiChu;
	}

	@Override
	public int hashCode() {
		return Objects.hash(maPhieuNhap);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		PhieuNhap other = (PhieuNhap) obj;
		return Objects.equals(maPhieuNhap, other.maPhieuNhap);
	}

	public Object[] addToRowTable() {
		DecimalFormat df = new DecimalFormat("#,###");
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		return new Object[] { maPhieuNhap, dtf.format(ngayNhap), nhanVien.getTenNV(), nhaCungCap.getTenNCC(),
				df.format(tongTien), ghiChu };
	}

}

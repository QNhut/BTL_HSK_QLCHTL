package entity;

import java.text.DecimalFormat;
import java.util.Objects;

public class SanPham {
	private String maSP, tenSP;
	private NhaCungCap nhaCungCap;
	private LoaiSanPham loaiSanPham;
	private double giaBan;
	private int soLuongTon;
	private String donViTinh;
	private String hanSuDung;
	private String hinhAnh;

	DecimalFormat df = new DecimalFormat("#,###");

	public SanPham(String maSP, String tenSP, NhaCungCap nhaCungCap, LoaiSanPham loaiSanPham, double giaBan,
			int soLuongTon, String donViTinh, String hanSuDung, String hinhAnh) {
		this.maSP = maSP;
		this.tenSP = tenSP;
		this.nhaCungCap = nhaCungCap;
		this.loaiSanPham = loaiSanPham;
		this.giaBan = giaBan;
		this.soLuongTon = soLuongTon;
		this.donViTinh = donViTinh;
		this.hanSuDung = hanSuDung;
		this.hinhAnh = hinhAnh;
	}

	public SanPham(String maSP, String tenSP) {
		this.maSP = maSP;
		this.tenSP = tenSP;
	}

	public String getMaSP() {
		return maSP;
	}

	public void setMaSP(String maSP) {
		this.maSP = maSP;
	}

	public String getTenSP() {
		return tenSP;
	}

	public void setTenSP(String tenSP) {
		this.tenSP = tenSP;
	}

	public NhaCungCap getNhaCungCap() {
		return nhaCungCap;
	}

	public void setNhaCungCap(NhaCungCap nhaCungCap) {
		this.nhaCungCap = nhaCungCap;
	}

	public LoaiSanPham getLoaiSanPham() {
		return loaiSanPham;
	}

	public void setLoaiSanPham(LoaiSanPham loaiSanPham) {
		this.loaiSanPham = loaiSanPham;
	}

	public double getGiaBan() {
		return giaBan;
	}

	public void setGiaBan(double giaBan) {
		this.giaBan = giaBan;
	}

	public int getSoLuongTon() {
		return soLuongTon;
	}

	public void setSoLuongTon(int soLuongTon) {
		this.soLuongTon = soLuongTon;
	}

	public String getDonViTinh() {
		return donViTinh;
	}

	public void setDonViTinh(String donViTinh) {
		this.donViTinh = donViTinh;
	}

	public String getHanSuDung() {
		return hanSuDung;
	}

	public void setHanSuDung(String hanSuDung) {
		this.hanSuDung = hanSuDung;
	}

	public String getHinhAnh() {
		return hinhAnh;
	}

	public void setHinhAnh(String hinhAnh) {
		this.hinhAnh = hinhAnh;
	}

	@Override
	public int hashCode() {
		return Objects.hash(maSP);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SanPham other = (SanPham) obj;
		return Objects.equals(maSP, other.maSP);
	}

	@Override
	public String toString() {
		return tenSP;
	}

//	Tính trang thái
	public String getTrangThai() {
		if (soLuongTon == 0) {
			return "Hết hàng";
		} else if (soLuongTon > 0 && soLuongTon <= 20) {
			return "Sắp hết hàng";
		} else {
			return "Còn hàng";
		}
	}

	public Object[] addRowTable() {
		return new Object[] { maSP, tenSP, loaiSanPham.getTenLoaiSP(), df.format(giaBan), soLuongTon, donViTinh,
				nhaCungCap.getTenNCC(), hanSuDung, getTrangThai() };
	}

	public Object[] addRowTableNhapHang() {
		return new Object[] { maSP, tenSP, loaiSanPham.getTenLoaiSP(), nhaCungCap.getTenNCC(), soLuongTon, donViTinh,
				getTrangThai() };
	}

	public Object[] addRowTableTaoHoaDon() {
		return new Object[] { maSP, tenSP, loaiSanPham.getTenLoaiSP(), df.format(giaBan), soLuongTon, getTrangThai() };
	}

}

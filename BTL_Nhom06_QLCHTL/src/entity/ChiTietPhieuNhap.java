package entity;

import java.text.DecimalFormat;
import java.util.Objects;

public class ChiTietPhieuNhap {
	private PhieuNhap phieuNhap;
	private SanPham sanPham;
	private int soLuong;
	private double donGia;
	private double thanhTien;

	public ChiTietPhieuNhap(PhieuNhap phieuNhap, SanPham sanPham, int soLuong, double donGia, double thanhTien) {
		this.phieuNhap = phieuNhap;
		this.sanPham = sanPham;
		this.soLuong = soLuong;
		this.donGia = donGia;
		this.thanhTien = thanhTien;
	}

	public ChiTietPhieuNhap(PhieuNhap phieuNhap, SanPham sanPham, int soLuong, double donGia) {
		this.phieuNhap = phieuNhap;
		this.sanPham = sanPham;
		this.soLuong = soLuong;
		this.donGia = donGia;
	}

	public PhieuNhap getPhieuNhap() {
		return phieuNhap;
	}

	public void setPhieuNhap(PhieuNhap phieuNhap) {
		this.phieuNhap = phieuNhap;
	}

	public SanPham getSanPham() {
		return sanPham;
	}

	public void setSanPham(SanPham sanPham) {
		this.sanPham = sanPham;
	}

	public int getSoLuong() {
		return soLuong;
	}

	public void setSoLuong(int soLuong) {
		this.soLuong = soLuong;
	}

	public double getDonGia() {
		return donGia;
	}

	public void setDonGia(double donGia) {
		this.donGia = donGia;
	}

	public double getThanhTien() {
		return thanhTien;
	}

	public void setThanhTien(double thanhTien) {
		this.thanhTien = thanhTien;
	}

	@Override
	public int hashCode() {
		return Objects.hash(phieuNhap, sanPham);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ChiTietPhieuNhap other = (ChiTietPhieuNhap) obj;
		return Objects.equals(phieuNhap, other.phieuNhap) && Objects.equals(sanPham, other.sanPham);
	}

	public Object[] addToRowPN() {
		DecimalFormat df = new DecimalFormat("#,###");
		return new Object[] { sanPham.getMaSP(), sanPham.getTenSP(), soLuong, df.format(donGia), df.format(thanhTien) };
	}

}

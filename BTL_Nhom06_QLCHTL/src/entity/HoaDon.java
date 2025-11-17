package entity;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class HoaDon {
	private String maHD;
	private NhanVien nhanVien;
	private KhachHang khachHang;
	private LocalDate ngayLap;
	private double tongTien;
	private int tichDiem;
	private String phuongThucThanhToan;

	public HoaDon(String maHD, NhanVien nhanVien, KhachHang khachHang, LocalDate ngayLap, double tongTien,
			String phuongThucThanhToan) {
		this.maHD = maHD;
		this.nhanVien = nhanVien;
		this.khachHang = khachHang;
		this.ngayLap = ngayLap;
		this.tongTien = tongTien;
		this.phuongThucThanhToan = phuongThucThanhToan;
	}

	public HoaDon(String maHD, NhanVien nhanVien, KhachHang khachHang, LocalDate ngayLap, double tongTien, int tichDiem,
			String phuongThucThanhToan) {
		this.maHD = maHD;
		this.nhanVien = nhanVien;
		this.khachHang = khachHang;
		this.ngayLap = ngayLap;
		this.tongTien = tongTien;
		this.tichDiem = tichDiem;
		this.phuongThucThanhToan = phuongThucThanhToan;
	}

	public HoaDon() {
		// TODO Auto-generated constructor stub
	}

	public String getMaHD() {
		return maHD;
	}

	public void setMaHD(String maHD) {
		this.maHD = maHD;
	}

	public NhanVien getNhanVien() {
		return nhanVien;
	}

	public void setNhanVien(NhanVien nhanVien) {
		this.nhanVien = nhanVien;
	}

	public KhachHang getKhachHang() {
		return khachHang;
	}

	public void setKhachHang(KhachHang khachHang) {
		this.khachHang = khachHang;
	}

	public LocalDate getNgayLap() {
		return ngayLap;
	}

	public void setNgayLap(LocalDate ngayLap) {
		this.ngayLap = ngayLap;
	}

	public double getTongTien() {
		return tongTien;
	}

	public void setTongTien(double tongTien) {
		this.tongTien = tongTien;
	}

	public int getTichDiem() {
		return tichDiem;
	}

	public void setTichDiem(int tichDiem) {
		this.tichDiem = tichDiem;
	}

	public String getPhuongThucThanhToan() {
		return phuongThucThanhToan;
	}

	public void setPhuongThucThanhToan(String phuongThucThanhToan) {
		this.phuongThucThanhToan = phuongThucThanhToan;
	}

	@Override
	public int hashCode() {
		return Objects.hash(maHD);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		HoaDon other = (HoaDon) obj;
		return Objects.equals(maHD, other.maHD);
	}

	public Object[] addToRowTable() {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		DecimalFormat df = new DecimalFormat("#,###");
		return new Object[] { maHD, ngayLap.format(dtf), nhanVien.getTenNV(), df.format(tongTien), phuongThucThanhToan,
				khachHang.getTenKH() };
	}

}

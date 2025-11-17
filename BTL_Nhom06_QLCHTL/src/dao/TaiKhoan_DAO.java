package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import connectDB.connectDB;
import entity.NhanVien;
import entity.TaiKhoan;

public class TaiKhoan_DAO {
	private Connection con;

//	Đăng nhập tài khoản
	public TaiKhoan login(String tenDangNhap, String matKhau) {
		String sql = "select * from TaiKhoan tk join NhanVien nv on tk.MaNhanVien = nv.MaNhanVien "
				+ "where tk.TenDangNhap = ? and tk.MatKhau = ?";
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			con = connectDB.getInstance().getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setString(1, tenDangNhap);
			stmt.setString(2, matKhau);
			rs = stmt.executeQuery();

			if (rs.next()) {
				if (!setOnline(tenDangNhap, true)) {
					return null;
				}
//				Lấy thông tin nhân viên
				String maNV = rs.getString("MaNhanVien");
				String tenNV = rs.getString("TenNhanVien");
				String sDT = rs.getString("SoDienThoai");
				String cCCD = rs.getString("CCCD");
				String diaChi = rs.getString("DiaChi");
				String gioiTinh = rs.getString("GioiTinh");
				String chucVu = rs.getString("ChucVu");
				String caLam = rs.getString("CaLam");
				String trangThai = rs.getString("TrangThai");
				String hinhAnh = rs.getString("HinhAnh");
				NhanVien nv = new NhanVien(maNV, tenNV, sDT, cCCD, diaChi, gioiTinh, chucVu, caLam, trangThai, hinhAnh);
//				Lấy thông tin tài khoản
				String tenDangNhapNV = rs.getString("TenDangNhap");
				String matKhauNV = rs.getString("MatKhau");
				String vaiTro = rs.getString("VaiTro");
				boolean trangThaiOnline = rs.getInt("TrangThaiOnline") == 1;
				TaiKhoan tk = new TaiKhoan(tenDangNhapNV, matKhauNV, vaiTro, nv, trangThaiOnline);
				return tk;
			}

		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}

		return null;
	}

//	Chỉnh trạng thái online hay offline
	public boolean setOnline(String tenDangNhap, boolean online) {
		int n = 0;
		PreparedStatement stmt = null;
		String sql = "update TaiKhoan set TrangThaiOnline = ? where TenDangNhap = ?";
		try {
			con = connectDB.getInstance().getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setInt(1, online ? 1 : 0);
			stmt.setString(2, tenDangNhap);
			n = stmt.executeUpdate();

		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return n > 0;
	}
	
//	Lấy tài khoản đang online
	public TaiKhoan getOnlineTaiKhoan() {
		PreparedStatement stmt = null;
		ResultSet rs = null;
		String sql = "select * from TaiKhoan tk join NhanVien nv on tk.MaNhanVien = nv.MaNhanVien "+
					 "where tk.TrangThaiOnline = 1";
		try {
			con = connectDB.getInstance().getConnection();
			stmt = con.prepareStatement(sql);
			rs = stmt.executeQuery();
			
			if (rs.next()) {
//				Lấy thông tin nhân viên
				String maNV = rs.getString("MaNhanVien");
				String tenNV = rs.getString("TenNhanVien");
				String sDT = rs.getString("SoDienThoai");
				String cCCD = rs.getString("CCCD");
				String diaChi = rs.getString("DiaChi");
				String gioiTinh = rs.getString("GioiTinh");
				String chucVu = rs.getString("ChucVu");
				String caLam = rs.getString("CaLam");
				String trangThai = rs.getString("TrangThai");
				String hinhAnh = rs.getString("HinhAnh");
				NhanVien nv = new NhanVien(maNV, tenNV, sDT, cCCD, diaChi, gioiTinh, chucVu, caLam, trangThai, hinhAnh);
//				Lấy thông tin tài khoản
				String tenDangNhapNV = rs.getString("TenDangNhap");
				String matKhauNV = rs.getString("MatKhau");
				String vaiTro = rs.getString("VaiTro");
				boolean trangThaiOnline = rs.getInt("TrangThaiOnline") == 1;
				TaiKhoan tk = new TaiKhoan(tenDangNhapNV, matKhauNV, vaiTro, nv, trangThaiOnline);
				return tk;
			}
			
		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return null;
	}
	
	// logout
	public boolean logout(String tenDangNhap) {
	    return setOnline(tenDangNhap, false);
	}

}

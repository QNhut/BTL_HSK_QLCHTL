package dao;

import java.sql.*;
import java.util.ArrayList;

import connectDB.connectDB;
import entity.NhanVien;

public class NhanVien_DAO {
	private Connection con;
	private ArrayList<NhanVien> dsNV;

	public NhanVien_DAO() {
		dsNV = new ArrayList<NhanVien>();
	}

//	Lấy nhân viên từ mã 
	public NhanVien layNVTheoMa(String maNV) {
		NhanVien nv = null;
		try {
			con = connectDB.getInstance().getConnection();
			String sql = "select * from NhanVien where MaNhanVien = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maNV);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				String tenNV = rs.getString("TenNhanVien");
				String sDT = rs.getString("SoDienThoai");
				String cCCD = rs.getString("CCCD");
				String diaChi = rs.getString("DiaChi");
				String gioiTinh = rs.getString("GioiTinh");
				String chucVu = rs.getString("ChucVu");
				String caLam = rs.getString("CaLam");
				String trangThai = rs.getString("TrangThai");
				String hinhAnh = rs.getString("HinhAnh");

				diaChi = (diaChi == null) ? "" : diaChi;
				hinhAnh = (hinhAnh == null) ? "" : hinhAnh;

				nv = new NhanVien(maNV, tenNV, sDT, cCCD, diaChi, gioiTinh, chucVu, caLam, trangThai, hinhAnh);
			}
			rs.close();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return nv;
	}

	// Lấy tất cả nhân viên
	public ArrayList<NhanVien> docTuBanNhanVien() {
		dsNV.clear();
		try {
			con = connectDB.getInstance().getConnection();
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("select * from NhanVien ORDER BY MaNhanVien");
			while (rs.next()) {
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

				diaChi = (diaChi == null) ? "" : diaChi;
				hinhAnh = (hinhAnh == null) ? "" : hinhAnh;

				dsNV.add(new NhanVien(maNV, tenNV, sDT, cCCD, diaChi, gioiTinh, chucVu, caLam, trangThai, hinhAnh));
			}
			rs.close();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dsNV;
	}

	// Thêm nhân viên
	public boolean themNhanVien(NhanVien nv) {
		int n = 0;
		try {
			con = connectDB.getInstance().getConnection();
			String sql = "insert into NhanVien (MaNhanVien, TenNhanVien, GioiTinh, SoDienThoai, CCCD, DiaChi, ChucVu, CaLam, TrangThai, HinhAnh) "
					+ "values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, nv.getMaNV());
			stmt.setString(2, nv.getTenNV());
			stmt.setString(3, nv.getGioiTinh());
			stmt.setString(4, nv.getsDT());
			stmt.setString(5, nv.getcCCD());

			if (nv.getDiaChi() == null || nv.getDiaChi().isEmpty()) {
				stmt.setNull(6, Types.NVARCHAR);
			} else {
				stmt.setString(6, nv.getDiaChi());
			}

			stmt.setString(7, nv.getChucVu());
			stmt.setString(8, nv.getCaLam());
			stmt.setString(9, nv.getTrangThai());

			if (nv.getHinhAnh() == null || nv.getHinhAnh().isEmpty()) {
				stmt.setNull(10, Types.NVARCHAR);
			} else {
				stmt.setString(10, nv.getHinhAnh());
			}

			n = stmt.executeUpdate();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

	// Sửa nhân viên
	public boolean updateNhanVien(NhanVien nv) {
		int n = 0;
		try {
			con = connectDB.getInstance().getConnection();
			String sql = "UPDATE NhanVien SET TenNhanVien=?, GioiTinh=?, SoDienThoai=?, CCCD=?, DiaChi=?, ChucVu=?, CaLam=?, TrangThai=?, HinhAnh=? WHERE MaNhanVien=?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, nv.getTenNV());
			stmt.setString(2, nv.getGioiTinh());
			stmt.setString(3, nv.getsDT());
			stmt.setString(4, nv.getcCCD());

			if (nv.getDiaChi() == null || nv.getDiaChi().isEmpty()) {
				stmt.setNull(5, Types.NVARCHAR);
			} else {
				stmt.setString(5, nv.getDiaChi());
			}

			stmt.setString(6, nv.getChucVu());
			stmt.setString(7, nv.getCaLam());
			stmt.setString(8, nv.getTrangThai());

			if (nv.getHinhAnh() == null || nv.getHinhAnh().isEmpty()) {
				stmt.setNull(9, Types.NVARCHAR);
			} else {
				stmt.setString(9, nv.getHinhAnh());
			}

			stmt.setString(10, nv.getMaNV());
			n = stmt.executeUpdate();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

	// Xóa nhân viên
	public boolean xoaNhanVien(String maNV) {
		int n = 0;
		try {
			con = connectDB.getInstance().getConnection();
			PreparedStatement stmt = con.prepareStatement("DELETE FROM NhanVien WHERE MaNhanVien = ?");
			stmt.setString(1, maNV);
			n = stmt.executeUpdate();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

	// Kiểm tra SDT tồn tại
	public boolean kiemTraSDTTonTai(String sdt) {
		try {
			con = connectDB.getInstance().getConnection();
			String sql = "SELECT 1 FROM NhanVien WHERE SoDienThoai = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, sdt);
			ResultSet rs = stmt.executeQuery();
			boolean exists = rs.next();
			rs.close();
			stmt.close();
			return exists;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

//  Phát sinh mã NV
	public String phatSinhMaNV() {
		String maNV = "NV001";
		try {
			con = connectDB.getInstance().getConnection();
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("select MaNhanVien from NhanVien order by MaNhanVien DESC");
			if (rs.next()) {
				maNV = rs.getString("MaNhanVien");
				int so = Integer.parseInt(maNV.substring(2));
				so++;
				maNV = String.format("NV%03d", so);
			}
			rs.close();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return maNV;
	}

}
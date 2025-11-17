package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import entity.ChiTietHoaDon;
import entity.ChiTietPhieuNhap;
import entity.PhieuNhap;
import entity.SanPham;

public class ChiTietHoaDon_DAO {
	private Connection con;
	private ArrayList<ChiTietHoaDon> dsCTHD;

	public ChiTietHoaDon_DAO() {
		dsCTHD = new ArrayList<ChiTietHoaDon>();
	}

//	Đọc dữ liệu từ bảng ChiTietHoaDon
	public ArrayList<ChiTietHoaDon> docTuBangCTHD() {
		dsCTHD.clear();
		String sql = "Select * from ChiTietHoaDon order by maHD";
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				String maHD = rs.getString("maHD");
				String maSP = rs.getString("maSP");
				int soLuong = rs.getInt("soLuong");
				double donGia = rs.getDouble("donGia");
				double thanhTien = rs.getDouble("thanhTien");

				HoaDon_DAO hd_DAO = new HoaDon_DAO();
				SanPham_DAO sp_DAO = new SanPham_DAO();

				dsCTHD.add(new ChiTietHoaDon(hd_DAO.layHDTheoMa(maHD), sp_DAO.laySanPhamTheoMa(maSP), soLuong, donGia,
						thanhTien));
			}
			rs.close();
			statement.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return dsCTHD;
	}

//	Đọc dữ liệu từ bảng ChiTietHoaDon theo mã hoá đơn
	public ArrayList<ChiTietHoaDon> docCTHDTheoMaHD(String maHD) {
		dsCTHD.clear();
		String sql = "Select * from ChiTietHoaDon where MaHD = ?";
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maHD);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				String maSP = rs.getString("MaSP");
				int soLuong = rs.getInt("SoLuong");
				double donGia = rs.getDouble("DonGia");
				double thanhTien = rs.getDouble("ThanhTien");

				HoaDon_DAO hd_DAO = new HoaDon_DAO();
				SanPham_DAO sp_DAO = new SanPham_DAO();

				dsCTHD.add(new ChiTietHoaDon(hd_DAO.layHDTheoMa(maHD), sp_DAO.laySanPhamTheoMa(maSP), soLuong, donGia,
						thanhTien));
			}
			rs.close();
			stmt.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return dsCTHD;
	}

//	Tạo chi tiết hoá đơn
	public boolean taoChiTietHD(ChiTietHoaDon cthd) {
		PreparedStatement stmt = null;
		int n = 0;
		String sql = "insert into ChiTietHoaDon (MaHD, MaSP, SoLuong, DonGia) values(?,?,?,?)";
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setString(1, cthd.getHoaDon().getMaHD());
			stmt.setString(2, cthd.getSanPham().getMaSP());
			stmt.setInt(3, cthd.getSoLuong());
			stmt.setDouble(4, cthd.getDonGia());
			n = stmt.executeUpdate();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

//	Xoá chi tiết hoá đơn theo mã hoá đơn và mã sản phẩm
	public boolean xoaCTHD(String maHD, String maSP) {
		PreparedStatement stmt = null;
		int n = 0;
		String sql = "delete from ChiTietHoaDon where MaHD = ? and MaSP = ?";
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setString(1, maHD);
			stmt.setString(2, maSP);
			n = stmt.executeUpdate();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

//	Cập nhật số lượng và đơn giá chi tiết hoá đơn
	public boolean capNhatCTHD(ChiTietHoaDon cthd) {
		PreparedStatement stmt = null;
		int n = 0;
		String sql = "update ChiTietHoaDon set SoLuong = ?, DonGia = ? where MaHD = ? and MaSP = ?";
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setInt(1, cthd.getSoLuong());
			stmt.setDouble(2, cthd.getDonGia());
			stmt.setString(3, cthd.getHoaDon().getMaHD());
			stmt.setString(4, cthd.getSanPham().getMaSP());
			n = stmt.executeUpdate();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

//	Tính tổng tiền thành tiền dựa trên mã hoá đơn
	public double tinhTongTienTheoMaHD(String maHD) {
		double tongThanhTien = 0;
		String sql = "select SUM(SoLuong * DonGia) as ThanhTien from ChiTietHoaDon where MaHD = ?";
		PreparedStatement stmt = null;
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setString(1, maHD);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				tongThanhTien = rs.getDouble("ThanhTien");
			}
			stmt.close();
			rs.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return tongThanhTien;
	}

}

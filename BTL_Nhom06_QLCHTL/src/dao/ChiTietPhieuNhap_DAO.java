package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import entity.ChiTietPhieuNhap;
import entity.PhieuNhap;
import entity.SanPham;

public class ChiTietPhieuNhap_DAO {
	private Connection con;
	private ArrayList<ChiTietPhieuNhap> dsCTPN;

	public ChiTietPhieuNhap_DAO() {
		dsCTPN = new ArrayList<ChiTietPhieuNhap>();
	}

	public ArrayList<ChiTietPhieuNhap> docTuBangCTPN() {
		dsCTPN.clear();
		String sql = "select * from ChiTietPhieuNhap";
		Statement statement = null;
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);

			while (rs.next()) {
				String maPN = rs.getString("MaPhieuNhap");
				String maSP = rs.getString("MaSP");
				PhieuNhap_DAO pn_DAO = new PhieuNhap_DAO();
				PhieuNhap phieuNhap = pn_DAO.layPNTheoMa(maPN);
				SanPham_DAO sp_DAO = new SanPham_DAO();
				SanPham sanPham = sp_DAO.laySanPhamTheoMa(maSP);
				int soLuong = rs.getInt("SoLuong");
				double donGia = rs.getDouble("DonGia");
				double thanhTien = rs.getDouble("ThanhTien");

				dsCTPN.add(new ChiTietPhieuNhap(phieuNhap, sanPham, soLuong, donGia, thanhTien));

			}
			statement.close();
			rs.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dsCTPN;
	}

//	Đọc danh sách chi tiết khi biết mã phiếu nhập
	public ArrayList<ChiTietPhieuNhap> docCTPNTheoMaPN(String maPN) {
		dsCTPN.clear();
		String sql = "select * from ChiTietPhieuNhap where MaPhieuNhap = ?";
		PreparedStatement stmt = null;
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setString(1, maPN);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				String maSP = rs.getString("MaSP");
				PhieuNhap_DAO pn_DAO = new PhieuNhap_DAO();
				PhieuNhap phieuNhap = pn_DAO.layPNTheoMa(maPN);
				SanPham_DAO sp_DAO = new SanPham_DAO();
				SanPham sanPham = sp_DAO.laySanPhamTheoMa(maSP);
				int soLuong = rs.getInt("SoLuong");
				double donGia = rs.getDouble("DonGia");
				double thanhTien = rs.getDouble("ThanhTien");
				dsCTPN.add(new ChiTietPhieuNhap(phieuNhap, sanPham, soLuong, donGia, thanhTien));

			}
			stmt.close();
			rs.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dsCTPN;
	}

//	Tạo chi tiết phiếu nhập
	public boolean taoChiTietPN(ChiTietPhieuNhap ctpn) {
		PreparedStatement stmt = null;
		int n = 0;
		String sql = "insert into ChiTietPhieuNhap (MaPhieuNhap, MaSP, SoLuong, DonGia) values(?,?,?,?)";
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setString(1, ctpn.getPhieuNhap().getMaPhieuNhap());
			stmt.setString(2, ctpn.getSanPham().getMaSP());
			stmt.setInt(3, ctpn.getSoLuong());
			stmt.setDouble(4, ctpn.getDonGia());
			n = stmt.executeUpdate();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}
	
//	Tính tổng tiền thành tiền dựa trên mã phiếu nhập
	public double tinhTongTienTheoMaPN(String maPN) {
		double tongThanhTien = 0;
		String sql = "select SUM(ThanhTien) as TongThanhTien from ChiTietPhieuNhap where MaPhieuNhap = ?";
		PreparedStatement stmt = null;
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setString(1, maPN);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				tongThanhTien = rs.getDouble("TongThanhTien");
			}
			stmt.close();
			rs.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return tongThanhTien;
	}
//	Chỉnh sửa số lượng và đơn giá chi tiết phiếu nhập
	public boolean capNhatCTPN(ChiTietPhieuNhap ctpn) {
		
		PreparedStatement stmt = null;
		int n = 0;
		String sql = "update ChiTietPhieuNhap set SoLuong = ?, DonGia = ? where MaPhieuNhap = ? and MaSP = ?";
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setInt(1, ctpn.getSoLuong());
			stmt.setDouble(2, ctpn.getDonGia());
			stmt.setString(3, ctpn.getPhieuNhap().getMaPhieuNhap());
			stmt.setString(4, ctpn.getSanPham().getMaSP());
			n = stmt.executeUpdate();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}
	
//	Xoá chi tiết phiếu nhập theo mã phiếu nhập và mã sản phẩm
	public boolean xoaCTPN(String maPN, String maSP) {
		
		PreparedStatement stmt = null;
		int n = 0;
		String sql = "delete from ChiTietPhieuNhap where MaPhieuNhap = ? and MaSP = ?";
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setString(1, maPN);
			stmt.setString(2, maSP);
			n = stmt.executeUpdate();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

}

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;

import connectDB.connectDB;
import entity.KhachHang;

public class KhachHang_DAO {
	private Connection con = null;
	private ArrayList<KhachHang> dsKH;

	public KhachHang_DAO() {
		dsKH = new ArrayList<KhachHang>();
	}

//	Đọc từ bảng KhachHang
	public ArrayList<KhachHang> docTuBangKhachHang() {
		dsKH.clear();
		String sql = "select * from KhachHang order by MaKH";
		try {
			con = connectDB.getInstance().getConnection();
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				String maKH = rs.getString("MaKH");
				if(maKH.equals("KH000")) {
					continue; 
				}
				String tenKH = rs.getString("TenKH");
				int namSinh = rs.getInt("NamSinh");
				String sdt = rs.getString("Sdt");
				String gioiTinh = rs.getString("GioiTinh");
				String diaChi = rs.getString("DiaChi");
				diaChi = (diaChi == null) ? "" : diaChi;
				int diemTichLuy = rs.getInt("DiemTichLuy");
				dsKH.add(new KhachHang(maKH, tenKH, namSinh, sdt, gioiTinh, diaChi, diemTichLuy));
			}
			rs.close();
			statement.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dsKH;
	}

//	Lấy khách hàng từ số điện thoại
	public KhachHang layKHTheoSDT(String sdt) {
		KhachHang kh = null;
		try {
			con = connectDB.getInstance().getConnection();
			String sql = "select * from KhachHang where Sdt = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, sdt);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				String maKH = rs.getString("MaKH");
				String tenKH = rs.getString("TenKH");
				int namSinh = rs.getInt("NamSinh");
				String gioiTinh = rs.getString("GioiTinh");
				String diaChi = rs.getString("DiaChi");
				diaChi = (diaChi == null) ? "" : diaChi;
				int diemTichLuy = rs.getInt("DiemTichLuy");

				kh = new KhachHang(maKH, tenKH, namSinh, sdt, gioiTinh, diaChi, diemTichLuy);
			}
			rs.close();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return kh;
	}

//	Lấy khách hàng từ mã KH
	public KhachHang layKHTheoMa(String maKH) {
		KhachHang kh = null;
		try {
			con = connectDB.getInstance().getConnection();
			String sql = "select * from KhachHang where MaKH = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maKH);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				String tenKH = rs.getString("TenKH");
				int namSinh = rs.getInt("NamSinh");
				String sdt = rs.getString("Sdt");
				String gioiTinh = rs.getString("GioiTinh");
				String diaChi = rs.getString("DiaChi");
				diaChi = (diaChi == null) ? "" : diaChi;
				int diemTichLuy = rs.getInt("DiemTichLuy");

				kh = new KhachHang(maKH, tenKH, namSinh, sdt, gioiTinh, diaChi, diemTichLuy);
			}
			rs.close();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return kh;
	}

//	Cập nhật thêm điểm tích lũy cho số điện thoại
	public boolean capNhatDiemTichLuy(String sdt, int diemThem) {
		con = connectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		String sql = "update KhachHang set DiemTichLuy = DiemTichLuy + ? where Sdt = ?";
		try {
			stmt = con.prepareStatement(sql);
			stmt.setInt(1, diemThem);
			stmt.setString(2, sdt);
			n = stmt.executeUpdate();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

//	Trừ điểm tích luỹ theo số điện thoại
	public boolean truDiemTichLuy(String sdt, int diemTru) {
		con = connectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		String sql = "update KhachHang set DiemTichLuy = DiemTichLuy - ? where Sdt = ?";
		try {
			stmt = con.prepareStatement(sql);
			stmt.setInt(1, diemTru);
			stmt.setString(2, sdt);
			n = stmt.executeUpdate();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

// Tự động phát sinh mã KH
	public String phatSinhMaKH() {
		String maKHCuoi = "KH001";
		con = connectDB.getInstance().getConnection();
		String sql = "select MaKH from KhachHang order by MaKH desc";
		try {
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			if (rs.next()) {
				maKHCuoi = rs.getString("MaKH");
				int soKH = Integer.parseInt(maKHCuoi.substring(2));
				soKH++;
				maKHCuoi = String.format("KH%03d", soKH);
			}
			rs.close();
			statement.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return maKHCuoi;
	}

//	Thêm khách hàng
	public boolean themKhachHang(KhachHang kh) {
		con = connectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		String sql = "insert into KhachHang(MaKH, TenKH, NamSinh, Sdt, GioiTinh, DiaChi) values(?,?,?,?,?,?)";
		try {
			stmt = con.prepareStatement(sql);
			stmt.setString(1, kh.getMaKH());
			stmt.setString(2, kh.getTenKH());
			if (kh.getNamSinh() != 0) {
				stmt.setInt(3, kh.getNamSinh());
			} else {
				stmt.setNull(3, Types.INTEGER);
			}
			stmt.setString(4, kh.getSdt());
			stmt.setString(5, kh.getGioiTinh());
			stmt.setString(6, kh.getDiaChi());
			n = stmt.executeUpdate();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

	public boolean updateKhachHang(KhachHang kh) {
		String sql = "UPDATE KhachHang SET TenKH = ?, NamSinh = ?, Sdt = ?, GioiTinh = ?, DiaChi = ?, DiemTichLuy = ? WHERE MaKH = ?";
		int n = 0;
		Connection con = connectDB.getInstance().getConnection();

		try (PreparedStatement stmt = con.prepareStatement(sql)) {

			stmt.setString(1, kh.getTenKH());

			if (kh.getNamSinh() == 0) {
				stmt.setNull(2, Types.INTEGER);
			} else {
				stmt.setInt(2, kh.getNamSinh());
			}

			stmt.setString(3, kh.getSdt());
			stmt.setString(4, kh.getGioiTinh());

			if (kh.getDiaChi() == null || kh.getDiaChi().isEmpty()) {
				stmt.setNull(5, Types.NVARCHAR);
			} else {
				stmt.setString(5, kh.getDiaChi());
			}

			stmt.setInt(6, kh.getDiemTichLuy());
			stmt.setString(7, kh.getMaKH());

			n = stmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

	// Xóa khách hàng
	public boolean xoaKhachHang(String maKH) {
		String sql = "DELETE FROM KhachHang WHERE MaKH = ?";
		int n = 0;
		Connection con = connectDB.getInstance().getConnection();

		try (PreparedStatement stmt = con.prepareStatement(sql)) {

			stmt.setString(1, maKH);
			n = stmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

	// Kiểm tra SDT tồn tại
	public boolean kiemTraSDTTonTai(String sdt) {
		String sql = "SELECT 1 FROM KhachHang WHERE Sdt = ?";
		Connection con = connectDB.getInstance().getConnection();

		try (PreparedStatement stmt = con.prepareStatement(sql)) {

			stmt.setString(1, sdt);
			try (ResultSet rs = stmt.executeQuery()) {
				return rs.next();
			}

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
}

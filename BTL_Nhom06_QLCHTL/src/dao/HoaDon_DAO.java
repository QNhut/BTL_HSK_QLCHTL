package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;

import connectDB.connectDB;
import entity.HoaDon;
import entity.LoaiSanPham;
import entity.NhaCungCap;
import entity.NhanVien;
import entity.PhieuNhap;
import entity.SanPham;

public class HoaDon_DAO {
	private Connection con;
	private ArrayList<HoaDon> dsHD;

	public HoaDon_DAO() {
		dsHD = new ArrayList<HoaDon>();
	}

//	Đọc dữ liệu từ bảng HoaDon
	public ArrayList<HoaDon> docTuBangHoaDon() {
		dsHD.clear();
		String sql = "Select * from HoaDon order by MaHD";
		try {
			con = connectDB.getInstance().getConnection();
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				String maHD = rs.getString("MaHD");
				String maNV = rs.getString("MaNV");
				String maKH = rs.getString("MaKH");
				Date ngayLapSQL = rs.getDate("NgayLap");
				double tongTien = rs.getDouble("TongTien");
				String phuongThucThanhToan = rs.getString("PhuongThucThanhToan");

				NhanVien_DAO nv_DAO = new NhanVien_DAO();
				KhachHang_DAO kh_DAO = new KhachHang_DAO();

				dsHD.add(new HoaDon(maHD, nv_DAO.layNVTheoMa(maNV), kh_DAO.layKHTheoMa(maKH), ngayLapSQL.toLocalDate(),
						tongTien, phuongThucThanhToan));
			}
			rs.close();
			statement.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dsHD;
	}

//	Tạo hoá đơn
	public boolean taoHoaDon(HoaDon hd) {
		boolean kq = false;
		try {
			con = connectDB.getInstance().getConnection();
			String sql = "insert into HoaDon (MaHD, NgayLap, TongTien, PhuongThucThanhToan, MaNV, MaKH) "
					+ "values (?, ?, ?, ?, ?, ?)";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, hd.getMaHD());
			stmt.setDate(2, Date.valueOf(hd.getNgayLap()));
			stmt.setDouble(3, hd.getTongTien());
			stmt.setString(4, hd.getPhuongThucThanhToan());
			stmt.setString(5, hd.getNhanVien().getMaNV());
			stmt.setString(6, hd.getKhachHang().getMaKH());

			int n = stmt.executeUpdate();
			if (n > 0) {
				kq = true;
			}
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return kq;
	}

//	Cập nhật hoá đơn
	public boolean capNhatHoaDon(HoaDon hd) {
		boolean kq = false;
		try {
			con = connectDB.getInstance().getConnection();
			String sql = "update HoaDon set NgayLap = ?, TongTien = ?, DiemTichLuy = ?, PhuongThucThanhToan = ?, MaNV = ?, MaKH = ? "
					+ "where MaHD = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setDate(1, Date.valueOf(hd.getNgayLap()));
			stmt.setDouble(2, hd.getTongTien());
			stmt.setInt(3, hd.getTichDiem());
			stmt.setString(4, hd.getPhuongThucThanhToan());
			stmt.setString(5, hd.getNhanVien().getMaNV());
			stmt.setString(6, hd.getKhachHang().getMaKH());
			stmt.setString(7, hd.getMaHD());

			int n = stmt.executeUpdate();
			if (n > 0) {
				kq = true;
			}
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return kq;
	}

//	Tự động phát sinh mã hoá đơn
	public String phatSinhMaHD() {
		String maHD = "HD00001";
		try {
			con = connectDB.getInstance().getConnection();
			String sql = "select MaHD from HoaDon order by MaHD DESC";
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			if (rs.next()) {
				maHD = rs.getString("MaHD");
				int soHDCuoi = Integer.parseInt(maHD.replaceAll("\\D", ""));
				soHDCuoi++;
				maHD = String.format("HD%05d", soHDCuoi);
			}
			rs.close();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return maHD;
	}

//	Lấy hoá đơn theo mã HD
	public HoaDon layHDTheoMa(String maHD) {
		HoaDon hd = null;
		try {
			con = connectDB.getInstance().getConnection();
			String sql = "select * from HoaDon where MaHD = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maHD);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				String maNV = rs.getString("MaNV");
				String maKH = rs.getString("MaKH");
				Date ngayLapSQL = rs.getDate("NgayLap");
				double tongTien = rs.getDouble("TongTien");
				String phuongThucThanhToan = rs.getString("PhuongThucThanhToan");

				NhanVien_DAO nv_DAO = new NhanVien_DAO();
				KhachHang_DAO kh_DAO = new KhachHang_DAO();

				hd = new HoaDon(maHD, nv_DAO.layNVTheoMa(maNV), kh_DAO.layKHTheoMa(maKH), ngayLapSQL.toLocalDate(),
						tongTien, phuongThucThanhToan);
			}
			rs.close();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return hd;
	}

//	Xoá hoá đơn theo mã
	public boolean xoaHoaDon(String maHD) {
		boolean ketQua = false;
		try {
			Connection con = connectDB.getInstance().getConnection();

			String sqlCT = "delete from ChiTietHoaDon where MaHD = ?";
			PreparedStatement psCT = con.prepareStatement(sqlCT);
			psCT.setString(1, maHD);
			psCT.executeUpdate();
			psCT.close();

			String sqlHD = "delete from HoaDon where MaHD = ?";
			PreparedStatement psHD = con.prepareStatement(sqlHD);
			psHD.setString(1, maHD);
			int row = psHD.executeUpdate();
			psHD.close();
			ketQua = (row > 0);
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return ketQua;
	}

//	Lấy hoá đơn từ ngày ngày đến ngày kia
	public ArrayList<HoaDon> layDSHDTheoKhoangNgay(LocalDate fromDate, LocalDate toDate) {
		dsHD.clear();
		String sql = "select * from HoaDon where NgayLap between ? and ?";
		try {
			con = connectDB.getInstance().getConnection();
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setDate(1, Date.valueOf(fromDate));
			stmt.setDate(2, Date.valueOf(toDate));
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				String maHD = rs.getString("MaHD");
				String maNV = rs.getString("MaNV");
				String maKH = rs.getString("MaKH");
				Date ngayLapSQL = rs.getDate("NgayLap");
				double tongTien = rs.getDouble("TongTien");
				String phuongThucThanhToan = rs.getString("PhuongThucThanhToan");

				NhanVien_DAO nv_DAO = new NhanVien_DAO();
				KhachHang_DAO kh_DAO = new KhachHang_DAO();

				dsHD.add(new HoaDon(maHD, nv_DAO.layNVTheoMa(maNV), kh_DAO.layKHTheoMa(maKH), ngayLapSQL.toLocalDate(),
						tongTien, phuongThucThanhToan));
			}
			rs.close();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dsHD;
	}

}

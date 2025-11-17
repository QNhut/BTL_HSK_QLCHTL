package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;

import entity.NhaCungCap;
import entity.NhanVien;
import entity.PhieuNhap;

public class PhieuNhap_DAO {
	private Connection con;
	private ArrayList<PhieuNhap> dsPhieuNhap;

	public PhieuNhap_DAO() {
		dsPhieuNhap = new ArrayList<PhieuNhap>();
	}

	public ArrayList<PhieuNhap> docTuBangPhieuNhap() {
		dsPhieuNhap.clear();
		Statement statement = null;
		String sql = "select * from PhieuNhap";
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);

			while (rs.next()) {
				String maPN = rs.getString("MaPhieuNhap");
				LocalDate ngayNhap = rs.getDate("NgayNhap").toLocalDate();
				String maNCC = rs.getString("MaNCC");
				NhaCungCap_DAO ncc_DAO = new NhaCungCap_DAO();
				NhaCungCap nhaCungCap = ncc_DAO.layNCCTheoMa(maNCC);
				String maNV = rs.getString("MaNhanVien");
				NhanVien_DAO nv_DAO = new NhanVien_DAO();
				NhanVien nhanVien = nv_DAO.layNVTheoMa(maNV);
				String ghiChu = rs.getString("GhiChu");
				ghiChu = (ghiChu == null) ? "" : ghiChu;

				dsPhieuNhap.add(new PhieuNhap(maPN, ngayNhap, nhaCungCap, nhanVien, ghiChu));
			}
			rs.close();
			statement.close();

		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return dsPhieuNhap;
	}

//	Tự phát sinh mã phiếu nhập
	public String taoMaPhieuNhap() {
		String maPN = "PN001";
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("select MaPhieuNhap from PhieuNhap order by MaPhieuNhap DESC");
			if (rs.next()) {
				maPN = rs.getString("MaPhieuNhap");
				int soPN = Integer.parseInt(maPN.replaceAll("\\D", ""));
				soPN++;
				maPN = String.format("PN%03d", soPN);
			}
			rs.close();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return maPN;
	}

//	Lấy phiếu nhập khi biết mã
	public PhieuNhap layPNTheoMa(String maPN) {
		PhieuNhap pn = null;
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			String sql = "select * from PhieuNhap where MaPhieuNhap = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maPN);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				LocalDate ngayNhap = rs.getDate("NgayNhap").toLocalDate();
				String maNCC = rs.getString("MaNCC");
				NhaCungCap_DAO ncc_DAO = new NhaCungCap_DAO();
				NhaCungCap nhaCungCap = ncc_DAO.layNCCTheoMa(maNCC);
				String maNV = rs.getString("MaNhanVien");
				NhanVien_DAO nv_DAO = new NhanVien_DAO();
				NhanVien nhanVien = nv_DAO.layNVTheoMa(maNV);
				String ghiChu = rs.getString("GhiChu");
				ghiChu = (ghiChu == null) ? "" : ghiChu;

				pn = new PhieuNhap(maPN, ngayNhap, nhaCungCap, nhanVien, ghiChu);
			}
			rs.close();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return pn;
	}

//	Tạo phiếu nhập
	public boolean taoPhieuNhap(PhieuNhap pn) {
		PreparedStatement stmt = null;
		int n = 0;
		String sql = "insert into PhieuNhap values(?,?,?,?,?)";
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setString(1, pn.getMaPhieuNhap());
			stmt.setDate(2, Date.valueOf(pn.getNgayNhap()));
			stmt.setString(3, pn.getNhaCungCap().getMaNCC());
			stmt.setString(4, pn.getNhanVien().getMaNV());

			if (pn.getGhiChu() == null || pn.getGhiChu().isEmpty()) {
				stmt.setNull(5, Types.NVARCHAR);
			} else {
				stmt.setString(5, pn.getGhiChu());
			}
			n = stmt.executeUpdate();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

//	Cập nhật phiếu nhập
	public boolean capNhatPhieuNhap(PhieuNhap pn) {
		PreparedStatement stmt = null;
		int n = 0;
		String sql = "update PhieuNhap set NgayNhap = ?, MaNCC = ?, MaNhanVien = ?, GhiChu = ? where MaPhieuNhap = ?";
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setDate(1, Date.valueOf(pn.getNgayNhap()));
			stmt.setString(2, pn.getNhaCungCap().getMaNCC());
			stmt.setString(3, pn.getNhanVien().getMaNV());

			if (pn.getGhiChu() == null || pn.getGhiChu().isEmpty()) {
				stmt.setNull(4, Types.NVARCHAR);
			} else {
				stmt.setString(4, pn.getGhiChu());
			}
			stmt.setString(5, pn.getMaPhieuNhap());
			n = stmt.executeUpdate();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

//  Lấy danh sách phiếu nhập từ ngày này đến ngày kia
	public ArrayList<PhieuNhap> layDSPNTheoKhoangNgay(LocalDate fromDate, LocalDate toDate) {
		dsPhieuNhap.clear();
		String sql = "select * from PhieuNhap where NgayNhap between ? and ?";
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setDate(1, Date.valueOf(fromDate));
			stmt.setDate(2, Date.valueOf(toDate));
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				String maPN = rs.getString("MaPhieuNhap");
				LocalDate ngayNhap = rs.getDate("NgayNhap").toLocalDate();
				String maNCC = rs.getString("MaNCC");
				NhaCungCap_DAO ncc_DAO = new NhaCungCap_DAO();
				NhaCungCap nhaCungCap = ncc_DAO.layNCCTheoMa(maNCC);
				String maNV = rs.getString("MaNhanVien");
				NhanVien_DAO nv_DAO = new NhanVien_DAO();
				NhanVien nhanVien = nv_DAO.layNVTheoMa(maNV);
				String ghiChu = rs.getString("GhiChu");
				ghiChu = (ghiChu == null) ? "" : ghiChu;

				dsPhieuNhap.add(new PhieuNhap(maPN, ngayNhap, nhaCungCap, nhanVien, ghiChu));
			}
			rs.close();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dsPhieuNhap;
	}

//	Xoá phiếu nhập
	public boolean xoaPhieuNhap(String maPN) {
		PreparedStatement stmt = null;
		int n = 0;
		String sql = "delete from PhieuNhap where MaPhieuNhap = ?";
		try {
			con = connectDB.connectDB.getInstance().getConnection();
			stmt = con.prepareStatement(sql);
			stmt.setString(1, maPN);
			n = stmt.executeUpdate();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}
}

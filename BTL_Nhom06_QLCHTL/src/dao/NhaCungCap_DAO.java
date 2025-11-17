package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;

import connectDB.connectDB;
import entity.NhaCungCap;

public class NhaCungCap_DAO {
	private Connection con = null;
	private ArrayList<NhaCungCap> dsNCC;

	public NhaCungCap_DAO() {
		dsNCC = new ArrayList<NhaCungCap>();
	}

	public ArrayList<NhaCungCap> docTuBangNCC() {
		dsNCC.clear();
		String sql = "select * from NhaCungCap order by MaNCC";
		try {
			con = connectDB.getInstance().getConnection();
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				String maNCC = rs.getString("MaNCC");
				String tenNCC = rs.getString("TenNCC");
				String diaChi = rs.getString("DiaChi");
				String sDT = rs.getString("SoDienThoai");
				String email = rs.getString("Email");
				diaChi = (diaChi == null) ? "" : diaChi;
				sDT = (sDT == null) ? "" : sDT;
				email = (email == null) ? "" : email;
				dsNCC.add(new NhaCungCap(maNCC, tenNCC, diaChi, sDT, email));
			}

		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return dsNCC;
	}

//	Thêm nhà cung cấp
	public boolean themNCC(NhaCungCap ncc) {
		con = connectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		String sql = "insert into NhaCungCap values(?,?,?,?,?)";
		try {
			stmt = con.prepareStatement(sql);
			stmt.setString(1, ncc.getMaNCC());
			stmt.setString(2, ncc.getTenNCC());
			if (ncc.getDiaChi() == null || ncc.getDiaChi().isEmpty()) {
				stmt.setNull(3, Types.NVARCHAR);
			} else {
				stmt.setString(3, ncc.getDiaChi());
			}
			if (ncc.getsDT() == null || ncc.getsDT().isEmpty()) {
				stmt.setNull(4, Types.NVARCHAR);
			} else {
				stmt.setString(4, ncc.getsDT());
			}

			if (ncc.getEmail() == null || ncc.getEmail().isEmpty()) {
				stmt.setNull(5, Types.NVARCHAR);
			} else {
				stmt.setString(5, ncc.getEmail());
			}
			n = stmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

//	Cập nhật nhà cung cấp
	public boolean updateNCC(NhaCungCap ncc) {
		con = connectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		String sql = "update NhaCungCap set TenNCC = ?, DiaChi = ?, SoDienThoai = ?, Email = ? where MaNCC = ?";
		try {
			stmt = con.prepareStatement(sql);
			stmt.setString(1, ncc.getTenNCC());
			if (ncc.getDiaChi() == null || ncc.getDiaChi().isEmpty()) {
				stmt.setNull(2, Types.NVARCHAR);
			} else {
				stmt.setString(2, ncc.getDiaChi());
			}

			if (ncc.getsDT() == null || ncc.getsDT().isEmpty()) {
				stmt.setNull(3, Types.NVARCHAR);
			} else {
				stmt.setString(3, ncc.getsDT());
			}

			if (ncc.getEmail() == null || ncc.getEmail().isEmpty()) {
				stmt.setNull(4, Types.NVARCHAR);
			} else {
				stmt.setString(4, ncc.getEmail());
			}

			stmt.setString(5, ncc.getMaNCC());
			n = stmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

//	Xoá nhà cung cấp
	public boolean xoaNCC(String maNCC) {
		con = connectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		String sql = "delete from NhaCungCap where MaNCC = ?";
		try {
			stmt = con.prepareStatement(sql);
			stmt.setString(1, maNCC);
			n = stmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

//	Tự động phát sinh mã
	public String phatSinhMaNCC() {
		con = connectDB.getInstance().getConnection();
		String sql = "select MaNCC from NhaCungCap order by MaNCC DESC";
		String maNCC = "NCC001";
		Statement statement = null;
		try {
			statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			if (rs.next()) {
				maNCC = rs.getString("MaNCC");
				int soNCC = Integer.parseInt(maNCC.replaceAll("\\D", ""));
				soNCC++;
				maNCC = String.format("NCC%03d", soNCC);
			}
		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return maNCC;
	}

// Kiểm tra mã nhà cung cấp đã tồn tại
	public boolean kiemTraMaNCC(String maNCC) {
		con = connectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		String sql = "select MaNCC from NhaCungCap where MaNCC = ?";
		try {
			stmt = con.prepareStatement(sql);
			stmt.setString(1, maNCC);
			rs = stmt.executeQuery();
			if (rs.next()) {
				return true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

//	Lấy tên nhà cung cấp dựa trên mã
	public String layTenNCC(String maNCC) {
		String tenNCC = "";
		String sql = "select TenNCC from NhaCungCap where MaNCC = ?";
		try {
			con = connectDB.getInstance().getConnection();
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maNCC);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				tenNCC = rs.getString("TenNCC");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return tenNCC;
	}

// Lấy nhà cung cấp dự trên mã
	public NhaCungCap layNCCTheoMa(String maNCC) {
		NhaCungCap ncc = null;
		String sql = "select * from NhaCungCap where MaNCC = ?";
		try {
			con = connectDB.getInstance().getConnection();
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maNCC);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				String tenNCC = rs.getString("TenNCC");
				String diaChi = rs.getString("DiaChi");
				String sDT = rs.getString("SoDienThoai");
				String email = rs.getString("Email");
				diaChi = (diaChi == null) ? "" : diaChi;
				sDT = (sDT == null) ? "" : sDT;
				email = (email == null) ? "" : email;
				ncc = new NhaCungCap(maNCC, tenNCC, diaChi, sDT, email);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return ncc;
	}
}

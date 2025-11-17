package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;

import connectDB.connectDB;
import entity.LoaiSanPham;
import entity.NhaCungCap;
import entity.SanPham;

public class SanPham_DAO {
	private Connection con;
	private ArrayList<SanPham> dsSanPham;

	public SanPham_DAO() {
		dsSanPham = new ArrayList<SanPham>();
	}

//	Đọc dữ liệu từ bảng SanPham
	public ArrayList<SanPham> docTuBangSanPham() {
		// TODO Auto-generated method stub
		dsSanPham.clear();
		Statement statement = null;
		String sql = "Select * from SanPham";
		try {
			con = connectDB.getInstance().getConnection();
			statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);

			while (rs.next()) {
				String maSP = rs.getString("MaSP");
				String tenSP = rs.getString("TenSP");
				String maNhaCC = rs.getString("MaNCC");
				String maLoaiSP = rs.getString("MaLoaiSP");
				NhaCungCap_DAO ncc_DAO = new NhaCungCap_DAO();
				LoaiSanPham_DAO loaiSP_DAO = new LoaiSanPham_DAO();
				double giaBan = rs.getDouble("GiaBan");
				int soLuongTon = rs.getInt("SoLuong");
				String donViTinh = rs.getString("DonViTinh");
				String hanSuDung = rs.getString("HanSuDung");
				String hinhAnh = rs.getString("HinhAnh");
				soLuongTon = (soLuongTon == 0) ? 0 : soLuongTon;
				hanSuDung = (hanSuDung == null) ? "" : hanSuDung;
				hinhAnh = (hinhAnh == null) ? "" : hinhAnh;
				dsSanPham.add(new SanPham(maSP, tenSP, new NhaCungCap(maNhaCC, ncc_DAO.layTenNCC(maNhaCC)),
						new LoaiSanPham(maLoaiSP, loaiSP_DAO.layTenLoaiSP(maLoaiSP)), giaBan, soLuongTon, donViTinh,
						hanSuDung, hinhAnh));
			}
			rs.close();
			statement.close();
		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return dsSanPham;
	}

//	Lấy hình ảnh khi biết mã
	public String layHinhAnh(String maSP) {
		String hinhAnh = "";
		String sql = "select HinhAnh from SanPham where MaSP = ?";
		try {
			con = connectDB.getInstance().getConnection();
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maSP);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				hinhAnh = rs.getString("HinhAnh");
			}
			rs.close();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return hinhAnh;
	}

//	Lấy tên sản phẩm khi biết mã
	public SanPham laySanPhamTheoMa(String maSP) {
		SanPham sp = null;
		String sql = "select * from SanPham where MaSP = ?";
		try {
			con = connectDB.getInstance().getConnection();
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maSP);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				String tenSP = rs.getString("TenSP");
				String maNhaCC = rs.getString("MaNCC");
				String maLoaiSP = rs.getString("MaLoaiSP");
				NhaCungCap_DAO ncc_DAO = new NhaCungCap_DAO();
				LoaiSanPham_DAO loaiSP_DAO = new LoaiSanPham_DAO();
				double giaBan = rs.getDouble("GiaBan");
				int soLuongTon = rs.getInt("SoLuong");
				String donViTinh = rs.getString("DonViTinh");
				String hanSuDung = rs.getString("HanSuDung");
				String hinhAnh = rs.getString("HinhAnh");
				soLuongTon = (soLuongTon == 0) ? 0 : soLuongTon;
				hanSuDung = (hanSuDung == null) ? "" : hanSuDung;
				hinhAnh = (hinhAnh == null) ? "" : hinhAnh;
				sp = new SanPham(maSP, tenSP, new NhaCungCap(maNhaCC, ncc_DAO.layTenNCC(maNhaCC)),
						new LoaiSanPham(maLoaiSP, loaiSP_DAO.layTenLoaiSP(maLoaiSP)), giaBan, soLuongTon, donViTinh,
						hanSuDung, hinhAnh);
			}
			rs.close();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return sp;
	}

//	Thêm sản phẩm 
	public boolean themSanPham(SanPham sp) {
		// TODO Auto-generated method stub
		int n = 0;
		String sql = "insert into SanPham values(?,?,?,?,?,?,?,?,?)";
		con = connectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		try {
			stmt = con.prepareStatement(sql);
			stmt.setString(1, sp.getMaSP());
			stmt.setString(2, sp.getTenSP());
			stmt.setString(3, sp.getNhaCungCap().getMaNCC());
			stmt.setString(4, sp.getLoaiSanPham().getMaLoaiSP());
			stmt.setDouble(5, sp.getGiaBan());
			stmt.setInt(6, sp.getSoLuongTon());
			stmt.setString(7, sp.getDonViTinh());

			if (sp.getHanSuDung() == null || sp.getHanSuDung().isEmpty()) {
				stmt.setNull(8, Types.NVARCHAR);
			} else {
				stmt.setString(8, sp.getHanSuDung());
			}

			if (sp.getHinhAnh() == null || sp.getHinhAnh().isEmpty()) {
				stmt.setNull(9, Types.NVARCHAR);
			} else {
				stmt.setString(9, sp.getHinhAnh());
			}

			n = stmt.executeUpdate();
			stmt.close();
		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return n > 0;
	}

//	Cập nhật sản phẩm
	public boolean updateSanPham(SanPham sp) {
		// TODO Auto-generated method stub
		int n = 0;
		String sql = "update SanPham set TenSP = ?, MaNCC = ?, MaLoaiSP = ?, GiaBan = ?, SoLuong = ?, DonViTinh = ?, HanSuDung = ?, HinhAnh = ? where MaSP = ?";
		con = connectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		try {
			stmt = con.prepareStatement(sql);
			stmt.setString(1, sp.getTenSP());
			stmt.setString(2, sp.getNhaCungCap().getMaNCC());
			stmt.setString(3, sp.getLoaiSanPham().getMaLoaiSP());
			stmt.setDouble(4, sp.getGiaBan());
			stmt.setInt(5, sp.getSoLuongTon());
			stmt.setString(6, sp.getDonViTinh());
			if (sp.getHanSuDung() == null || sp.getHanSuDung().isEmpty()) {
				stmt.setNull(7, Types.NVARCHAR);
			} else {
				stmt.setString(7, sp.getHanSuDung());
			}
			if (sp.getHinhAnh() == null || sp.getHinhAnh().isEmpty()) {
				stmt.setNull(8, Types.NVARCHAR);
			} else {
				stmt.setString(8, sp.getHinhAnh());
			}
			stmt.setString(9, sp.getMaSP());
			n = stmt.executeUpdate();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

//	Xóa sản phẩm
	public boolean xoaSanPham(String maSP) {
		// TODO Auto-generated method stub
		int n = 0;
		String sql = "delete from SanPham where MaSP = ?";
		con = connectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		try {
			stmt = con.prepareStatement(sql);
			stmt.setString(1, maSP);
			n = stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

//	Tự phát sinh mã sản phẩm
	public String phatSinhMaSP() {
		con = connectDB.getInstance().getConnection();
		String sql = "select MaSP from SanPham order by MaSP DESC";
		String maSP = "SP001";
		Statement statement = null;
		try {
			statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			if (rs.next()) {
				maSP = rs.getString("MaSP");
				int soSPCuoi = Integer.parseInt(maSP.replaceAll("\\D", ""));
				soSPCuoi++;
				maSP = String.format("SP%03d", soSPCuoi);
			}
			rs.close();
			statement.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return maSP;
	}

//	Kiểm tra mã sản phẩm đã tồn tại
	public boolean kiemTraMaSP(String maSP) {
		con = connectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		String sql = "select MaSP from SanPham where MaSP = ?";
		try {
			stmt = con.prepareStatement(sql);
			stmt.setString(1, maSP);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				rs.close();
				stmt.close();
				return true;
			}
			rs.close();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

//	Lấy danh sách sản phẩm dựa trên mã loại sản phẩm
	public ArrayList<SanPham> layDanhSachSanPhamTheoLoai(String maLoaiSP) {
		dsSanPham.clear();
		String sql = "select * from SanPham where MaLoaiSP = ?";
		try {
			con = connectDB.getInstance().getConnection();
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maLoaiSP);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				String maSP = rs.getString("MaSP");
				String tenSP = rs.getString("TenSP");
				String maNhaCC = rs.getString("MaNCC");
				NhaCungCap_DAO ncc_DAO = new NhaCungCap_DAO();
				LoaiSanPham_DAO loaiSP_DAO = new LoaiSanPham_DAO();
				double giaBan = rs.getDouble("GiaBan");
				int soLuongTon = rs.getInt("SoLuong");
				String donViTinh = rs.getString("DonViTinh");
				String hanSuDung = rs.getString("HanSuDung");
				String hinhAnh = rs.getString("HinhAnh");
				soLuongTon = (soLuongTon == 0) ? 0 : soLuongTon;
				hanSuDung = (hanSuDung == null) ? "" : hanSuDung;
				hinhAnh = (hinhAnh == null) ? "" : hinhAnh;
				dsSanPham.add(new SanPham(maSP, tenSP, new NhaCungCap(maNhaCC, ncc_DAO.layTenNCC(maNhaCC)),
						new LoaiSanPham(maLoaiSP, loaiSP_DAO.layTenLoaiSP(maLoaiSP)), giaBan, soLuongTon, donViTinh,
						hanSuDung, hinhAnh));
			}
			rs.close();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();

		}
		return dsSanPham;
	}

//	Lấy sản phẩm dựa trên mã nhà cung cấp
	public ArrayList<SanPham> layDanhSachSanPhamTheoNCC(String maNCC) {
		dsSanPham.clear();
		String sql = "select * from SanPham where MaNCC = ?";
		try {
			con = connectDB.getInstance().getConnection();
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maNCC);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				String maSP = rs.getString("MaSP");
				String tenSP = rs.getString("TenSP");
				String maLoaiSP = rs.getString("MaLoaiSP");
				NhaCungCap_DAO ncc_DAO = new NhaCungCap_DAO();
				LoaiSanPham_DAO loaiSP_DAO = new LoaiSanPham_DAO();
				double giaBan = rs.getDouble("GiaBan");
				int soLuongTon = rs.getInt("SoLuong");
				String donViTinh = rs.getString("DonViTinh");
				String hanSuDung = rs.getString("HanSuDung");
				String hinhAnh = rs.getString("HinhAnh");
				soLuongTon = (soLuongTon == 0) ? 0 : soLuongTon;
				hanSuDung = (hanSuDung == null) ? "" : hanSuDung;
				hinhAnh = (hinhAnh == null) ? "" : hinhAnh;
				dsSanPham.add(new SanPham(maSP, tenSP, new NhaCungCap(maNCC, ncc_DAO.layTenNCC(maNCC)),
						new LoaiSanPham(maLoaiSP, loaiSP_DAO.layTenLoaiSP(maLoaiSP)), giaBan, soLuongTon, donViTinh,
						hanSuDung, hinhAnh));
			}
			rs.close();
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();

		}
		return dsSanPham;
	}
	


}

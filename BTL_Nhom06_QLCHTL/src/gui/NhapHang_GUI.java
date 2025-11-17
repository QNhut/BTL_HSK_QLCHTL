package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import common.UIStyle;
import dao.ChiTietPhieuNhap_DAO;
import dao.LoaiSanPham_DAO;
import dao.NhaCungCap_DAO;
import dao.PhieuNhap_DAO;
import dao.SanPham_DAO;
import entity.ChiTietPhieuNhap;
import entity.LoaiSanPham;
import entity.NhaCungCap;
import entity.NhanVien;
import entity.PhieuNhap;
import entity.SanPham;
import entity.TaiKhoan;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class NhapHang_GUI extends JPanel implements ActionListener, MouseListener {

//	Phần Main chính
	private JLabel lblTitle;
	private JPanel pMainLeft, pMainRight;

//	Phần phiếu nhập
	private JPanel pTitlePN, pHeaderPN, pMainPN, pButtonSout;
	private JPanel pTitleTPN, pThongTinPN, pMaNgayHD, pNhanVien, pTongTienSP, pButtonsCTSP, pThongBaoLoi;
	private JButton btnThemSP, btnSuaSP, btnLamMoiSP, btnXoaSP, btnTaoPN, btnLamMoiPN, btnLuuPN;
	private JLabel lblTitleHD, lblMaPN, lblNgayLapPN, lblNhanVien, lblNhaCungCap, lblTongTien, lblMaSPNhap, lblGhichuSP,
			lblSoLuongNhap, lblDonGiaNhap, lblTrangThaiSP, lblThongBaoLoi;
	private JTextField txtMaSPNhap, txtSoLuongNhap, txtDonGiaNhap, txtNgayLapPN, txtMaPN, txtGhiChuSP, txtTongTien;
	private Box bMaSPNhap, bDonGiaNhap, bGhiChuSP, bNhaCungCap, bTongTienSP;
	private JComboBox<String> cboNhaCungCap;
	private String[] trangThai = { "-- Tất cả trạng thái --", "Còn hàng", "Hết hàng", "Sắp hết hàng" };

	private String[] columnsPhieuNhap = { "Mã SP", "Tên SP", "Số lượng", "Đơn giá", "Thành tiền" };
	private JTable tablePhieuNhap;
	private DefaultTableModel tableModelPhieuNhap;
	private TableRowSorter<DefaultTableModel> sortedPN;
	private JScrollPane slpTablePN;

//	Phần sản phẩm
	private JPanel pHeaderSP, pMainSP, pBottomSP;
	private JPanel pTimKiemSP, pTimLoaiSP, pTable, pKhoanTrang, pButtonChuyenSP;
	private JLabel lblSoLuongSP, lblTimMaSP, lblTimTenSP, lblTimLoaiSP, lblChiSoSP;
	private JComboBox<String> cboLoaiSP, cboTrangThaiSP;
	private JTextField txtSoLuongSP, txtTimMaSP, txtTimTenSP, txtTiemLoaiSP;
	private JButton btnLamMoiTim;
	private Box bTimMaTenSP, bTimLoaiTrangThaiSP;

	private String[] columnsSanPhan = { "Mã sản phẩm", "Tên sản phẩm", "Loại sản phẩm", "Nhà cung cấp", "Số lượng tồn",
			"Đơn vị", "Trang thái" };
	private JTable tableSanPham;
	private DefaultTableModel tableModelSanPham;
	private TableRowSorter<DefaultTableModel> sortedSanPham;
	private JScrollPane slpTableSP;

//	Phần danh sách phiếu nhập hàng
	private String[] columnsDanhSachPN = { "Mã phiếu nhập", "Ngày lập", "Nhân viên", "Nhà cung cấp", "Tổng tiền",
			"Ghi chú" };
	private JTable tableDanhSachPN;
	private DefaultTableModel tableModelDanhSachPN;
	private TableRowSorter<DefaultTableModel> sortedDanhSachPN;
	private JScrollPane slpTableDanhSachPN;
	private JPanel pDanhSachPN, pThongTinDSPN;
	private JLabel lblDanhSachPN, lblTuNgay, lblDenNgay;
	private JTextField txtLocTuNgay, txtDenNgay;
	private JButton btnLocNgay;
	private DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

//	Lấy thông tin 
	private NhanVien nhanVienDangNhap;
	private NhaCungCap_DAO nccDAO = new NhaCungCap_DAO();
	private SanPham_DAO spDAO = new SanPham_DAO();
	private LoaiSanPham_DAO loaiSPDAO = new LoaiSanPham_DAO();
	private PhieuNhap_DAO pnDAO = new PhieuNhap_DAO();
	private ChiTietPhieuNhap_DAO ctpnDAO = new ChiTietPhieuNhap_DAO();
	private ArrayList<NhaCungCap> dsNCC;
	private ArrayList<LoaiSanPham> dsLoaiSP;
	private ArrayList<SanPham> dsSP;
	private ArrayList<ChiTietPhieuNhap> dsCTPN;
	private ArrayList<PhieuNhap> dsPN;

//	Logic
	private boolean lanDauThemSP = true;
	private boolean chinhSuaChiTietPN = true;

	public NhapHang_GUI(TaiKhoan tk) {
		this.nhanVienDangNhap = tk.getNhanVien();
		setLayout(new BorderLayout());
		add(pTitlePN = new JPanel(), BorderLayout.NORTH);
//		pTitleTHD.setBorder(BorderFactory.createEmptyBorder(0,0,10,0));
		pTitlePN.add(lblTitle = new JLabel("Nhập hàng hoá", JLabel.CENTER));
		lblTitle.setFont(UIStyle.FONT_TITLE_CHUNG);
		lblTitle.setForeground(UIStyle.COLOR_TITLE_CHUNG);
//		Phần Main trái: nhập hoá đơn
		add(pMainLeft = new JPanel(new BorderLayout()), BorderLayout.WEST);
		pMainLeft.setPreferredSize(new Dimension(530, 0));
		pMainLeft.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

//		Phần nhập hoá đơn
		pMainLeft.add(pMainPN = new JPanel(new BorderLayout()), BorderLayout.CENTER);
		pMainPN.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0),
				BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY, 1))));

		pMainPN.add(pTitleTPN = new JPanel(), BorderLayout.NORTH);
		pTitleTPN.setBorder(BorderFactory.createEmptyBorder(10, 2, 10, 2));
		pTitleTPN.add(lblTitleHD = new JLabel("PHIẾU NHẬP HÀNG", JLabel.CENTER));
		lblTitleHD.setFont(UIStyle.FONT_TITLE_VUA);

//		Phần nội dung hoá đơn:
		pMainPN.add(pThongTinPN = new JPanel(), BorderLayout.CENTER);
		pThongTinPN.setLayout(new BoxLayout(pThongTinPN, BoxLayout.Y_AXIS));

//		Phần ngày lập hoá đơn và mã hoá đơn
		pThongTinPN.add(pMaNgayHD = new JPanel(new FlowLayout(FlowLayout.LEFT)));
		pMaNgayHD.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
		pMaNgayHD.add(lblMaPN = new JLabel("Mã phiếu nhập: "));
		pMaNgayHD.add(txtMaPN = new JTextField(8));
		pMaNgayHD.add(Box.createHorizontalStrut(7));
		pMaNgayHD.add(lblNgayLapPN = new JLabel("Ngày lập:"));
		pMaNgayHD.add(txtNgayLapPN = new JTextField(10));

		lblMaPN.setFont(UIStyle.FONT_CHU);
		lblNgayLapPN.setFont(UIStyle.FONT_CHU);
		txtNgayLapPN.setFont(UIStyle.FONT_CHU);
		txtMaPN.setFont(UIStyle.FONT_CHU);
		lblMaPN.setPreferredSize(new Dimension(120, 28));
		lblNgayLapPN.setPreferredSize(new Dimension(80, 28));

		pThongTinPN.add(pNhanVien = new JPanel(new FlowLayout(FlowLayout.LEFT)));
		pNhanVien.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
		pNhanVien.add(lblNhanVien = new JLabel("Nhân viên:         "));
		lblNhanVien.setFont(UIStyle.FONT_CHU);
		lblNhanVien.setPreferredSize(UIStyle.KICHTHUOC_LABLEHD);

		pThongTinPN.add(bNhaCungCap = new Box(BoxLayout.X_AXIS));
		bNhaCungCap.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
		bNhaCungCap.add(lblNhaCungCap = new JLabel(" Nhà cung cấp: "));
		bNhaCungCap.add(cboNhaCungCap = new JComboBox<String>());
		bNhaCungCap.add(Box.createHorizontalStrut(140));
		pThongTinPN.add(Box.createVerticalStrut(10));

		cboNhaCungCap.setFont(UIStyle.FONT_CHU);
		cboNhaCungCap.setPreferredSize(new Dimension(250, 28));
		lblNhaCungCap.setFont(UIStyle.FONT_CHU);
		lblNhaCungCap.setPreferredSize(new Dimension(150, 28));

		pThongTinPN.add(bGhiChuSP = new Box(BoxLayout.X_AXIS));
		bGhiChuSP.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
		bGhiChuSP.add(lblGhichuSP = new JLabel(" Ghi chú: "));
		bGhiChuSP.add(txtGhiChuSP = new JTextField(15));
		lblGhichuSP.setFont(UIStyle.FONT_CHU);
		lblGhichuSP.setPreferredSize(new Dimension(130, 28));
		txtGhiChuSP.setFont(UIStyle.FONT_CHU);
		txtGhiChuSP.setEditable(false);
		pThongTinPN.add(Box.createVerticalStrut(10));

		tableModelPhieuNhap = new DefaultTableModel(columnsPhieuNhap, 0) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		tablePhieuNhap = new JTable(tableModelPhieuNhap);
		tablePhieuNhap.setRowHeight(30);

		sortedPN = new TableRowSorter<>(tableModelPhieuNhap);
		tablePhieuNhap.setRowSorter(sortedPN);

//      Giới hạn dòng
		int visibleRows = 9;
		tablePhieuNhap
				.setPreferredScrollableViewportSize(new Dimension(470, tablePhieuNhap.getRowHeight() * visibleRows));
//		 JScrollPane
		slpTablePN = new JScrollPane(tablePhieuNhap);
		slpTablePN.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
		pThongTinPN.add(slpTablePN);

		pThongTinPN.add(Box.createVerticalStrut(10));
		pThongTinPN.add(bTongTienSP = new Box(BoxLayout.X_AXIS));
		bTongTienSP.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
		bTongTienSP.add(lblTongTien = new JLabel(" Tổng tiền: "));
		bTongTienSP.add(txtTongTien = new JTextField(14));
		pThongTinPN.add(Box.createVerticalStrut(10));

		txtTongTien.setEditable(false);
		txtTongTien.setText("0");
		txtTongTien.setFont(UIStyle.FONT_CHU);
		lblTongTien.setFont(UIStyle.FONT_CHU);
		lblTongTien.setPreferredSize(UIStyle.KICHTHUOC_LABLE);

		pThongTinPN.add(bMaSPNhap = new Box(BoxLayout.X_AXIS));
		bMaSPNhap.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
		bMaSPNhap.add(lblMaSPNhap = new JLabel(" Mã sản phẩm: "));
		bMaSPNhap.add(txtMaSPNhap = new JTextField(7));
		bMaSPNhap.add(Box.createHorizontalStrut(10));
		bMaSPNhap.add(lblSoLuongNhap = new JLabel(" Số lượng nhập: "));
		bMaSPNhap.add(txtSoLuongNhap = new JTextField(7));
		pThongTinPN.add(Box.createVerticalStrut(10));

		lblMaSPNhap.setFont(UIStyle.FONT_CHU);
		lblMaSPNhap.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		txtMaSPNhap.setFont(UIStyle.FONT_CHU);
		txtMaSPNhap.setEditable(false);
		lblSoLuongNhap.setFont(UIStyle.FONT_CHU);
		lblSoLuongNhap.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		txtSoLuongNhap.setFont(UIStyle.FONT_CHU);

		pThongTinPN.add(bDonGiaNhap = new Box(BoxLayout.X_AXIS));
		bDonGiaNhap.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
		bDonGiaNhap.add(lblDonGiaNhap = new JLabel(" Đơn giá nhập: "));
		bDonGiaNhap.add(txtDonGiaNhap = new JTextField(14));
		pThongTinPN.add(Box.createVerticalStrut(10));
		lblDonGiaNhap.setFont(UIStyle.FONT_CHU);
		lblDonGiaNhap.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		txtDonGiaNhap.setFont(UIStyle.FONT_CHU);
		pThongTinPN.add(Box.createVerticalStrut(5));

		pThongTinPN.add(pThongBaoLoi = new JPanel(new FlowLayout(FlowLayout.LEFT)));
		pThongBaoLoi.add(lblThongBaoLoi = new JLabel(""));
		pThongTinPN.add(Box.createVerticalStrut(5));

		lblThongBaoLoi.setFont(UIStyle.FONT_CHU);
		lblThongBaoLoi.setForeground(Color.RED);

//		Phần chi tiết sản phẩm
		pThongTinPN.add(pButtonsCTSP = new JPanel());
		pButtonsCTSP.add(btnThemSP = new JButton("Thêm vào phiếu nhập"));
		pButtonsCTSP.add(btnSuaSP = new JButton("Sửa"));
		pButtonsCTSP.add(btnXoaSP = new JButton("Xoá"));
		pButtonsCTSP.add(btnLamMoiSP = new JButton("Làm mới"));

		btnThemSP.setFont(UIStyle.FONT_CHU);
		btnSuaSP.setFont(UIStyle.FONT_CHU);
		btnXoaSP.setFont(UIStyle.FONT_CHU);
		btnLamMoiSP.setFont(UIStyle.FONT_CHU);

// 		Phần Sout: phần button
		pMainLeft.add(pButtonSout = new JPanel(new FlowLayout(FlowLayout.LEFT)), BorderLayout.NORTH);
		pButtonSout.add(btnTaoPN = new JButton("Tạo phiếu nhập"));
		pButtonSout.add(Box.createHorizontalStrut(175));
		pButtonSout.add(btnLamMoiPN = new JButton("Làm mới"));
		pButtonSout.add(btnLuuPN = new JButton("Lưu"));

		btnTaoPN.setFont(UIStyle.FONT_CHU);
		btnLamMoiPN.setFont(UIStyle.FONT_CHU);
		btnLuuPN.setFont(UIStyle.FONT_CHU);

//		Phần Main phải: Phần sản phẩm
		add(pMainRight = new JPanel(new BorderLayout()), BorderLayout.CENTER);
		pMainRight.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 10));

//		Phần Main sản phẩm
		pMainRight.add(pMainSP = new JPanel(new BorderLayout()), BorderLayout.CENTER);
//		Phần tìm kiếm 
		pMainSP.add(pTimKiemSP = new JPanel(), BorderLayout.NORTH);
		pTimKiemSP.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createTitledBorder("Tìm kiếm: "),
				BorderFactory.createEmptyBorder(10, 10, 10, 10)));
		pTimKiemSP.setLayout(new BoxLayout(pTimKiemSP, BoxLayout.Y_AXIS));

		pTimKiemSP.add(bTimMaTenSP = new Box(BoxLayout.X_AXIS));
		bTimMaTenSP.add(lblTimMaSP = new JLabel("Mã sản phẩm: "));
		bTimMaTenSP.add(txtTimMaSP = new JTextField(10));
		bTimMaTenSP.add(Box.createHorizontalStrut(10));
		bTimMaTenSP.add(lblTimTenSP = new JLabel("Tên sản phẩm: "));
		bTimMaTenSP.add(txtTimTenSP = new JTextField(10));

		pTimKiemSP.add(Box.createVerticalStrut(10));

		lblTimMaSP.setFont(UIStyle.FONT_CHU);
		txtTimMaSP.setFont(UIStyle.FONT_CHU);
		lblTimMaSP.setPreferredSize(new Dimension(120, 30));
		lblTimTenSP.setFont(UIStyle.FONT_CHU);
		lblTimTenSP.setPreferredSize(new Dimension(120, 30));
		txtTimTenSP.setFont(UIStyle.FONT_CHU);

		pTimKiemSP.add(bTimLoaiTrangThaiSP = new Box(BoxLayout.X_AXIS));

		bTimLoaiTrangThaiSP.add(lblTimLoaiSP = new JLabel("Loại sản phẩm: "));
		bTimLoaiTrangThaiSP.add(cboLoaiSP = new JComboBox<String>());
		bTimLoaiTrangThaiSP.add(Box.createHorizontalStrut(10));
		bTimLoaiTrangThaiSP.add(lblTrangThaiSP = new JLabel("Trang thái: "));
		bTimLoaiTrangThaiSP.add(cboTrangThaiSP = new JComboBox<String>(trangThai));
		bTimLoaiTrangThaiSP.add(Box.createHorizontalStrut(10));
		bTimLoaiTrangThaiSP.add(btnLamMoiTim = new JButton("Làm mới"));

		lblTimLoaiSP.setFont(UIStyle.FONT_CHU);
		lblTimLoaiSP.setPreferredSize(new Dimension(120, 30));
		cboLoaiSP.setFont(UIStyle.FONT_CHU);
		cboLoaiSP.setPreferredSize(new Dimension(190, 30));
		btnLamMoiTim.setFont(UIStyle.FONT_CHU);
		lblTrangThaiSP.setFont(UIStyle.FONT_CHU);
		lblTrangThaiSP.setPreferredSize(new Dimension(120, 30));
		cboTrangThaiSP.setFont(UIStyle.FONT_CHU);
		cboTrangThaiSP.setPreferredSize(new Dimension(80, 30));

//		Phần Sản phẩm : Table

		tableModelSanPham = new DefaultTableModel(columnsSanPhan, 0) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		tableSanPham = new JTable(tableModelSanPham);
		tableSanPham.setRowHeight(30);

		sortedSanPham = new TableRowSorter<>(tableModelSanPham);
		tableSanPham.setRowSorter(sortedSanPham);

		tableSanPham.setPreferredScrollableViewportSize(new Dimension(800, tableSanPham.getRowHeight() * 8));

		pMainSP.add(pTable = new JPanel(new BorderLayout()), BorderLayout.CENTER);
		pTable.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
		pTable.add(slpTableSP = new JScrollPane(tableSanPham), BorderLayout.NORTH);

		tableModelDanhSachPN = new DefaultTableModel(columnsDanhSachPN, 0) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		tableDanhSachPN = new JTable(tableModelDanhSachPN);
		tableDanhSachPN.setRowHeight(30);
		sortedDanhSachPN = new TableRowSorter<>(tableModelDanhSachPN);
		tableDanhSachPN.setRowSorter(sortedDanhSachPN);
		pTable.add(pDanhSachPN = new JPanel(new BorderLayout()), BorderLayout.CENTER);
		pDanhSachPN.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

		pDanhSachPN.add(pThongTinDSPN = new JPanel(new FlowLayout(FlowLayout.LEFT)), BorderLayout.NORTH);
		pThongTinDSPN.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
		pThongTinDSPN.add(lblDanhSachPN = new JLabel("Danh sách phiếu nhập hàng"));
		lblDanhSachPN.setFont(UIStyle.FONT_CHU);
		pThongTinDSPN.add(Box.createHorizontalStrut(90));
		pThongTinDSPN.add(lblTuNgay = new JLabel("Từ ngày: "));
		pThongTinDSPN.add(txtLocTuNgay = new JTextField(10));
		pThongTinDSPN.add(Box.createHorizontalStrut(10));
		pThongTinDSPN.add(lblDenNgay = new JLabel("Đến ngày: "));
		pThongTinDSPN.add(txtDenNgay = new JTextField(10));
		pThongTinDSPN.add(btnLocNgay = new JButton("Lọc"));

//		Lấy ngày hôm nay làm mặc định
		LocalDate homNay = LocalDate.now();
		String ngayHienTai = dtf.format(homNay);
		txtLocTuNgay.setText(ngayHienTai);
		txtDenNgay.setText(ngayHienTai);

		lblTuNgay.setFont(UIStyle.FONT_CHU);
		lblDenNgay.setFont(UIStyle.FONT_CHU);
		lblTuNgay.setPreferredSize(new Dimension(90, 30));
		lblDenNgay.setPreferredSize(new Dimension(90, 30));
		txtLocTuNgay.setFont(UIStyle.FONT_CHU);
		txtDenNgay.setFont(UIStyle.FONT_CHU);
		btnLocNgay.setFont(UIStyle.FONT_CHU);

		pDanhSachPN.add(slpTableDanhSachPN = new JScrollPane(tableDanhSachPN), BorderLayout.CENTER);
		txtMaPN.setEditable(false);
		txtNgayLapPN.setEditable(false);

//		Xử lý dữ liệu
		updateCboNhaCungCap();
		updateCboLoaiSP();
		refreshTableSanPham();
		refreshTableDanhSachPN();

//		Thêm sự kiện
		cboNhaCungCap.addActionListener(this);
		cboLoaiSP.addActionListener(this);
		cboTrangThaiSP.addActionListener(this);
		txtTimMaSP.addActionListener(this);
		txtTimTenSP.addActionListener(this);
		btnLamMoiTim.addActionListener(this);
		btnTaoPN.addActionListener(this);
		btnLamMoiPN.addActionListener(this);
		btnLamMoiSP.addActionListener(this);
		btnThemSP.addActionListener(this);
		btnLuuPN.addActionListener(this);
		btnSuaSP.addActionListener(this);
		btnXoaSP.addActionListener(this);
		btnLocNgay.addActionListener(this);

		tableSanPham.addMouseListener(this);
		tableDanhSachPN.addMouseListener(this);
		tablePhieuNhap.addMouseListener(this);

	}

	public void resetAll() {
		txtMaPN.setText("");
		txtNgayLapPN.setText("");
		lblNhanVien.setText("Nhân viên:         ");
		cboNhaCungCap.setSelectedIndex(0);
		txtGhiChuSP.setText("");
		tableModelPhieuNhap.setRowCount(0);
		txtTongTien.setText("0");
		txtMaSPNhap.setText("");
		txtSoLuongNhap.setText("");
		txtDonGiaNhap.setText("");
		lblThongBaoLoi.setText("");
		lanDauThemSP = true;
		chinhSuaChiTietPN = true;
		tableSanPham.clearSelection();
		tableDanhSachPN.clearSelection();
	}
//
//	public static void main(String[] args) {
//		try {
//			UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		SwingUtilities.invokeLater(() -> new TaoDonHang_UI().setVisible(true));
//	}
//	Xử lý phần dữ liệu 

	private void updateCboLoaiSP() {
		// TODO Auto-generated method stub
		dsLoaiSP = loaiSPDAO.docTuBangLoaiSP();
		cboLoaiSP.removeAllItems();
		cboLoaiSP.addItem("-- Chọn loại sản phẩm --");
		for (LoaiSanPham loaiSP : dsLoaiSP) {
			cboLoaiSP.addItem(loaiSP.getTenLoaiSP());
		}
	}

	private void updateCboNhaCungCap() {
		// TODO Auto-generated method stub
		dsNCC = nccDAO.docTuBangNCC();
		cboNhaCungCap.removeAllItems();
		cboNhaCungCap.addItem("-- Chọn nhà cung cấp --");
		for (NhaCungCap ncc : dsNCC) {
			cboNhaCungCap.addItem(ncc.getTenNCC());
		}
	}

	private void refreshTableSanPham() {
		// TODO Auto-generated method stub
		if (cboNhaCungCap.getSelectedIndex() == 0) {
			dsSP = spDAO.docTuBangSanPham();
		} else {
			String maNCC = dsNCC.get(cboNhaCungCap.getSelectedIndex() - 1).getMaNCC();
			dsSP = spDAO.layDanhSachSanPhamTheoNCC(maNCC);
		}
		tableModelSanPham.setRowCount(0);
		for (SanPham sp : dsSP) {
			tableModelSanPham.addRow(sp.addRowTableNhapHang());
		}
	}

	private void refreshTableSanPhamLoaiSP() {
		// TODO Auto-generated method stub
		if (cboLoaiSP.getSelectedIndex() == 0) {
			refreshTableSanPham();
		} else {
			String maLoaiSP = dsLoaiSP.get(cboLoaiSP.getSelectedIndex() - 1).getMaLoaiSP();
			tableModelSanPham.setRowCount(0);
			for (SanPham sp : dsSP) {
				if (sp.getLoaiSanPham().getMaLoaiSP().equals(maLoaiSP)) {
					tableModelSanPham.addRow(sp.addRowTableNhapHang());
				}
			}
		}

	}

	private void refreshTableSanPhamTrangThai() {
		// TODO Auto-generated method stub
		if (cboTrangThaiSP.getSelectedIndex() == 0) {
			refreshTableSanPhamLoaiSP();
		} else {
			String trangThai = cboTrangThaiSP.getSelectedItem().toString();
			tableModelSanPham.setRowCount(0);
			for (SanPham sp : dsSP) {
				if (sp.getTrangThai().equals(trangThai)) {
					tableModelSanPham.addRow(sp.addRowTableNhapHang());
				}
			}
		}
	}

	private void refreshTableDanhSachPN() {
		// TODO Auto-generated method stub
		dsPN = pnDAO.docTuBangPhieuNhap();
		tableModelDanhSachPN.setRowCount(0);
		for (PhieuNhap pn : dsPN) {
			pn.setTongTien(ctpnDAO.tinhTongTienTheoMaPN(pn.getMaPhieuNhap()));
			tableModelDanhSachPN.addRow(pn.addToRowTable());
		}

	}

	private void refreshTableChiTietPN() {
		// TODO Auto-generated method stub
		String maPN = txtMaPN.getText();
		tableModelPhieuNhap.setRowCount(0);
		dsCTPN = ctpnDAO.docCTPNTheoMaPN(maPN);
		double tongTien = 0;
		for (ChiTietPhieuNhap ctpn : dsCTPN) {
			tableModelPhieuNhap.addRow(ctpn.addToRowPN());
			tongTien += ctpn.getThanhTien();
		}
		DecimalFormat df = new DecimalFormat("#,###");
		txtTongTien.setText(df.format(tongTien));
	}

//	Xử lý các phẩn tìm kiếm
//	Highlight dòng được chọn
	public void highlightDong(int index) {
		if (index >= 0 && index < tableSanPham.getRowCount()) {
			tableSanPham.setRowSelectionInterval(index, index);
			tableSanPham.scrollRectToVisible(new Rectangle(tableSanPham.getCellRect(index, 0, true)));
			layThongTinSanPhamTuTable();
		}
	}

//	Tìm mã sản phẩm
	public void timMaSanPham(String maSP) {
		for (int i = 0; i < tableSanPham.getRowCount(); i++) {
			if (tableSanPham.getValueAt(i, 0).toString().equalsIgnoreCase(maSP)) {
				highlightDong(i);
				return;
			}
		}
		tableSanPham.clearSelection();
		txtTimMaSP.selectAll();
		txtTimMaSP.requestFocus();
	}

//	Tìm tên sản phẩm
	public void timTenSanPham(String tenSP) {
		for (int i = 0; i < tableSanPham.getRowCount(); i++) {
			String tenSPT = tableSanPham.getValueAt(i, 1).toString().toLowerCase();
			if (tenSPT.contains(tenSP.toLowerCase())) {
				highlightDong(i);
				return;
			}
		}
		tableSanPham.clearSelection();
		txtTimTenSP.selectAll();
		txtTimTenSP.requestFocus();
	}

//  Lấy thông tin sản phẩm từ table
	private void layThongTinSanPhamTuTable() {
		// TODO Auto-generated method stub
		int selectedRow = tableSanPham.getSelectedRow();
		if (selectedRow != -1) {
			int modelRow = tableSanPham.convertRowIndexToModel(selectedRow);
			String maSP = tableModelSanPham.getValueAt(modelRow, 0).toString();
			txtMaSPNhap.setText(maSP);
		}
	}

	private void layThongTinPhieuNhapTuTable() {
		// TODO Auto-generated method stub
		int selectedRow = tableDanhSachPN.getSelectedRow();
		if (selectedRow != -1) {
			int modelRow = tableDanhSachPN.convertRowIndexToModel(selectedRow);
			String maPN = tableModelDanhSachPN.getValueAt(modelRow, 0).toString();
			String ngayLap = tableModelDanhSachPN.getValueAt(modelRow, 1).toString();
			String tenNV = tableModelDanhSachPN.getValueAt(modelRow, 2).toString();
			String tenNCC = tableModelDanhSachPN.getValueAt(modelRow, 3).toString();
			String tongTien = tableModelDanhSachPN.getValueAt(modelRow, 4).toString();
			String ghiChu = tableModelDanhSachPN.getValueAt(modelRow, 5).toString();

			txtMaPN.setText(maPN);
			txtNgayLapPN.setText(ngayLap);
			lblNhanVien.setText("Nhân viên:         " + tenNV);
			cboNhaCungCap.setSelectedItem(tenNCC);
			txtTongTien.setText(tongTien);
			txtGhiChuSP.setText(ghiChu);
//			Hiển thị chi tiết phiếu nhập
			refreshTableChiTietPN();
			chinhSuaChiTietPN = false;
		}

	}

	private void layThongTinChiTietPNTuTable() {
		// TODO Auto-generated method stub
		int selectedRow = tablePhieuNhap.getSelectedRow();
		if (selectedRow != -1) {
			int modelRow = tablePhieuNhap.convertRowIndexToModel(selectedRow);
			String maSP = tableModelPhieuNhap.getValueAt(modelRow, 0).toString();
			String soLuong = tableModelPhieuNhap.getValueAt(modelRow, 2).toString();
			String donGia = tableModelPhieuNhap.getValueAt(modelRow, 3).toString();

			txtMaSPNhap.setText(maSP);
			txtSoLuongNhap.setText(soLuong);
			txtDonGiaNhap.setText(donGia);

		}
	}

	private void locPhieuNhapTheoNgay() {
		String tuNgayText = txtLocTuNgay.getText().trim();
		String denNgayText = txtDenNgay.getText().trim();
		String regexNgay = "^\\d{2}/\\d{2}/\\d{4}$";
		LocalDate today = LocalDate.now();
		LocalDate tuNgay = today;
		LocalDate denNgay = today;
		try {
			tuNgay = tuNgayText.matches(regexNgay) ? LocalDate.parse(tuNgayText, dtf) : today;
			denNgay = denNgayText.matches(regexNgay) ? LocalDate.parse(denNgayText, dtf) : today;
			if (tuNgay.isAfter(today))
				tuNgay = today;
			if (denNgay.isAfter(today))
				denNgay = today;
			if (denNgay.isBefore(tuNgay))
				denNgay = tuNgay;
			if (tuNgay.isAfter(denNgay))
				tuNgay = denNgay;

			txtLocTuNgay.setText(dtf.format(tuNgay));
			txtDenNgay.setText(dtf.format(denNgay));

		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Định dạng ngày không hợp lệ! (dd/MM/yyyy)");
			return;
		}
		dsPN = pnDAO.layDSPNTheoKhoangNgay(tuNgay, denNgay);
		tableModelDanhSachPN.setRowCount(0);
		for (PhieuNhap pn : dsPN) {
			pn.setTongTien(ctpnDAO.tinhTongTienTheoMaPN(pn.getMaPhieuNhap()));
			tableModelDanhSachPN.addRow(pn.addToRowTable());
		}
	}

//	Xử lý phần Phiếu nhập

//  Tự phát sinh ngày lập PN
	private void tuPhatSinhNgayLapPN() {
		// TODO Auto-generated method stub
		LocalDate today = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		txtNgayLapPN.setText(today.format(formatter));
		txtNgayLapPN.setEditable(false);
	}

//  Tự phát sinh mã PN
	private void tuPhatSinhMaPN() {
		// TODO Auto-generated method stub
		String maPN = pnDAO.taoMaPhieuNhap();
		txtMaPN.setText(maPN);
		txtMaPN.setEditable(false);
	}

//	Làm phần các phần

//  Làm mới phiếu nhập
	private void lamMoiPhieuNhap() {
		// TODO Auto-generated method stub
		txtMaPN.setText("");
		txtNgayLapPN.setText("");
		lblNhanVien.setText("Nhân viên:         ");
		txtGhiChuSP.setText("");
		cboNhaCungCap.setSelectedIndex(0);
		txtGhiChuSP.setEditable(false);
		lblThongBaoLoi.setText("");
		txtTongTien.setText("0");
		tableModelPhieuNhap.setRowCount(0);
		lamMoiNhapSP();
	}

	private void lamMoiNhapSP() {
		// TODO Auto-generated method stub
		txtMaSPNhap.setText("");
		txtSoLuongNhap.setText("");
		txtDonGiaNhap.setText("");
		lblThongBaoLoi.setText("");
		tableSanPham.clearSelection();
	}

	private void lamMoiToanBoNhapSP() {
		// TODO Auto-generated method stub
		lamMoiPhieuNhap();
		lamMoiTimKiem();
		tableDanhSachPN.clearSelection();
		chinhSuaChiTietPN = true;
	}

	private void lamMoiTimKiem() {
		// TODO Auto-generated method stub
		txtMaSPNhap.setText("");
		txtTimMaSP.setText("");
		txtTimTenSP.setText("");
		cboLoaiSP.setSelectedIndex(0);
		cboTrangThaiSP.setSelectedIndex(0);
		tableSanPham.clearSelection();
		txtTimMaSP.requestFocus();
		refreshTableSanPham();
	}

//	Xử lý dữ liệu

	private void capNhatPhieuNhap() {
		// TODO Auto-generated method stub
		String maPN = txtMaPN.getText();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate ngayLap = LocalDate.parse(txtNgayLapPN.getText(), formatter);
		NhanVien nv = nhanVienDangNhap;
		if (cboNhaCungCap.getSelectedIndex() == 0) {
			lblThongBaoLoi.setText("Vui lòng chọn nhà cung cấp!");
			return;
		}
		NhaCungCap ncc = nccDAO.layNCCTheoMa(dsNCC.get(cboNhaCungCap.getSelectedIndex() - 1).getMaNCC());
		String ghiChu = txtGhiChuSP.getText();
		if (pnDAO.capNhatPhieuNhap(new PhieuNhap(maPN, ngayLap, ncc, nv, ghiChu))) {
			refreshTableDanhSachPN();
		} else {
			lblThongBaoLoi.setText("Lưu phiếu nhập thất bại!");
		}

	}

	private void taoPhieuNhap() {
		// TODO Auto-generated method stub
		chinhSuaChiTietPN = true;
		String maPN = txtMaPN.getText();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate ngayLap = LocalDate.parse(txtNgayLapPN.getText(), formatter);
		NhanVien nv = nhanVienDangNhap;
		if (cboNhaCungCap.getSelectedIndex() == 0) {
			lblThongBaoLoi.setText("Vui lòng chọn nhà cung cấp!");
			return;
		}
		NhaCungCap ncc = nccDAO.layNCCTheoMa(dsNCC.get(cboNhaCungCap.getSelectedIndex() - 1).getMaNCC());

		pnDAO.taoPhieuNhap(new PhieuNhap(maPN, ngayLap, ncc, nv, ""));
	}

	private void capNhatLaiSP() {
		// TODO Auto-generated method stub
		for (ChiTietPhieuNhap ctpn : dsCTPN) {
			SanPham sp = ctpn.getSanPham();
			int soLuongHienTai = sp.getSoLuongTon();
			int soLuongNhap = ctpn.getSoLuong();
			sp.setSoLuongTon(soLuongHienTai + soLuongNhap);
			spDAO.updateSanPham(sp);
		}
		dsSP = spDAO.docTuBangSanPham();
		refreshTableSanPham();
	}

	private void chinhSuaSoLuongVaDonGiaNhapCuaCTPN() {
		// TODO Auto-generated method stub
		int selectedRow = tablePhieuNhap.getSelectedRow();
		if (selectedRow == -1) {
			lblThongBaoLoi.setText("Vui lòng chọn chi tiết phiếu nhập cần sửa!");
			return;
		}
		int modelRow = tablePhieuNhap.convertRowIndexToModel(selectedRow);
		ChiTietPhieuNhap ctpn = themSPVaoPhieuNhap();
		if (ctpn != null) {
			ctpnDAO.capNhatCTPN(ctpn);
			refreshTableChiTietPN();
			txtMaSPNhap.setText("");
			lamMoiNhapSP();
		}
	}

	private void xoaChiTietPhieuNhap() {
		// TODO Auto-generated method stub
		int selectedRow = tablePhieuNhap.getSelectedRow();
		if (selectedRow == -1) {
			lblThongBaoLoi.setText("Vui lòng chọn chi tiết phiếu nhập cần xoá!");
			return;
		}
		int modelRow = tablePhieuNhap.convertRowIndexToModel(selectedRow);
		String maSP = tableModelPhieuNhap.getValueAt(modelRow, 0).toString();
		String tenSP = tableModelPhieuNhap.getValueAt(modelRow, 1).toString();
		String maPN = txtMaPN.getText();
		int confirm = JOptionPane.showConfirmDialog(this,
				"Bạn có chắc muốn xoá sản phẩm " + tenSP + " khỏi phiếu nhập không?", "Xác nhận xoá",
				JOptionPane.YES_NO_OPTION);
		if (confirm == JOptionPane.YES_OPTION) {
			if (ctpnDAO.xoaCTPN(maPN, maSP)) {
				refreshTableChiTietPN();
				txtMaSPNhap.setText("");
				lamMoiNhapSP();
			} else {
				lblThongBaoLoi.setText("Xoá chi tiết phiếu nhập thất bại!");
			}
		}
	}

//	Xử lý thêm

	private ChiTietPhieuNhap themSPVaoPhieuNhap() {
		String checkGiaNhap = "^\\d{1,9}(\\.\\d{1,2})?$";

		String maSP = txtMaSPNhap.getText().trim();
		if (maSP.isEmpty()) {
			lblThongBaoLoi.setText("Vui lòng chọn sản phẩm cần nhập!");
			return null;
		} else {
			lblThongBaoLoi.setText("");
		}

		String soLuongNhap = txtSoLuongNhap.getText().trim();
		int soLuong = 0;
		try {
			soLuong = Integer.parseInt(soLuongNhap);
			if (soLuong < 0) {
				lblThongBaoLoi.setText("Số lượng nhập phải là số nguyên dương!");
				return null;
			} else {
				lblThongBaoLoi.setText("");
			}
		} catch (NumberFormatException e) {
			lblThongBaoLoi.setText("Số lượng nhập phải là số nguyên dương!");
			return null;
		}

		String donGiaNhap = txtDonGiaNhap.getText().trim().replace(",", "");
		double giaNhap = 0;
		if (!donGiaNhap.matches(checkGiaNhap)) {
			lblThongBaoLoi.setText("Đơn giá phải là số dương, tối đa 2 chữ số thập phân!");
			return null;
		} else {
			giaNhap = Double.parseDouble(donGiaNhap);
			lblThongBaoLoi.setText("");
		}

		SanPham sp = spDAO.laySanPhamTheoMa(maSP);
		PhieuNhap pn = pnDAO.layPNTheoMa(txtMaPN.getText().trim());

		if (sp == null || pn == null) {
			lblThongBaoLoi.setText("Không tìm thấy sản phẩm hoặc phiếu nhập!");
			return null;
		}

//		ctpnDAO.taoChiTietPN(new ChiTietPhieuNhap(pn, sp, soLuong, giaNhap));
		return new ChiTietPhieuNhap(pn, sp, soLuong, giaNhap);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		Object o = e.getSource();
		if (o.equals(cboNhaCungCap)) {
			refreshTableSanPham();
			cboLoaiSP.setSelectedIndex(0);
		} else if (o.equals(cboLoaiSP)) {
			refreshTableSanPhamLoaiSP();
			cboTrangThaiSP.setSelectedIndex(0);
		} else if (o.equals(cboTrangThaiSP)) {
			refreshTableSanPhamTrangThai();
		} else if (o.equals(txtTimMaSP)) {
			if (!txtTimMaSP.getText().trim().isEmpty()) {
				timMaSanPham(txtTimMaSP.getText().trim());
			} else {
				tableSanPham.clearSelection();
			}
		} else if (o.equals(txtTimTenSP)) {
			if (!txtTimTenSP.getText().trim().isEmpty()) {
				timTenSanPham(txtTimTenSP.getText().trim());
			} else {
				tableSanPham.clearSelection();
			}
		} else if (o.equals(btnLamMoiTim)) {
			lamMoiTimKiem();
		} else if (o.equals(btnTaoPN)) {
			lamMoiToanBoNhapSP();
			tuPhatSinhNgayLapPN();
			tuPhatSinhMaPN();
			lblNhanVien.setText("Nhân viên:         " + nhanVienDangNhap.getTenNV());
			txtGhiChuSP.setEditable(true);
			lanDauThemSP = true;
		} else if (o.equals(btnLamMoiPN)) {
//			xoá phiếu nhập
			pnDAO.xoaPhieuNhap(txtMaPN.getText().trim());
			lamMoiToanBoNhapSP();
		} else if (o.equals(btnLamMoiSP)) {
			lamMoiNhapSP();
		} else if (o.equals(btnThemSP)) {
			if (chinhSuaChiTietPN) {
				if (lanDauThemSP) {
					if (cboNhaCungCap.getSelectedIndex() == 0) {
						lblThongBaoLoi.setText("Vui lòng chọn nhà cung cấp!");
						return;
					} else {
						lblThongBaoLoi.setText("");
					}
					taoPhieuNhap();
					lanDauThemSP = false;
				}
				ChiTietPhieuNhap ctpn = themSPVaoPhieuNhap();
				if (ctpn != null) {
					ctpnDAO.taoChiTietPN(ctpn);
					refreshTableChiTietPN();
					lamMoiNhapSP();
				}
			} else {
				lblThongBaoLoi.setText("Phiếu nhập đã lưu không thể thêm sản phẩm!");
			}
		} else if (o.equals(btnLuuPN)) {
			capNhatPhieuNhap();
			capNhatLaiSP();
			lamMoiToanBoNhapSP();
			refreshTableDanhSachPN();
		} else if (o.equals(btnSuaSP)) {
			if (chinhSuaChiTietPN) {
				chinhSuaSoLuongVaDonGiaNhapCuaCTPN();
				refreshTableChiTietPN();
				txtMaSPNhap.setText("");
			} else {
				lblThongBaoLoi.setText("Phiếu nhập đã lưu không thể chỉnh sửa!");
			}
		} else if (o.equals(btnXoaSP)) {
			if (chinhSuaChiTietPN) {
				xoaChiTietPhieuNhap();
				refreshTableChiTietPN();
			} else {
				lblThongBaoLoi.setText("Phiếu nhập đã lưu không thể xoá!");
			}
		} else if (o.equals(btnLocNgay)) {
			locPhieuNhapTheoNgay();
		}
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		Object o = e.getSource();
		if (o.equals(tableSanPham)) {
			layThongTinSanPhamTuTable();
			lblThongBaoLoi.setText("");
		} else if (o.equals(tableDanhSachPN)) {
			layThongTinPhieuNhapTuTable();
			lblThongBaoLoi.setText("");
		} else if (o.equals(tablePhieuNhap)) {
			layThongTinChiTietPNTuTable();
			lblThongBaoLoi.setText("");
		}

	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub

	}

}

package gui;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import common.UIStyle;
import customComponent.MenuBarPanel;
import dao.ChiTietHoaDon_DAO;
import dao.HoaDon_DAO;
import dao.KhachHang_DAO;
import dao.LoaiSanPham_DAO;
import dao.SanPham_DAO;
import entity.ChiTietHoaDon;
import entity.HoaDon;
import entity.KhachHang;
import entity.LoaiSanPham;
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

public class TaoDonHang_GUI extends JPanel implements ActionListener, MouseListener {

//	Phần Main chính
	private JLabel lblTitle;
	private JPanel pMainLeft, pMainRight;

//	Phần hoá đơn
	private JPanel pTitleTHD, pHeaderHD, pMainHD, pButtonSout;
	private JPanel pTitleHDBH, pThongTinHD, pNhanVien, pButtonCTHD, pHTThanhToan, pThongBaoHD;
	private JButton btnThemKH, btnSuaSL, btnXoaSP, btnHuyHD, btnTaoHD, btnThanhToan, btnTimSDTKH;
	private JTextField txtTienNhan, txtTimSDTKH, txtMaHD, txtNgayLapHD, txtKhachHang, txtTongTien, txtThue, txtGiamGia,
			txtTongThanhTien, txtTienThua;
	private JLabel lblTitleHD, lblMaHD, lblNgayLapHD, lblNhanVien, lblKhachHang, lblTongTien, lblThue, lblGiamGia,
			lblTongThanhTien, lblTienNhan, lblTienThua, lblTimSDTKH, lblThongBaoHD;
	private Box bMaNgayHD, bKhachHangHD, bTinhTien, bTongThanhTien, bTienNhanTT;

	private String[] columnsHoaDon = { "Sản phầm", "Số lượng", "Giá bán", "Thành tiền" };
	private JTable tableHoaDon;
	private DefaultTableModel tableModelHoaDon;
	private TableRowSorter<DefaultTableModel> sortedHD;
	private JScrollPane slpTableHD;
	private JRadioButton rboTienMat, rboChuyenKhoan, rboQuetThe;
	private ButtonGroup groupThanhToan = new ButtonGroup();
	private JCheckBox chkXuatHD = new JCheckBox("Xuất hoá đơn");

//	Phần sản phẩm
	private JPanel pHeaderSP, pMainSP, pBottomSP;
	private JPanel pTimKiemSP, pTimLoaiSP, pTable, pKhoanTrang, pButtonChuyenSP;
	private Box bTimMaSP, bTimTenSP;
	private JLabel lblSoLuongSP, lblTimMaSP, lblTimTenSP, lblTimLoaiSP, lblChiSoSP, lblThongBaoSP;
	private JComboBox<String> cboLoaiSP = new JComboBox<String>();
	private JTextField txtSoLuongSP, txtTimMaSP, txtTimTenSP, txtTiemLoaiSP;
	private JButton btnNhapSoLuongSP, btnLamMoiTim, btnLocSP;
	private JCheckBox chkTichDiem = new JCheckBox("Áp dụng điểm tích luỹ");

	private String[] columnsSanPhan = { "Mã sản phẩm", "Tên sản phẩm", "Loại sản phẩm", "Giả bán", "Số lượng tồn",
			"Trang thái" };
	private JTable tableSanPham;
	private DefaultTableModel tableModelSanPham;
	private TableRowSorter<DefaultTableModel> sortedSanPham;
	private JScrollPane slpTableSP;

	private DecimalFormat df = new DecimalFormat("#,###");

//	Xử lý lấy dữ liêu
	private TaiKhoan taiKhoanDN;
	private SanPham_DAO spDAO = new SanPham_DAO();
	private ArrayList<SanPham> dsSP;
	private LoaiSanPham_DAO loaiSPDAO = new LoaiSanPham_DAO();
	private ArrayList<LoaiSanPham> dsLoaiSP;
	private KhachHang_DAO khachHangDAO = new KhachHang_DAO();
	private KhachHang khachHangLe, khachHangTim;
	private HoaDon_DAO hoaDonDAO = new HoaDon_DAO();
	private ChiTietHoaDon_DAO chiTietHoaDonDAO = new ChiTietHoaDon_DAO();
	private ArrayList<ChiTietHoaDon> dsCTHD;

//	Logic tạo đơn hàng
	private boolean lanDauThemSPVaoHD = true;

	public TaoDonHang_GUI(TaiKhoan tk) {
		setLayout(new BorderLayout());
		this.taiKhoanDN = tk;
		connectDB.connectDB.getInstance().connect();
		khachHangLe = khachHangDAO.layKHTheoMa("KH000");
//		Phần Title
		add(pTitleTHD = new JPanel(), BorderLayout.NORTH);
//		pTitleTHD.setBorder(BorderFactory.createEmptyBorder(0,0,10,0));
		pTitleTHD.add(lblTitle = new JLabel("Tạo đơn hàng", JLabel.CENTER));
		lblTitle.setFont(UIStyle.FONT_TITLE_CHUNG);
		lblTitle.setForeground(UIStyle.COLOR_TITLE_CHUNG);
//		Phần Main trái: Phần hoá đơn
		add(pMainLeft = new JPanel(new BorderLayout()), BorderLayout.WEST);
		pMainLeft.setPreferredSize(new Dimension(630, 0));
		pMainLeft.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

//		pMainLeft.setBackground(Color.blue);

		pMainLeft.add(pHeaderHD = new JPanel(new FlowLayout(FlowLayout.LEFT)), BorderLayout.NORTH);
		pHeaderHD.add(btnThemKH = new JButton("Thêm khách hàng"));
		pHeaderHD.add(Box.createHorizontalStrut(50));
		pHeaderHD.add(lblTimSDTKH = new JLabel("SĐT Khách Hàng:"));
		pHeaderHD.add(txtTimSDTKH = new JTextField(10));
		pHeaderHD.add(btnTimSDTKH = new JButton("Tìm"));

		lblTimSDTKH.setFont(UIStyle.FONT_CHU);
		txtTimSDTKH.setFont(UIStyle.FONT_CHU);
		lblTimSDTKH.setPreferredSize(new Dimension(160, 32));
		txtTimSDTKH.setPreferredSize(new Dimension(160, 32));

		btnTimSDTKH.setFont(UIStyle.FONT_CHU);
		btnThemKH.setFont(UIStyle.FONT_CHU);

//		Phần Main Hoá đơn
		pMainLeft.add(pMainHD = new JPanel(new BorderLayout()), BorderLayout.CENTER);
		TitledBorder borderTTHD = BorderFactory.createTitledBorder("Thông tin hoá đơn: ");
		borderTTHD.setTitleFont(UIStyle.FONT_CHU);
		pMainHD.setBorder(borderTTHD);

		pMainHD.add(pTitleHDBH = new JPanel(), BorderLayout.NORTH);
		pTitleHDBH.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
		pTitleHDBH.add(lblTitleHD = new JLabel("HOÁ ĐƠN BÁN HÀNG", JLabel.CENTER));
		lblTitleHD.setFont(UIStyle.FONT_TITLE_VUA);

//		Phần nội dung hoá đơn:
		pMainHD.add(pThongTinHD = new JPanel(), BorderLayout.CENTER);
		pThongTinHD.setLayout(new BoxLayout(pThongTinHD, BoxLayout.Y_AXIS));

//		Phần ngày lập hoá đơn và mã hoá đơn
		pThongTinHD.add(bMaNgayHD = new Box(BoxLayout.X_AXIS));
		bMaNgayHD.add(lblMaHD = new JLabel(" Mã hoá đơn: "));
		bMaNgayHD.add(txtMaHD = new JTextField(10));
		bMaNgayHD.add(Box.createHorizontalStrut(10));
		bMaNgayHD.add(lblNgayLapHD = new JLabel("Ngày lập:"));
		bMaNgayHD.add(txtNgayLapHD = new JTextField(10));

		lblMaHD.setFont(UIStyle.FONT_CHU);
		lblNgayLapHD.setFont(UIStyle.FONT_CHU);
		lblMaHD.setPreferredSize(UIStyle.KICHTHUOC_LABLEBANGHD);
		lblNgayLapHD.setPreferredSize(UIStyle.KICHTHUOC_LABLEBANGHD);
		txtMaHD.setFont(UIStyle.FONT_CHU);
		txtNgayLapHD.setFont(UIStyle.FONT_CHU);
		txtMaHD.setEnabled(false);
		txtNgayLapHD.setEnabled(false);

		pThongTinHD.add(pNhanVien = new JPanel(new FlowLayout(FlowLayout.LEFT)));
		pNhanVien.add(lblNhanVien = new JLabel("Nhân viên: "));
		lblNhanVien.setFont(UIStyle.FONT_CHU);
		lblNhanVien.setPreferredSize(UIStyle.KICHTHUOC_LABLEHD);

		pThongTinHD.add(bKhachHangHD = new Box(BoxLayout.X_AXIS));
		bKhachHangHD.add(lblKhachHang = new JLabel(" Khách Hàng: "));
		bKhachHangHD.add(txtKhachHang = new JTextField(20));
		lblKhachHang.setFont(UIStyle.FONT_CHU);
		lblKhachHang.setPreferredSize(UIStyle.KICHTHUOC_LABLEBANGHD);
		txtKhachHang.setFont(UIStyle.FONT_CHU);
		txtKhachHang.setEnabled(false);
		txtKhachHang.setText(khachHangLe.getTenKH());
		pThongTinHD.add(Box.createVerticalStrut(10));

		tableModelHoaDon = new DefaultTableModel(columnsHoaDon, 0) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		tableHoaDon = new JTable(tableModelHoaDon);
		tableHoaDon.setRowHeight(30);

		sortedHD = new TableRowSorter<>(tableModelHoaDon);
		tableHoaDon.setRowSorter(sortedHD);

//      Giới hạn dòng
		int visibleRows = 9;
		tableHoaDon.setPreferredScrollableViewportSize(new Dimension(470, tableHoaDon.getRowHeight() * visibleRows));
//		 JScrollPane
		slpTableHD = new JScrollPane(tableHoaDon);
		slpTableHD.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
		pThongTinHD.add(slpTableHD);

		pThongTinHD.add(Box.createVerticalStrut(10));
		pThongTinHD.add(pButtonCTHD = new JPanel());
		pButtonCTHD.add(btnSuaSL = new JButton("Sửa số lượng"));
		pButtonCTHD.add(btnXoaSP = new JButton("Xoá"));
		pThongTinHD.add(Box.createVerticalStrut(10));

		btnSuaSL.setFont(UIStyle.FONT_CHU);
		btnXoaSP.setFont(UIStyle.FONT_CHU);

		pThongTinHD.add(bTinhTien = new Box(BoxLayout.X_AXIS));
		bTinhTien.add(lblTongTien = new JLabel(" Tổng tiền: "));
		bTinhTien.add(txtTongTien = new JTextField(10));
		bTinhTien.add(Box.createHorizontalStrut(10));
		bTinhTien.add(lblThue = new JLabel("Tiền thuế(2%):"));
		bTinhTien.add(txtThue = new JTextField(10));
		pThongTinHD.add(Box.createVerticalStrut(10));

		lblTongTien.setFont(UIStyle.FONT_CHU);
		lblThue.setFont(UIStyle.FONT_CHU);
		lblTongTien.setPreferredSize(new Dimension(100, 28));
		lblThue.setPreferredSize(new Dimension(120, 28));

		pThongTinHD.add(bTongThanhTien = new Box(BoxLayout.X_AXIS));
		bTongThanhTien.add(lblGiamGia = new JLabel(" Giảm giá: "));
		bTongThanhTien.add(txtGiamGia = new JTextField(10));
		bTongThanhTien.add(Box.createHorizontalStrut(10));
		bTongThanhTien.add(lblTongThanhTien = new JLabel("Thành tiền: "));
		bTongThanhTien.add(txtTongThanhTien = new JTextField(10));
		pThongTinHD.add(Box.createVerticalStrut(10));

		lblTongThanhTien.setFont(UIStyle.FONT_CHU);
		lblTongThanhTien.setPreferredSize(new Dimension(120, 28));
		lblGiamGia.setFont(UIStyle.FONT_CHU);
		lblGiamGia.setPreferredSize(new Dimension(100, 28));

		txtTongTien.setEnabled(false);
		txtThue.setEnabled(false);
		txtGiamGia.setEnabled(false);
		txtTongThanhTien.setEnabled(false);

		pThongTinHD.add(pHTThanhToan = new JPanel());
		TitledBorder border = BorderFactory.createTitledBorder("Hình thức thanh toán: ");
		border.setTitleFont(UIStyle.FONT_CHU);
		pHTThanhToan.setBorder(border);
		pHTThanhToan.add(rboTienMat = new JRadioButton("Tiền mặt"));
		pHTThanhToan.add(Box.createHorizontalStrut(10));
		pHTThanhToan.add(rboChuyenKhoan = new JRadioButton("Chuyển khoản"));
		pHTThanhToan.add(Box.createHorizontalStrut(10));
		pHTThanhToan.add(rboQuetThe = new JRadioButton("Quẹt thẻ"));
		pThongTinHD.add(Box.createVerticalStrut(10));

		rboTienMat.setFont(UIStyle.FONT_CHU);
		rboChuyenKhoan.setFont(UIStyle.FONT_CHU);
		rboQuetThe.setFont(UIStyle.FONT_CHU);
		groupThanhToan.add(rboTienMat);
		groupThanhToan.add(rboChuyenKhoan);
		groupThanhToan.add(rboQuetThe);
		rboTienMat.setSelected(true);

		pThongTinHD.add(bTienNhanTT = new Box(BoxLayout.X_AXIS));
		bTienNhanTT.add(lblTienNhan = new JLabel(" Tiền nhận: "));
		bTienNhanTT.add(txtTienNhan = new JTextField(10));
		bTienNhanTT.add(Box.createHorizontalStrut(10));
		bTienNhanTT.add(lblTienThua = new JLabel("Tiền thừa: "));
		bTienNhanTT.add(txtTienThua = new JTextField(10));

		lblTienNhan.setFont(UIStyle.FONT_CHU);
		txtTienNhan.setFont(UIStyle.FONT_CHU);
		lblTienThua.setFont(UIStyle.FONT_CHU);
		txtTienThua.setFont(UIStyle.FONT_CHU);
		lblTienNhan.setPreferredSize(new Dimension(100, 28));
		lblTienThua.setPreferredSize(new Dimension(120, 28));
		txtTienThua.setEnabled(false);

//		
		pThongTinHD.add(pThongBaoHD = new JPanel(new FlowLayout(FlowLayout.LEFT)));
		pThongBaoHD.add(lblThongBaoHD = new JLabel(""));
		lblThongBaoHD.setFont(UIStyle.FONT_CHU);
		lblThongBaoHD.setForeground(Color.RED);
// 		Phần Sout: phần button
		pMainHD.add(pButtonSout = new JPanel(), BorderLayout.SOUTH);
		pButtonSout.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
		pButtonSout.add(btnTaoHD = new JButton("Tạo hoá đơn"));
		pButtonSout.add(btnHuyHD = new JButton("Huỷ hoá đơn"));
		pButtonSout.add(btnThanhToan = new JButton("Thanh toán"));

		btnHuyHD.setFont(UIStyle.FONT_CHU);
		btnThanhToan.setFont(UIStyle.FONT_CHU);
		btnTaoHD.setFont(UIStyle.FONT_CHU);
//		Phần Main phải: Phần sản phẩm
		add(pMainRight = new JPanel(new BorderLayout()), BorderLayout.CENTER);
		pMainRight.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 10));

//		Phần header sản phẩm
		pMainRight.add(pHeaderSP = new JPanel(new FlowLayout(FlowLayout.LEFT)), BorderLayout.NORTH);
		pHeaderSP.add(chkTichDiem);
		pHeaderSP.add(Box.createHorizontalStrut(300));
		pHeaderSP.add(lblSoLuongSP = new JLabel("Số lượng:"));
		pHeaderSP.add(txtSoLuongSP = new JTextField(7));
		pHeaderSP.add(btnNhapSoLuongSP = new JButton("Nhập"));

		lblSoLuongSP.setFont(UIStyle.FONT_CHU);
		txtSoLuongSP.setFont(UIStyle.FONT_CHU);
		btnNhapSoLuongSP.setFont(UIStyle.FONT_CHU);
		chkTichDiem.setFont(UIStyle.FONT_CHU);

		lblSoLuongSP.setPreferredSize(new Dimension(90, 32));
		txtSoLuongSP.setPreferredSize(new Dimension(160, 32));

//		Phần Main sản phẩm
		pMainRight.add(pMainSP = new JPanel(new BorderLayout()), BorderLayout.CENTER);
//		Phần tìm kiếm 
		pMainSP.add(pTimKiemSP = new JPanel(), BorderLayout.NORTH);
		pTimKiemSP
				.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createTitledBorder("Thông tin sản phẩm: "),
						BorderFactory.createEmptyBorder(10, 10, 10, 10)));
		pTimKiemSP.setLayout(new BoxLayout(pTimKiemSP, BoxLayout.Y_AXIS));

		pTimKiemSP.add(bTimMaSP = new Box(BoxLayout.X_AXIS));
		bTimMaSP.add(lblTimMaSP = new JLabel(" Mã sản phẩm: "));
		bTimMaSP.add(txtTimMaSP = new JTextField(10));
		pTimKiemSP.add(Box.createVerticalStrut(10));

		lblTimMaSP.setFont(UIStyle.FONT_CHU);
		txtTimMaSP.setFont(UIStyle.FONT_CHU);
		lblTimMaSP.setPreferredSize(UIStyle.KICHTHUOC_LABLETIMSP);

		pTimKiemSP.add(bTimTenSP = new Box(BoxLayout.X_AXIS));
		bTimTenSP.add(lblTimTenSP = new JLabel(" Tên sản phẩm: "));
		bTimTenSP.add(txtTimTenSP = new JTextField(10));
		pTimKiemSP.add(Box.createVerticalStrut(10));

		lblTimTenSP.setFont(UIStyle.FONT_CHU);
		lblTimTenSP.setPreferredSize(UIStyle.KICHTHUOC_LABLETIMSP);
		txtTimTenSP.setFont(UIStyle.FONT_CHU);

		pTimKiemSP.add(pTimLoaiSP = new JPanel(new FlowLayout(FlowLayout.LEFT)));
		pTimLoaiSP.add(lblTimLoaiSP = new JLabel("Loại sản phẩm: "));
		pTimLoaiSP.add(cboLoaiSP);
		pTimLoaiSP.add(Box.createHorizontalStrut(10));
		pTimLoaiSP.add(btnLocSP = new JButton("Lọc"));
		pTimLoaiSP.add(Box.createHorizontalStrut(132));
		pTimLoaiSP.add(btnLamMoiTim = new JButton("Làm mới"));

		lblTimLoaiSP.setFont(UIStyle.FONT_CHU);
		lblTimLoaiSP.setPreferredSize(new Dimension(160, 30));
		cboLoaiSP.setFont(UIStyle.FONT_CHU);
		cboLoaiSP.setPreferredSize(new Dimension(250, 30));
		btnLamMoiTim.setFont(UIStyle.FONT_CHU);
		btnLocSP.setFont(UIStyle.FONT_CHU);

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

		pMainSP.add(pTable = new JPanel(new BorderLayout()), BorderLayout.CENTER);
		pTable.add(pKhoanTrang = new JPanel(new FlowLayout(FlowLayout.LEFT)), BorderLayout.NORTH);
		pKhoanTrang.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
		pKhoanTrang.add(lblThongBaoSP = new JLabel(""));
		lblThongBaoSP.setFont(UIStyle.FONT_CHU);
		lblThongBaoSP.setForeground(Color.RED);

		pTable.add(slpTableSP = new JScrollPane(tableSanPham), BorderLayout.CENTER);
		pTable.add(pKhoanTrang = new JPanel(), BorderLayout.SOUTH);

//		Xử lý lấy dữ liệu 
		refreshTableSanPham();

		uploadDuLieuCboLoaiSP();

//		Xử lý sự kiên
		tableSanPham.addMouseListener(this);
		tableHoaDon.addMouseListener(this);
		btnLocSP.addActionListener(this);
		btnLamMoiTim.addActionListener(this);
		txtTimMaSP.addActionListener(this);
		txtTimTenSP.addActionListener(this);
		btnNhapSoLuongSP.addActionListener(this);
		btnThemKH.addActionListener(this);
		btnTimSDTKH.addActionListener(this);
		btnTaoHD.addActionListener(this);
		btnHuyHD.addActionListener(this);
		btnThanhToan.addActionListener(this);
		btnSuaSL.addActionListener(this);
		btnXoaSP.addActionListener(this);
		chkTichDiem.addActionListener(this);
		btnThemKH.addActionListener(this);
		rboChuyenKhoan.addActionListener(this);
		rboQuetThe.addActionListener(this);
		rboTienMat.addActionListener(this);
		

	}
//	
	public void resetAll() {
		lamMoiTaoHD();
		lamMoiDLSP();
	}

//	Hàm upload dữ liệu combo box loại sản phẩm
	private void uploadDuLieuCboLoaiSP() {
		dsLoaiSP = loaiSPDAO.docTuBangLoaiSP();
		cboLoaiSP.removeAllItems();
		cboLoaiSP.addItem("-- Chọn loại sản phẩm ---");
		for (LoaiSanPham loaiSP : dsLoaiSP) {
			cboLoaiSP.addItem(loaiSP.getTenLoaiSP());
		}
	}

//  Hàm xử lý làm mới dữ liệu bảng
	private void refreshTableSanPham() {
		// TODO Auto-generated method stub
		tableModelSanPham.setRowCount(0);
		dsSP = spDAO.docTuBangSanPham();
		for (SanPham sp : dsSP) {
			tableModelSanPham.addRow(sp.addRowTableTaoHoaDon());
		}

	}

	private void refreshTableHoaDonLoaiSP() {
		// TODO Auto-generated method stub
		tableModelSanPham.setRowCount(0);
		if (cboLoaiSP.getSelectedIndex() == 0) {
			refreshTableSanPham();
		} else {
			String maLoaiSP = dsLoaiSP.get(cboLoaiSP.getSelectedIndex() - 1).getMaLoaiSP();
			dsSP = spDAO.layDanhSachSanPhamTheoLoai(maLoaiSP);
			for (SanPham sp : dsSP) {
				tableModelSanPham.addRow(sp.addRowTableTaoHoaDon());
			}
		}

	}

	private void refreshTableHoaDonSanPham() {
		String maHD = txtMaHD.getText().trim();
		tableModelHoaDon.setRowCount(0);
		dsCTHD = chiTietHoaDonDAO.docCTHDTheoMaHD(maHD);
		double tongTien = 0;
		for (ChiTietHoaDon cthd : dsCTHD) {
			tableModelHoaDon.addRow(cthd.addToRowHD());
			tongTien += cthd.getThanhTien();
		}
		double thue = tongTien * 0.02;
		DecimalFormat df = new DecimalFormat("#,###");
		txtTongTien.setText(df.format(tongTien));
		txtThue.setText(df.format(thue));
		double giamGia = 0;
		if (khachHangTim != null && chkTichDiem.isSelected()) {
			giamGia = layDiemTichLuyQuyDoi();
			if (giamGia > (tongTien + thue)) {
				giamGia = (int) (tongTien + thue);
			}
		}
		txtGiamGia.setText(df.format(giamGia));
		double thanhTien = tongTien + thue - giamGia;
		txtTongThanhTien.setText(df.format(thanhTien));
	}

//	Làm tìm kiếm
//	Highlight tìm kiếm mã và tên sản phẩm
	public void highlightDong(int index) {
		if (index >= 0 && index < tableSanPham.getRowCount()) {
			tableSanPham.setRowSelectionInterval(index, index);
			tableSanPham.scrollRectToVisible(new Rectangle(tableSanPham.getCellRect(index, 0, true)));
			layDuLieuSanPhamTuTable();
		}
	}

//	Tìm kiếm theo mã sản phẩm
	public void timKiemTheoMaSP(String maSP) {
		for (int i = 0; i < tableSanPham.getRowCount(); i++) {
			if (tableSanPham.getValueAt(i, 0).toString().equalsIgnoreCase(maSP)) {
				highlightDong(i);
				return;
			}
		}
		tableSanPham.clearSelection();
		lamMoiDLSP();
		txtTimMaSP.requestFocus();
		txtTimMaSP.selectAll();
	}

//	Tìm kiếm tên sản phẩm
	public void timKiemTenSP(String tenSP) {
		for (int i = 0; i < tableSanPham.getRowCount(); i++) {
			String tenSPT = tableSanPham.getValueAt(i, 1).toString().toLowerCase();
			if (tenSPT.contains(tenSP.toLowerCase())) {
				highlightDong(i);
				return;
			}
		}
		tableSanPham.clearSelection();
		lamMoiDLSP();
		txtTimTenSP.requestFocus();
		txtTimTenSP.selectAll();
	}

//	Làm mới dữ liêu

	private void lamMoiDLSP() {
		txtSoLuongSP.setText("");
		txtTimMaSP.setText("");
		txtTimTenSP.setText("");
		cboLoaiSP.setSelectedIndex(0);
		refreshTableSanPham();
	}

	private void lamMoiTaoHD() {
		txtTimSDTKH.setText("");
		khachHangTim = null;
		txtKhachHang.setText(khachHangLe.getTenKH());
		tableModelHoaDon.setRowCount(0);
		txtTongTien.setText("");
		txtThue.setText("");
		txtGiamGia.setText("");
		txtTongThanhTien.setText("");
		txtTienNhan.setText("");
		txtTienThua.setText("");
		groupThanhToan.clearSelection();
		rboTienMat.setSelected(true);
		chkTichDiem.setSelected(false);
		txtSoLuongSP.setText("");
		lblThongBaoHD.setText("");
		txtMaHD.setText("");
		txtNgayLapHD.setText("");
		lanDauThemSPVaoHD = true;
	}

//	Lấy dữ liệu từ bản
	private void layDuLieuSanPhamTuTable() {
		int row = tableSanPham.getSelectedRow();
		if (row != -1) {
			String maSP = tableSanPham.getValueAt(row, 0).toString();
			String tenSP = tableSanPham.getValueAt(row, 1).toString();
			String loaiSP = tableSanPham.getValueAt(row, 2).toString();
			cboLoaiSP.setSelectedItem(loaiSP);
			txtTimMaSP.setText(maSP);
			txtTimTenSP.setText(tenSP);
		}
	}

//	Lấy dữ liệu hoá đơn
	private void layDuLieuHD() {
		int row = tableHoaDon.getSelectedRow();
		if (row != -1) {
			String sanPham = tableHoaDon.getValueAt(row, 0).toString();
			timKiemTenSP(sanPham);
			txtSoLuongSP.requestFocus();
		}

	}

//	Tự phát sinh mã
	public void tuPhatSinhMaHD() {
		String maHD = hoaDonDAO.phatSinhMaHD();
		txtMaHD.setText(maHD);
	}

//	Tự phát sinh ngày lập
	public void tuPhatSinhNgayLapHD() {
		LocalDate today = LocalDate.now();
		DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String formattedDate = today.format(df);
		txtNgayLapHD.setText(formattedDate);
	}

//	Tiền nhận 
	private void capNhatTienNhan() {
		if(rboChuyenKhoan.isSelected() || rboQuetThe.isSelected()) {
			txtTienNhan.setText(txtTongThanhTien.getText());
		}else {
			txtTienNhan.setText("");
		}
	}
	
	
//	Phần logic
	public boolean kiemTraSoLuongTon() {
		String checkSoLuong = "^[1-9][0-9]*$";
		int soLuongLayRa = 0;
		if (!txtSoLuongSP.getText().trim().matches(checkSoLuong)) {
			txtSoLuongSP.requestFocus();
			txtSoLuongSP.selectAll();
			lblThongBaoSP.setText("Số lượng lấy ra phải là số nguyên dương!");
			return false;
		} else {
			lblThongBaoSP.setText("");
			soLuongLayRa = Integer.parseInt(txtSoLuongSP.getText().trim());
		}
		int row = tableSanPham.getSelectedRow();
		if (row != -1) {
			int soLuongTon = Integer.parseInt(tableSanPham.getValueAt(row, 4).toString());
			if (soLuongLayRa > soLuongTon) {
				txtSoLuongSP.requestFocus();
				txtSoLuongSP.selectAll();
				lblThongBaoSP.setText("Số lượng lấy ra không được lớn hơn số lượng tồn!");
				return false;
			}
			lblThongBaoSP.setText("");
		} else {
			lblThongBaoSP.setText("Vui lòng chọn sản phẩm!");
			return false;
		}
		return true;
	}

//	Tìm khách hàng dự trên số điện thoại
	public boolean timKiemKhachHangTheoSDT() {
		// TODO Auto-generated method stub
		String sdt = txtTimSDTKH.getText().trim();
		String checkSDT = "^0[0-9]{9}$";
		if (!sdt.matches(checkSDT)) {
			lblThongBaoHD.setText("Số điện thoại không hợp lệ!");
			txtTimSDTKH.requestFocus();
			txtTimSDTKH.selectAll();
			txtKhachHang.setText(khachHangLe.getTenKH());
			khachHangTim = null;
			return false;
		} else {
			lblThongBaoHD.setText("");
			khachHangTim = khachHangDAO.layKHTheoSDT(sdt);
			if (khachHangTim != null) {
				txtKhachHang.setText(khachHangTim.getTenKH() + " - " + khachHangTim.getSdt());
				return true;
			} else {
				lblThongBaoHD.setText("Khách hàng không tồn tại!");
				txtTimSDTKH.requestFocus();
				txtTimSDTKH.selectAll();
				txtKhachHang.setText(khachHangLe.getTenKH());
				khachHangTim = null;
				return false;
			}
		}
	}

//	Lấy điểm tích luỹ quy đổi giảm giá
	public int layDiemTichLuyQuyDoi() {
		if (chkTichDiem.isSelected()) {
			String sdt = txtTimSDTKH.getText().trim();
			if (khachHangTim != null) {
//				int diemTL = khachHangDAO.layDiemTichLuyVaReset(khachHangTim.getSdt());
				int diemTL = khachHangTim.getDiemTichLuy();
				int giamGia = (diemTL / 100) * 1000;
				return giamGia;
			} else {
				return 0;
			}
		}
		return 0;
	}

//	Kiểm tra data
	public ChiTietHoaDon kiemTraInputSP() {
		if (!kiemTraSoLuongTon()) {
			return null;
		} else {
			int row = tableSanPham.getSelectedRow();
			if (row != -1) {
				String maSP = tableSanPham.getValueAt(row, 0).toString();
				SanPham sp = spDAO.laySanPhamTheoMa(maSP);
				int soLuong = Integer.parseInt(txtSoLuongSP.getText().trim());
				String maHD = txtMaHD.getText().trim();
				if (maHD.equals("")) {
					lblThongBaoSP.setText("Vui lòng tạo hoá đơn trước khi thêm sản phẩm!");
					return null;
				} else {
					lblThongBaoSP.setText("");
					return new ChiTietHoaDon(hoaDonDAO.layHDTheoMa(maHD), sp, soLuong, sp.getGiaBan());
				}
			} else {
				lblThongBaoSP.setText("Vui lòng chọn sản phẩm!");
				return null;
			}
		}

	}

//	Tạo hoá đơn mới
	public void taoHoaDonMoi() {
		String maPH = txtMaHD.getText().trim();
		String ngayLap = txtNgayLapHD.getText().trim();
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate ngayLapHD = LocalDate.parse(ngayLap, dtf);
		String phuongthucTT = "Tiền mặt";
		hoaDonDAO.taoHoaDon(new HoaDon(maPH, taiKhoanDN.getNhanVien(), khachHangLe, ngayLapHD, 0, phuongthucTT));
	}

//	Cập nhật lại hoá đơn
	public void capNhatLaiHoaDon() {
		String maPH = txtMaHD.getText().trim();
		String ngayLap = txtNgayLapHD.getText().trim();
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate ngayLapHD = LocalDate.parse(ngayLap, dtf);
		double tongTien = txtTongTien.getText().equals("") ? 0
				: Double.parseDouble(txtTongTien.getText().replaceAll(",", ""));
		String phuongthucTT = "Tiền mặt";
		if (rboChuyenKhoan.isSelected()) {
			phuongthucTT = "Chuyển khoản";
		} else if (rboQuetThe.isSelected()) {
			phuongthucTT = "Quẹt thẻ";
		}
		if (khachHangTim != null) {
			if (!chkTichDiem.isSelected()) {
				double TongTien = txtTongTien.getText().equals("") ? 0
						: Double.parseDouble(txtTongTien.getText().replaceAll(",", ""));
				int diemTLCongThem = (int) (TongTien / 1000);
				khachHangDAO.capNhatDiemTichLuy(khachHangTim.getSdt(), diemTLCongThem);
				hoaDonDAO.capNhatHoaDon(new HoaDon(maPH, taiKhoanDN.getNhanVien(), khachHangTim, ngayLapHD, tongTien,
						diemTLCongThem, phuongthucTT));
			}else {
				hoaDonDAO.capNhatHoaDon(new HoaDon(maPH, taiKhoanDN.getNhanVien(), khachHangTim, ngayLapHD, tongTien,
						phuongthucTT));
			}
		} else {
			hoaDonDAO.capNhatHoaDon(
					new HoaDon(maPH, taiKhoanDN.getNhanVien(), khachHangLe, ngayLapHD, tongTien, phuongthucTT));
		}

	}

//	Cập nhật lại số lượng tồn
	private void capNhatLaiSLTon() {
		// TODO Auto-generated method stub
		String maHD = txtMaHD.getText().trim();
		dsCTHD = chiTietHoaDonDAO.docCTHDTheoMaHD(maHD);
		for (ChiTietHoaDon cthd : dsCTHD) {
			SanPham sp = cthd.getSanPham();
			int soLuongTonHienTai = sp.getSoLuongTon();
			int soLuongBan = cthd.getSoLuong();
			int soLuongTonMoi = soLuongTonHienTai - soLuongBan;
			sp.setSoLuongTon(soLuongTonMoi);
			spDAO.updateSanPham(sp);
		}

	}

//	Kiểm tra tiền nhận
	private boolean kiemTraTienNhan() {
		String checkSoTien = "^[0-9]{1,}$";
		String tienNhan = txtTienNhan.getText().trim().replaceAll(",", "");
		if (!tienNhan.matches(checkSoTien)) {
			lblThongBaoHD.setText("Tiền nhận không hợp lệ!");
			txtTienNhan.requestFocus();
			txtTienNhan.selectAll();
			return false;
		} else {
			lblThongBaoHD.setText("");
		}
		double tienNhanDuoc = Double.parseDouble(tienNhan);
		double thanhTien = txtTongThanhTien.getText().equals("") ? 0
				: Double.parseDouble(txtTongThanhTien.getText().replaceAll(",", ""));
		if (tienNhanDuoc < thanhTien) {
			lblThongBaoHD.setText("Tiền nhận không đủ để thanh toán!");
			txtTienNhan.requestFocus();
			txtTienNhan.selectAll();
			return false;
		} else {
			lblThongBaoHD.setText("");
			double tienThua = tienNhanDuoc - thanhTien;
			DecimalFormat df = new DecimalFormat("#,###");
			txtTienThua.setText(df.format(tienThua));
			return true;
		}
	}
//	Xử lý sự kiện nút

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		Object o = e.getSource();
		if (o.equals(btnLocSP)) {
			refreshTableHoaDonLoaiSP();
		} else if (o.equals(btnLamMoiTim)) {
			lamMoiDLSP();
		} else if (o.equals(txtTimMaSP)) {
			String maSP = txtTimMaSP.getText().trim();
			if (!maSP.equals("")) {
				timKiemTheoMaSP(maSP);
			} else {
				lamMoiDLSP();
			}
		} else if (o.equals(txtTimTenSP)) {
			String tenSP = txtTimTenSP.getText().trim();
			if (!tenSP.equals("")) {
				timKiemTenSP(tenSP);
			} else {
				lamMoiDLSP();
			}
		} else if (o.equals(btnNhapSoLuongSP)) {
			if (lanDauThemSPVaoHD) {
				taoHoaDonMoi();
				lanDauThemSPVaoHD = false;
			}
			ChiTietHoaDon cthd = kiemTraInputSP();
			if (cthd != null) {
				chiTietHoaDonDAO.taoChiTietHD(cthd);
				refreshTableHoaDonSanPham();
				lamMoiDLSP();
			}
		} else if (o.equals(btnTimSDTKH)) {
			if (timKiemKhachHangTheoSDT()) {
				refreshTableHoaDonSanPham();
			}

		} else if (o.equals(btnTaoHD)) {
			// Xử lý tạo hoá đơn
			lamMoiTaoHD();
			lamMoiDLSP();
			tuPhatSinhMaHD();
			tuPhatSinhNgayLapHD();
			lblNhanVien.setText("Nhân viên: " + taiKhoanDN.getNhanVien().getTenNV());
		} else if (o.equals(btnHuyHD)) {
			// Xử lý làm mới hoá đơn
			hoaDonDAO.xoaHoaDon(txtMaHD.getText().trim());
			lamMoiTaoHD();
			lamMoiDLSP();
			lblNhanVien.setText("Nhân viên: ");
		} else if (o.equals(btnThanhToan)) {
			// Xử lý thanh toán
			if (kiemTraTienNhan()) {
				double giamGia = txtGiamGia.getText().equals("") ? 0 : Double.parseDouble(txtGiamGia.getText().replaceAll(",", ""));
				if (khachHangTim != null && chkTichDiem.isSelected() && giamGia > 0) {
					int soDiemBiTru =(int) (giamGia / 1000) * 100;
					khachHangDAO.truDiemTichLuy(khachHangTim.getSdt(), soDiemBiTru);
				}
				capNhatLaiHoaDon();
				capNhatLaiSLTon();
				JOptionPane.showMessageDialog(this, "Thanh toán hoá đơn thành công!");
				lamMoiTaoHD();
				lamMoiDLSP();
				lblNhanVien.setText("Nhân viên: ");
			}
		} else if (o.equals(btnSuaSL)) {
			ChiTietHoaDon cthd = kiemTraInputSP();
			if (cthd != null) {
				chiTietHoaDonDAO.capNhatCTHD(cthd);
				refreshTableHoaDonSanPham();
				lamMoiDLSP();
			}
		} else if (o.equals(btnXoaSP)) {
			int row = tableHoaDon.getSelectedRow();
			if (row != -1) {
				String tenSP = tableHoaDon.getValueAt(row, 0).toString();
				timKiemTenSP(tenSP);
				String maHD = txtMaHD.getText().trim();
				String maSP = txtTimMaSP.getText().trim();
				int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xoá sản phẩm này khỏi hoá đơn?",
						"Xác nhận xoá", JOptionPane.YES_NO_OPTION);
				if (confirm == JOptionPane.YES_OPTION) {
					chiTietHoaDonDAO.xoaCTHD(maHD, maSP);
					refreshTableHoaDonSanPham();
					lamMoiDLSP();
				}

			}
		} else if (o.equals(chkTichDiem)) {
			if (khachHangTim != null) {
				refreshTableHoaDonSanPham();
			} else {
				chkTichDiem.setSelected(false);
				lblThongBaoHD.setText("Không có khách hàng!");
			}
		} else if (o.equals(btnThemKH)) {
			new ThemKhachHang_GUI().setVisible(true);
		}else if(o.equals(rboChuyenKhoan)||o.equals(rboTienMat)||o.equals(rboQuetThe)) {
			capNhatTienNhan();
		}
	}

	// Xử lý sự kiện chuột
	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		Object o = e.getSource();
		if (o.equals(tableSanPham)) {
			layDuLieuSanPhamTuTable();
		} else if (o.equals(tableHoaDon)) {
			layDuLieuHD();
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

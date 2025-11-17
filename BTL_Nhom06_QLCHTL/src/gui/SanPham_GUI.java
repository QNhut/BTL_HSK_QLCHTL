package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import common.UIStyle;
import connectDB.connectDB;
import dao.LoaiSanPham_DAO;
import dao.NhaCungCap_DAO;
import dao.SanPham_DAO;
import entity.LoaiSanPham;
import entity.NhaCungCap;
import entity.SanPham;

public class SanPham_GUI extends JPanel implements ActionListener, MouseListener {
//	Phần sản phẩm
	private JPanel pMainSanPham, pThongTinSP, pHinhSP, pTimSP, pCenterTTSP, pNutSP, pAnh, pChonAnh, pTitle, pNhapHangSP,
			pThongBaoCheck;
	private Box bInputSP, bKhung1, bKhung2, bKhung3, bKhung4;
//	Phẩn nhập thông tin
	private JLabel lblMaSP, lblTenSP, lblNhaCungCap, lblGiaBan, lblSoLuong, lblHanSuaDung, lblDonVi, lblLoaiSP,
			lblTrangThai, lblAnh, lblTimMaSP, lblTimTenSP, lblTimLoaiSP, lblTitle, lblThongBaoCheck, lblTimTrangThai;
	private JTextField txtMaSP, txtTenSP, txtGiaBan, txtSoLuong, txtTimMaSP, txtTimTenSP, txtTrangThai;
	private JComboBox<String> cboLoaiSP, cboNhaCungCap, cboDonVi, cboTrangThai, cboTimLoaiSP, cboHanSuaDung;
	private JButton btnThemSP, btnLamMoi, btnXoaSP, btnSuaSP, btnChonAnh, btnNCC, btnLuuSP;
	private String[] donVi = { "-- Đơn vị --", "Chai", "Lon", "Hộp", "Gói", "Thùng", "Cái", "Kg" };
	private String[] trangThai = { "-- Tất cả trạng thái --", "Còn hàng", "Hết hàng", "Sắp hết hàng" };
	private String[] hanSD = { "-- Hạn sử dụng --", "1 tháng", "3 tháng", "6 tháng", "9 tháng", "12 tháng" };

//	Phần table 
	private String[] columnsSP = { "Mã sản phầm", "Tên sản phẩm", "Loại sản phẩm", "Giá bán", "Số lượng", "Đơn vị",
			"Nhà cung cấp", "Hạn sửa dụng", "Trạng thái" };
	private JTable tableSP;
	private DefaultTableModel tableModelSP;
	private TableRowSorter<DefaultTableModel> sortedSP;
	private JScrollPane slpTableSP;
	private boolean isResetting = false;

//	Phần dữ liệu
	private NhaCungCap_DAO nccDAO = new NhaCungCap_DAO();
	private ArrayList<NhaCungCap> dsNCC;
	private SanPham_DAO spDAO = new SanPham_DAO();
	private ArrayList<LoaiSanPham> dsLoaiSP;
	private LoaiSanPham_DAO lspDAO = new LoaiSanPham_DAO();
	private ArrayList<SanPham> dsSP;

//	Phần nút thêm
	private String tenAnhThem = "";

	public SanPham_GUI() {
		setLayout(new BorderLayout());
//	    Phần Main: Phần Title Main
		add(pTitle = new JPanel(), BorderLayout.NORTH);
//		pTitleTHD.setBorder(BorderFactory.createEmptyBorder(0,0,10,0));
		pTitle.add(lblTitle = new JLabel("Sản phẩm", JLabel.CENTER));
		lblTitle.setFont(UIStyle.FONT_TITLE_CHUNG);
		lblTitle.setForeground(UIStyle.COLOR_TITLE_CHUNG);

//		Phần Main: Phần Center sản phẩm
		add(pMainSanPham = new JPanel(), BorderLayout.CENTER);
		pMainSanPham.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
		pMainSanPham.setLayout(new BoxLayout(pMainSanPham, BoxLayout.Y_AXIS));

//		Phần thông tin sản phẩm nằm ở trên
		pMainSanPham.add(pThongTinSP = new JPanel(new BorderLayout()));

//		Phần thông tin hình ảnh
		pThongTinSP.add(pHinhSP = new JPanel(new BorderLayout()), BorderLayout.WEST);
		pHinhSP.setBackground(Color.red);
		pHinhSP.setPreferredSize(new Dimension(350, 0));

		pHinhSP.add(pAnh = new JPanel(new BorderLayout()), BorderLayout.CENTER);
		pAnh.setBorder(BorderFactory.createEmptyBorder(10, 80, 15, 80));
		pAnh.add(lblAnh = new JLabel(), BorderLayout.CENTER);

		lblAnh.setPreferredSize(new Dimension(200, 200));
		lblAnh.setOpaque(true);
		lblAnh.setBackground(Color.LIGHT_GRAY);
		lblAnh.setHorizontalAlignment(SwingConstants.CENTER);
		lblAnh.setBorder(BorderFactory.createLineBorder(Color.GRAY));

		pHinhSP.add(pChonAnh = new JPanel(), BorderLayout.SOUTH);
		pChonAnh.add(btnChonAnh = new JButton("Chọn ảnh"));
		btnChonAnh.setFont(UIStyle.FONT_CHU);

//		Phần nội dung input sản phẩm
		pThongTinSP.add(pCenterTTSP = new JPanel(new BorderLayout()), BorderLayout.CENTER);

		TitledBorder titleTT = new TitledBorder("Thông tin: ");
		titleTT.setTitleFont(UIStyle.FONT_CHU);
		pCenterTTSP.setBorder(titleTT);
//		Phần khung Input thông tin
		pCenterTTSP.add(bInputSP = new Box(BoxLayout.Y_AXIS), BorderLayout.CENTER);

		bInputSP.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

//		Khung 1: Phần mã + tên sản phẩm
		bInputSP.add(bKhung1 = new Box(BoxLayout.X_AXIS));
		bKhung1.add(lblMaSP = new JLabel("Mã sản phẩm: "));
		bKhung1.add(txtMaSP = new JTextField(10));
		bKhung1.add(Box.createHorizontalStrut(50));
		bKhung1.add(lblTenSP = new JLabel("Tên sản phẩm: "));
		bKhung1.add(txtTenSP = new JTextField(10));
		bInputSP.add(Box.createVerticalStrut(10));

		lblMaSP.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		lblTenSP.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		txtMaSP.setPreferredSize(UIStyle.KICHTHUOC_TEXT);
		txtTenSP.setPreferredSize(UIStyle.KICHTHUOC_TEXT);

		lblMaSP.setFont(UIStyle.FONT_CHU);
		lblTenSP.setFont(UIStyle.FONT_CHU);
		txtMaSP.setFont(UIStyle.FONT_CHU);
		txtTenSP.setFont(UIStyle.FONT_CHU);

//		Khung 2: Phần nhà cung cấp + loại sản phẩm
		bInputSP.add(bKhung2 = new Box(BoxLayout.X_AXIS));
		bKhung2.add(lblNhaCungCap = new JLabel("Nhà cung cấp: "));
		bKhung2.add(cboNhaCungCap = new JComboBox<String>());
		bKhung2.add(Box.createHorizontalStrut(50));
		bKhung2.add(lblLoaiSP = new JLabel("Loại sản phẩm: "));
		bKhung2.add(cboLoaiSP = new JComboBox<String>());
		bInputSP.add(Box.createVerticalStrut(10));

		lblNhaCungCap.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		lblLoaiSP.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		cboNhaCungCap.setPreferredSize(new Dimension(345, 30));
		cboLoaiSP.setPreferredSize(new Dimension(345, 30));

		lblNhaCungCap.setFont(UIStyle.FONT_CHU);
		lblLoaiSP.setFont(UIStyle.FONT_CHU);
		cboNhaCungCap.setFont(UIStyle.FONT_CHU);
		cboLoaiSP.setFont(UIStyle.FONT_CHU);

//		Khung 3: Phần giá nhập + giá bán
		bInputSP.add(bKhung3 = new Box(BoxLayout.X_AXIS));

		bKhung3.add(lblGiaBan = new JLabel("Giá bán: "));
		bKhung3.add(txtGiaBan = new JTextField(10));
		bKhung3.add(Box.createHorizontalStrut(50));
		bKhung3.add(lblHanSuaDung = new JLabel("Hạn sử dụng: "));
		bKhung3.add(cboHanSuaDung = new JComboBox<String>(hanSD));
		bInputSP.add(Box.createVerticalStrut(10));

		lblGiaBan.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		txtGiaBan.setPreferredSize(UIStyle.KICHTHUOC_TEXT);
		lblGiaBan.setFont(UIStyle.FONT_CHU);
		txtGiaBan.setFont(UIStyle.FONT_CHU);

		lblHanSuaDung.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		cboHanSuaDung.setPreferredSize(new Dimension(360, 30));
		lblHanSuaDung.setFont(UIStyle.FONT_CHU);
		cboHanSuaDung.setFont(UIStyle.FONT_CHU);

//		Khung 4: Phần số lượng + đơn vị + trạng thái
		bInputSP.add(bKhung4 = new Box(BoxLayout.X_AXIS));
		bKhung4.add(lblSoLuong = new JLabel("Số lượng: "));
		bKhung4.add(txtSoLuong = new JTextField(4));
		bKhung4.add(Box.createHorizontalStrut(10));
		bKhung4.add(lblDonVi = new JLabel("Đơn vị: "));
		bKhung4.add(cboDonVi = new JComboBox<String>(donVi));
		bKhung4.add(Box.createHorizontalStrut(50));
		bKhung4.add(lblTrangThai = new JLabel("Trạng thái: "));
//		bKhung4.add(cboTrangThai = new JComboBox<String>(trangThai));
		bKhung4.add(txtTrangThai = new JTextField(20));
		bInputSP.add(Box.createVerticalStrut(10));

		lblSoLuong.setFont(UIStyle.FONT_CHU);
		txtSoLuong.setFont(UIStyle.FONT_CHU);
		lblDonVi.setFont(UIStyle.FONT_CHU);
		cboDonVi.setFont(UIStyle.FONT_CHU);
		lblTrangThai.setFont(UIStyle.FONT_CHU);
		txtTrangThai.setFont(UIStyle.FONT_CHU);
		txtTrangThai.setEditable(false);
//		cboTrangThai.setFont(UIStyle.FONT_CHU);

		lblSoLuong.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		lblDonVi.setPreferredSize(new Dimension(70, 30));
		lblTrangThai.setPreferredSize(UIStyle.KICHTHUOC_LABLE);

		txtSoLuong.setPreferredSize(new Dimension(70, 30));
//		txtTrangThai.setPreferredSize(new Dimension(360, 30));
		cboDonVi.setPreferredSize(new Dimension(140, 30));
//		cboTrangThai.setPreferredSize(new Dimension(360, 30));
//		Phần thông báo lỗi
		bInputSP.add(pThongBaoCheck = new JPanel(new FlowLayout(FlowLayout.LEFT)));
		pThongBaoCheck.add(lblThongBaoCheck = new JLabel(""));
		lblThongBaoCheck.setFont(UIStyle.FONT_CHU);
		lblThongBaoCheck.setForeground(Color.RED);

//		Phần nhập sản phẩm
		pThongTinSP.add(pNhapHangSP = new JPanel(new FlowLayout(FlowLayout.RIGHT)), BorderLayout.NORTH);
		pNhapHangSP.add(btnNCC = new JButton("Nhà cung cấp"));
//		pNhapHangSP.add(btnNhapHang = new JButton("Nhập hàng"));
//		pNhapHangSP.add(btnXemLSNH = new JButton("Lịch sử nhập hàng"));

		btnNCC.setFont(UIStyle.FONT_CHU);
//		btnNhapHang.setFont(UIStyle.FONT_CHU);
//		btnXemLSNH.setFont(UIStyle.FONT_CHU);

//		Phần Button : Sản phẩm
		pCenterTTSP.add(pNutSP = new JPanel(), BorderLayout.SOUTH);
		pNutSP.add(btnThemSP = new JButton("Thêm"));
		pNutSP.add(Box.createHorizontalStrut(20));
		pNutSP.add(btnLuuSP = new JButton("Lưu"));
		pNutSP.add(Box.createHorizontalStrut(20));
		pNutSP.add(btnSuaSP = new JButton("Sửa"));
		pNutSP.add(Box.createHorizontalStrut(20));
		pNutSP.add(btnXoaSP = new JButton("Xoá"));
		pNutSP.add(Box.createHorizontalStrut(20));
		pNutSP.add(btnLamMoi = new JButton("Làm mới"));

		btnThemSP.setFont(UIStyle.FONT_CHU);
		btnLuuSP.setFont(UIStyle.FONT_CHU);
		btnSuaSP.setFont(UIStyle.FONT_CHU);
		btnXoaSP.setFont(UIStyle.FONT_CHU);
		btnLamMoi.setFont(UIStyle.FONT_CHU);

		btnThemSP.setPreferredSize(UIStyle.KICHTHUOC_BUTTON);
		btnLuuSP.setPreferredSize(UIStyle.KICHTHUOC_BUTTON);
		btnSuaSP.setPreferredSize(UIStyle.KICHTHUOC_BUTTON);
		btnXoaSP.setPreferredSize(UIStyle.KICHTHUOC_BUTTON);
		btnLamMoi.setPreferredSize(UIStyle.KICHTHUOC_BUTTON);
//		Khoảng trăng
		pMainSanPham.add(Box.createVerticalStrut(30));
//		Phần tìm kiếm
		pMainSanPham.add(pTimSP = new JPanel());
		TitledBorder tltTimSP = new TitledBorder("Tìm kiếm: ");
		tltTimSP.setTitleFont(UIStyle.FONT_CHU);
		pTimSP.setBorder(tltTimSP);
		pTimSP.add(lblTimMaSP = new JLabel("Mã sản phẩm:"));
		pTimSP.add(txtTimMaSP = new JTextField(13));
		pTimSP.add(Box.createHorizontalStrut(10));
		pTimSP.add(lblTimTenSP = new JLabel("Tên sản phẩm:"));
		pTimSP.add(txtTimTenSP = new JTextField(13));
		pTimSP.add(Box.createHorizontalStrut(10));
		pTimSP.add(lblTimLoaiSP = new JLabel("Loại sản phẩm:"));
		pTimSP.add(cboTimLoaiSP = new JComboBox<String>());
		pTimSP.add(Box.createHorizontalStrut(15));
		pTimSP.add(lblTimTrangThai = new JLabel("Trạng thái:"));
		pTimSP.add(cboTrangThai = new JComboBox<String>(trangThai));

		txtTimMaSP.setFont(UIStyle.FONT_CHU);
		txtTimTenSP.setFont(UIStyle.FONT_CHU);
		cboTimLoaiSP.setFont(UIStyle.FONT_CHU);
		cboTrangThai.setFont(UIStyle.FONT_CHU);

		lblTimMaSP.setFont(UIStyle.FONT_CHU);
		lblTimTenSP.setFont(UIStyle.FONT_CHU);
		lblTimLoaiSP.setFont(UIStyle.FONT_CHU);
		lblTimTrangThai.setFont(UIStyle.FONT_CHU);

		lblTimMaSP.setPreferredSize(UIStyle.KICHTHUOC_LABLE_TIM);
		lblTimTenSP.setPreferredSize(UIStyle.KICHTHUOC_LABLE_TIM);
		lblTimLoaiSP.setPreferredSize(UIStyle.KICHTHUOC_LABLE_TIM);
		lblTimTrangThai.setPreferredSize(UIStyle.KICHTHUOC_LABLE_TIM);

		txtTimMaSP.setPreferredSize(UIStyle.KICHTHUOC_TEXT);
		txtTimTenSP.setPreferredSize(UIStyle.KICHTHUOC_TEXT);
		cboTimLoaiSP.setPreferredSize(new Dimension(230, 30));
		cboTrangThai.setPreferredSize(new Dimension(200, 30));

//		Phẩn Table
		tableModelSP = new DefaultTableModel(columnsSP, 0) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		tableSP = new JTable(tableModelSP);
		tableSP.setRowHeight(30);

		sortedSP = new TableRowSorter<>(tableModelSP);
		tableSP.setRowSorter(sortedSP);

//		JScrollPane
		slpTableSP = new JScrollPane(tableSP);
		slpTableSP.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
		pMainSanPham.add(Box.createVerticalStrut(20));
		pMainSanPham.add(slpTableSP);
		pMainSanPham.add(Box.createVerticalStrut(10));

//		Xử lý nút
		btnNCC.addActionListener(this);
		btnChonAnh.addActionListener(this);
		btnLamMoi.addActionListener(this);
		btnThemSP.addActionListener(this);
		btnLuuSP.addActionListener(this);
		btnSuaSP.addActionListener(this);
		btnXoaSP.addActionListener(this);
//	    Tìm kiếm sản phẩm
		txtTimMaSP.addActionListener(this);
		txtTimTenSP.addActionListener(this);
		cboTimLoaiSP.addActionListener(this);
		cboTrangThai.addActionListener(this);

//		Xử lý dữ liệu
		txtMaSP.setEditable(false);
		updateCboNCC();
		tableSP.addMouseListener(this);
		connectDB.getInstance().connect();
		refreshTableSP();
		updateCboLoaiSP();

	}

	public void resetAll() {
		lamMoi();
		refreshTableSP();
		cboTrangThai.setSelectedIndex(0);
		cboTimLoaiSP.setSelectedIndex(0);
		lblThongBaoCheck.setText("");

	}

	private void refreshTableTrangThai() {
		// TODO Auto-generated method stub
		if (cboTrangThai.getSelectedIndex() == 0) {
			refreshTableLoaiSP();
		} else {
			tableModelSP.setRowCount(0);
			for (SanPham sp : dsSP) {
				if (sp.getTrangThai().equalsIgnoreCase(cboTrangThai.getSelectedItem().toString())) {
					tableModelSP.addRow(sp.addRowTable());
				}
			}
		}
	}

	public void refreshTableLoaiSP() {
		// TODO Auto-generated method stub
		if (cboTimLoaiSP.getSelectedIndex() == 0) {
			refreshTableSP();
		} else {
			dsLoaiSP = lspDAO.docTuBangLoaiSP();
			String maLoaiSP = dsLoaiSP.get(cboTimLoaiSP.getSelectedIndex() - 1).getMaLoaiSP();
			dsSP = spDAO.layDanhSachSanPhamTheoLoai(maLoaiSP);
			tableModelSP.setRowCount(0);
			for (SanPham sp : dsSP) {
				tableModelSP.addRow(sp.addRowTable());
			}
		}
	}

	private SanPham checkInputSP() {
		// TODO Auto-generated method stub
		String checkMaSP = "^SP\\d{3}$";
		String checkTenSP = "^(?!.*  )[a-zA-Z0-9à-ỹ\\s]+$";
		String checkGiaBan = "^\\d{1,9}(\\.\\d{1,2})?$";

		String maSP = txtMaSP.getText().trim();
		if (maSP.isEmpty()) {
			lblThongBaoCheck.setText("Vui lòng nhập mã sản phẩm!");
			txtMaSP.requestFocus();
			txtMaSP.selectAll();
			return null;
		} else if (!maSP.matches(checkMaSP)) {
			lblThongBaoCheck.setText("Mã sản phẩm phải đúng định dạng SPxxx (x là số)!");
			txtMaSP.requestFocus();
			txtMaSP.selectAll();
			return null;
		} else {
			lblThongBaoCheck.setText("");
		}

		String tenSP = txtTenSP.getText().trim();
		if (tenSP.isEmpty()) {
			lblThongBaoCheck.setText("Vui lòng nhập tên sản phẩm!");
			txtTenSP.requestFocus();
			txtTenSP.selectAll();
			return null;
		} else if (!tenSP.matches(checkTenSP)) {
			lblThongBaoCheck.setText("Tên sản phẩm không được chứa ký tự đặc biệt hoặc khoảng trắng liên tiếp!");
			txtTenSP.requestFocus();
			txtTenSP.selectAll();
			return null;
		} else {
			lblThongBaoCheck.setText("");
		}

		if (cboNhaCungCap.getSelectedIndex() == 0) {
			lblThongBaoCheck.setText("Vui lòng chọn nhà cung cấp!");
			cboNhaCungCap.requestFocus();
			return null;
		} else {
			lblThongBaoCheck.setText("");
		}

//		Lấy mã nhà cung cấp
		String maNCC = dsNCC.get(cboNhaCungCap.getSelectedIndex() - 1).getMaNCC();
		NhaCungCap ncc = new NhaCungCap(maNCC, cboNhaCungCap.getSelectedItem().toString());

		if (cboLoaiSP.getSelectedIndex() == 0) {
			lblThongBaoCheck.setText("Vui lòng chọn loại sản phẩm!");
			cboLoaiSP.requestFocus();
			return null;
		} else {
			lblThongBaoCheck.setText("");
		}
//		Lấy mã loại sản phẩm
		String maLoaiSP = dsLoaiSP.get(cboLoaiSP.getSelectedIndex() - 1).getMaLoaiSP();
		LoaiSanPham lsp = new LoaiSanPham(maLoaiSP, cboLoaiSP.getSelectedItem().toString());

		String giaBanStr = txtGiaBan.getText().trim().replaceAll(",", "");
		if (giaBanStr.isEmpty()) {
			lblThongBaoCheck.setText("Vui lòng nhập giá bán!");
			txtGiaBan.requestFocus();
			txtGiaBan.selectAll();
			return null;
		} else if (!giaBanStr.matches(checkGiaBan)) {
			lblThongBaoCheck.setText("Giá bán không hợp lệ! (Tối đa 9 chữ số, 2 chữ số thập phân)");
			txtGiaBan.requestFocus();
			txtGiaBan.selectAll();
			return null;
		} else if (Double.parseDouble(giaBanStr) <= 0) {
			lblThongBaoCheck.setText("Giá bán phải lớn hơn 0!");
			txtGiaBan.requestFocus();
			txtGiaBan.selectAll();
			return null;
		} else {
			lblThongBaoCheck.setText("");
		}

		String soLuongStr = txtSoLuong.getText().trim();
		int soLuong = 0;
		if (!soLuongStr.isEmpty()) {
			try {
				soLuong = Integer.parseInt(soLuongStr);
				if (soLuong < 0) {
					lblThongBaoCheck.setText("Số lượng không được âm!");
					txtSoLuong.requestFocus();
					txtSoLuong.selectAll();
					return null;
				}
			} catch (NumberFormatException e) {
				lblThongBaoCheck.setText("Số lượng phải là số nguyên!");
				txtSoLuong.requestFocus();
				txtSoLuong.selectAll();
				return null;
			}
		} else {
			lblThongBaoCheck.setText("");
		}

		if (cboDonVi.getSelectedIndex() == 0) {
			lblThongBaoCheck.setText("Vui lòng chọn đơn vị tính!");
			cboDonVi.requestFocus();
			return null;
		} else {
			lblThongBaoCheck.setText("");
		}
		String donVi = cboDonVi.getSelectedItem().toString();

		String hanSD = "";
		if (cboHanSuaDung.getSelectedIndex() != 0) {
			hanSD = cboHanSuaDung.getSelectedItem().toString();
		}

		tenAnhThem = lblAnh.getToolTipText() != null ? lblAnh.getToolTipText() : "";
		return new SanPham(maSP, tenSP, ncc, lsp, Double.parseDouble(giaBanStr), soLuong, donVi, hanSD, tenAnhThem);
	}

	private void lamMoi() {
		// TODO Auto-generated method stub
		txtMaSP.setText("");
		txtTenSP.setText("");
		cboLoaiSP.setSelectedIndex(0);
		txtGiaBan.setText("");
		txtSoLuong.setText("");
		cboDonVi.setSelectedIndex(0);
		cboNhaCungCap.setSelectedIndex(0);
		cboHanSuaDung.setSelectedIndex(0);
		txtTrangThai.setText("");
		lblThongBaoCheck.setText("");
		lblAnh.setIcon(null);
		txtMaSP.requestFocus();
		txtMaSP.setEditable(false);
	}

	private void updateCboLoaiSP() {
		// TODO Auto-generated method stub
		cboLoaiSP.removeAllItems();
		cboLoaiSP.addItem("-- Chọn loại sản phẩm --");
		cboTimLoaiSP.removeAllItems();
		cboTimLoaiSP.addItem("-- Tất cả loại sản phẩm --");
		dsLoaiSP = lspDAO.docTuBangLoaiSP();
		for (LoaiSanPham lsp : dsLoaiSP) {
			cboLoaiSP.addItem(lsp.getTenLoaiSP());
			cboTimLoaiSP.addItem(lsp.getTenLoaiSP());
		}

	}

	private void refreshTableSP() {
		// TODO Auto-generated method stub
		tableModelSP.setRowCount(0);
		dsSP = spDAO.docTuBangSanPham();
		for (SanPham sp : dsSP) {
			tableModelSP.addRow(sp.addRowTable());
		}
	}

	public void updateCboNCC() {
		// TODO Auto-generated method stub
		cboNhaCungCap.removeAllItems();
		cboNhaCungCap.addItem("-- Chọn nhà cung cấp --");
		dsNCC = nccDAO.docTuBangNCC();
		for (NhaCungCap ncc : dsNCC) {
			cboNhaCungCap.addItem(ncc.getTenNCC());
		}
	}

	private void updateHinhAnh(String nameImage) {
		ImageIcon icon = new ImageIcon("image/sanPham/" + nameImage);
		Image img = icon.getImage().getScaledInstance(lblAnh.getWidth(), lblAnh.getHeight(), Image.SCALE_SMOOTH);
		lblAnh.setIcon(new ImageIcon(img));
		lblAnh.setToolTipText(nameImage);
	}

	private void chonAnh() {
		FileDialog dialog = new FileDialog((Frame) null, "Chọn ảnh sản phẩm", FileDialog.LOAD);
		dialog.setVisible(true);

		String dir = dialog.getDirectory();
		String file = dialog.getFile();
		if (file != null) {
			File selectedFile = new File(dir, file);
			tenAnhThem = selectedFile.getName();

			File destDir = new File("image/sanPham");
			if (!destDir.exists())
				destDir.mkdirs();

			File destFile = new File(destDir, tenAnhThem);
			try {
				Files.copy(selectedFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
				updateHinhAnh(tenAnhThem);
				JOptionPane.showMessageDialog(this, "Đã chọn ảnh: " + tenAnhThem);
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

//	Lấy thông tin sản phẩm từ table
	public void layThongTinSP() {
		// TODO Auto-generated method stub
		int row = tableSP.getSelectedRow();
		if (row != -1) {
			txtMaSP.setText(tableSP.getValueAt(row, 0).toString());
			txtTenSP.setText(tableSP.getValueAt(row, 1).toString());
			cboLoaiSP.setSelectedItem(tableSP.getValueAt(row, 2).toString());
			txtGiaBan.setText(tableSP.getValueAt(row, 3).toString());
			txtSoLuong.setText(tableSP.getValueAt(row, 4).toString());
			cboDonVi.setSelectedItem(tableSP.getValueAt(row, 5).toString());
			cboNhaCungCap.setSelectedItem(tableSP.getValueAt(row, 6).toString());
			cboHanSuaDung.setSelectedItem(tableSP.getValueAt(row, 7).toString());
//			cboTrangThai.setSelectedItem(tableSP.getValueAt(row, 8).toString());
			txtTrangThai.setText(tableSP.getValueAt(row, 8).toString());
			updateHinhAnh(spDAO.layHinhAnh(txtMaSP.getText().trim()));
		}
	}

//	Tìm kiếm tên sản phẩm
	public void timKiemTenSP(String tenSP) {
		for (int i = 0; i < tableSP.getRowCount(); i++) {
			String tenSPT = tableSP.getValueAt(i, 1).toString().toLowerCase();
			if (tenSPT.contains(tenSP.toLowerCase())) {
				highlightDong(i);
				return;
			}
		}
		tableSP.clearSelection();
		lamMoi();
		txtTimTenSP.requestFocus();
		txtTimTenSP.selectAll();
	}

//	Tìm kiếm mã sản phẩm
	public void timKiemMaSP(String maSP) {
		for (int i = 0; i < tableSP.getRowCount(); i++) {
			if (tableSP.getValueAt(i, 0).toString().equalsIgnoreCase(maSP)) {
				highlightDong(i);
				return;
			}
		}
		tableSP.clearSelection();
		lamMoi();
		txtTimMaSP.requestFocus();
		txtTimMaSP.selectAll();
	}

//	Highlight tìm kiếm mã và tên sản phẩm
	public void highlightDong(int index) {
		if (index >= 0 && index < tableSP.getRowCount()) {
			tableSP.setRowSelectionInterval(index, index);
			tableSP.scrollRectToVisible(new Rectangle(tableSP.getCellRect(index, 0, true)));
			layThongTinSP();
		}
	}
	
// Lưu sản phẩm
	private void luuSP() {
		// TODO Auto-generated method stub
		SanPham sp_new = checkInputSP();
		if (sp_new != null) {
			if (spDAO.kiemTraMaSP(sp_new.getMaSP())) {
				lblThongBaoCheck.setText("Mã sản phẩm đã tồn tại!");
				txtMaSP.requestFocus();
			} else {
				if (spDAO.themSanPham(sp_new)) {
					JOptionPane.showMessageDialog(this, "Thêm sản phẩm thành công!");
					refreshTableSP();
					lamMoi();
				} else {
					JOptionPane.showMessageDialog(this, "Thêm sản phẩm không thành công!");
				}
			}
		}
	}

//	Xoá sản phẩm
	private void xoaSP() {
		// TODO Auto-generated method stub
		int selectedRow = tableSP.getSelectedRow();
		if (selectedRow == -1) {
			JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm cần xoá!");
		} else {
			String maSP = tableSP.getValueAt(selectedRow, 0).toString();
			String tenSP = tableSP.getValueAt(selectedRow, 1).toString();
			int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn xoá sản phẩm " + tenSP + " không?",
					"Xác nhận xoá", JOptionPane.YES_NO_OPTION);
			if (confirm == JOptionPane.YES_OPTION) {
				if (spDAO.xoaSanPham(maSP)) {
					JOptionPane.showMessageDialog(this, "Xoá sản phẩm thành công!");
					refreshTableSP();
					lamMoi();
				} else {
					JOptionPane.showMessageDialog(this, "Xoá sản phẩm không thành công!");
				}
			}
		}
	}

//	Sưa thông tin sản phẩm
	private void suaSP() {
		// TODO Auto-generated method stub
		int selectedRow = tableSP.getSelectedRow();
		if (selectedRow == -1) {
			JOptionPane.showMessageDialog(this, "Vui lòng chọn nhà cung cấp cần sửa!");
		}
		SanPham sp_update = checkInputSP();
		if (sp_update != null) {
			if (spDAO.updateSanPham(sp_update)) {
				JOptionPane.showMessageDialog(this, "Sửa sản phẩm thành công!");
				refreshTableSP();
				lamMoi();
			} else {
				JOptionPane.showMessageDialog(this, "Sửa sản phẩm không thành công!");
			}
		}
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub

		Object o = e.getSource();
		if (o.equals(btnNCC)) {
			SwingUtilities.invokeLater(() -> new NhaCungCap_GUI(this).setVisible(true));
		} else if (o.equals(btnChonAnh)) {
			chonAnh();
		} else if (o.equals(btnLamMoi)) {
			lamMoi();
		} else if (o.equals(btnThemSP)) {
			lamMoi();
			txtMaSP.setEditable(true);
			txtTenSP.requestFocus();
			txtMaSP.setText(spDAO.phatSinhMaSP());
		} else if (o.equals(btnLuuSP)) {
			luuSP();
		} else if (o.equals(btnSuaSP)) {
			suaSP();
		} else if (o.equals(btnXoaSP)) {
			xoaSP();
		} else if (o.equals(txtTimMaSP)) {
			lamMoi();
			String maSP = txtTimMaSP.getText().trim();
			if (!maSP.isEmpty()) {
				timKiemMaSP(maSP);
			} else {
				tableSP.clearSelection();
			}

		} else if (o.equals(txtTimTenSP)) {
			lamMoi();
			String tenSP = txtTimTenSP.getText().trim();
			if (!tenSP.isEmpty()) {
				timKiemTenSP(tenSP);
			} else {
				tableSP.clearSelection();
			}
		} else if (o.equals(cboTimLoaiSP)) {
			lamMoi();
			cboTrangThai.setSelectedIndex(0);
			txtTimMaSP.setText("");
			txtTimTenSP.setText("");
			refreshTableLoaiSP();
		} else if (o.equals(cboTrangThai)) {
			lamMoi();
			txtTimMaSP.setText("");
			txtTimTenSP.setText("");
			refreshTableTrangThai();
		}

	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		layThongTinSP();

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

//	public static void main(String[] args) {
//		try {
//			UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		SwingUtilities.invokeLater(() -> new SanPham_GUI().setVisible(true));
//	}

}

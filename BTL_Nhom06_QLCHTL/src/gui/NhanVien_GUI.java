package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import common.UIStyle;
import connectDB.connectDB;
import dao.NhanVien_DAO;
import entity.NhanVien;

public class NhanVien_GUI extends JPanel implements ActionListener, MouseListener {
	private JPanel pMenuBar, pHeader, pMainChinh, pMainNhanVien, pThongTinNV, pHinhSP, pCenterTTNV, pNutNV, pAnh,
			pChonAnh;
	private Box bInputNV, bKhung1, bKhung2, bKhung3, bKhung4;

	private JLabel lblTitle, lblMaNV, lblTenNV, lblSdt, lblCMND, lblDiaChi, lblGioiTinh, lblChucVu, lblCaLam, lblAnh;
	private JTextField txtMaNV, txtTenNV, txtSdt, txtCMND, txtDiaChi;
	private JComboBox<String> cboChucVu, cboCaLam, cboTrangThai;
	private JRadioButton rdoNam, rdoNu;
	private ButtonGroup grpGioiTinh;
	private JButton btnThemNV, btnLamMoi, btnXoaNV, btnSuaNV, btnChonAnh;
	private String currentImagePath = null;

	private JLabel lblThongBaoCheck;
	private JPanel pThongBaoCheck;

	private JTable tableNV;
	private DefaultTableModel tableModelNV;
	private TableRowSorter<DefaultTableModel> sortedNV;
	private JScrollPane slpTableNV;
	private JLabel lblTrangThai;
	private String tenAnhThem = null;

	private JPanel pTimKiemNV;
	private JLabel lblTimKiemSdt, lblTimKiemTen, lblTimKiemMa;
	private JTextField txtTimKiemSdt, txtTimKiemTen, txtTimKiemMa;
	private JComboBox<String> cboTimCaLam;

	private NhanVien_DAO nhanVienDAO;
	private JLabel lblCaLamTim;

	public NhanVien_GUI() {
		setLayout(new BorderLayout());

		try {
			connectDB.getInstance().connect();
		} catch (Exception e) {
			e.printStackTrace();
		}
		nhanVienDAO = new NhanVien_DAO();

		add(pMainChinh = new JPanel(new BorderLayout()), BorderLayout.CENTER);
		pMainChinh.add(lblTitle = new JLabel("QUẢN LÝ NHÂN VIÊN", JLabel.CENTER), BorderLayout.NORTH);
		lblTitle.setFont(UIStyle.FONT_TITLE_CHUNG);
		lblTitle.setForeground(UIStyle.COLOR_TITLE_CHUNG);

		pMainChinh.add(pMainNhanVien = new JPanel(), BorderLayout.CENTER);
		pMainNhanVien.setLayout(new BoxLayout(pMainNhanVien, BoxLayout.Y_AXIS));
		pMainNhanVien.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

		pMainNhanVien.add(pThongTinNV = new JPanel(new BorderLayout()));

		// --- LEFT: Hình ảnh ---
		pThongTinNV.add(pHinhSP = new JPanel(new BorderLayout()), BorderLayout.WEST);
		pHinhSP.setPreferredSize(new Dimension(170, 0));
		pHinhSP.add(pAnh = new JPanel(new BorderLayout()), BorderLayout.CENTER);
		pAnh.setBorder(BorderFactory.createEmptyBorder(10, 10, 15, 10));
		lblAnh = new JLabel("Chưa có ảnh", JLabel.CENTER);
		lblAnh.setPreferredSize(new Dimension(150, 200));
		lblAnh.setOpaque(true);
		lblAnh.setBackground(Color.LIGHT_GRAY);
		lblAnh.setBorder(BorderFactory.createLineBorder(Color.GRAY));
		pAnh.add(lblAnh, BorderLayout.CENTER);
		pHinhSP.add(pChonAnh = new JPanel(), BorderLayout.SOUTH);
		btnChonAnh = new JButton("Chọn ảnh");
		btnChonAnh.setFont(UIStyle.FONT_CHU);
		pChonAnh.add(btnChonAnh);
		btnChonAnh.addActionListener(e -> chonAnh());

		// --- CENTER: Form Input ---
		pThongTinNV.add(pCenterTTNV = new JPanel(new BorderLayout()), BorderLayout.CENTER);
		TitledBorder titleTT = new TitledBorder("Thông tin nhân viên: ");
		titleTT.setTitleFont(UIStyle.FONT_CHU);
		pCenterTTNV.setBorder(titleTT);

		bInputNV = new Box(BoxLayout.Y_AXIS);
		bInputNV.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
		pCenterTTNV.add(bInputNV, BorderLayout.CENTER);

		// Khung 1: Mã + Tên
		bInputNV.add(bKhung1 = new Box(BoxLayout.X_AXIS));
		bKhung1.setAlignmentX(Component.LEFT_ALIGNMENT);
		bKhung1.add(lblMaNV = new JLabel("Mã nhân viên: "));
		bKhung1.add(txtMaNV = new JTextField(10));
		txtMaNV.setEditable(false);
		bKhung1.add(Box.createHorizontalStrut(50));
		bKhung1.add(lblTenNV = new JLabel("Tên nhân viên: "));
		bKhung1.add(txtTenNV = new JTextField(10));
		bInputNV.add(Box.createVerticalStrut(10));
		lblMaNV.setFont(UIStyle.FONT_CHU);
		lblTenNV.setFont(UIStyle.FONT_CHU);
		txtMaNV.setFont(UIStyle.FONT_CHU);
		txtTenNV.setFont(UIStyle.FONT_CHU);
		lblMaNV.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		lblTenNV.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		txtMaNV.setPreferredSize(UIStyle.KICHTHUOC_TEXT);
		txtTenNV.setPreferredSize(UIStyle.KICHTHUOC_TEXT);

		// Khung 2: SĐT + CCCD
		bInputNV.add(bKhung2 = new Box(BoxLayout.X_AXIS));
		bKhung2.setAlignmentX(Component.LEFT_ALIGNMENT);
		bKhung2.add(lblSdt = new JLabel("Số điện thoại: "));
		bKhung2.add(txtSdt = new JTextField(10));
		bKhung2.add(Box.createHorizontalStrut(50));
		bKhung2.add(lblCMND = new JLabel("CCCD: "));
		bKhung2.add(txtCMND = new JTextField(10));
		bInputNV.add(Box.createVerticalStrut(10));
		lblSdt.setFont(UIStyle.FONT_CHU);
		lblCMND.setFont(UIStyle.FONT_CHU);
		txtSdt.setFont(UIStyle.FONT_CHU);
		txtCMND.setFont(UIStyle.FONT_CHU);
		lblSdt.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		lblCMND.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		txtSdt.setPreferredSize(UIStyle.KICHTHUOC_TEXT);
		txtCMND.setPreferredSize(UIStyle.KICHTHUOC_TEXT);

		// Khung 4: Chức vụ + Ca + Trạng thái
		bInputNV.add(bKhung4 = new Box(BoxLayout.X_AXIS));
		bKhung4.setAlignmentX(Component.LEFT_ALIGNMENT);
		bKhung4.add(lblChucVu = new JLabel("Chức vụ: "));
		bKhung4.add(cboChucVu = new JComboBox<>(new String[] { "Nhân viên", "Quản lý" }));
		bKhung4.add(Box.createHorizontalStrut(20));
		bKhung4.add(lblCaLam = new JLabel("Ca làm: "));
		bKhung4.add(cboCaLam = new JComboBox<>(new String[] { "Ca sáng", "Ca chiều", "Ca tối" }));
		bKhung4.add(Box.createHorizontalStrut(20));
		bKhung4.add(lblTrangThai = new JLabel("Trạng thái: "));
		bKhung4.add(cboTrangThai = new JComboBox<>(new String[] { "Đang làm", "Nghỉ việc" }));
		bKhung4.add(Box.createHorizontalStrut(20));
		bKhung4.add(Box.createHorizontalGlue()); // Cho phép các thành phần giãn nở
		bInputNV.add(Box.createVerticalStrut(10));
		lblChucVu.setFont(UIStyle.FONT_CHU);
		lblCaLam.setFont(UIStyle.FONT_CHU);
		lblTrangThai.setFont(UIStyle.FONT_CHU);
		cboChucVu.setFont(UIStyle.FONT_CHU);
		cboCaLam.setFont(UIStyle.FONT_CHU);
		cboTrangThai.setFont(UIStyle.FONT_CHU);
		lblChucVu.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		lblCaLam.setPreferredSize(new Dimension(70, 30));
		lblTrangThai.setPreferredSize(new Dimension(110, 30));
		cboChucVu.setPreferredSize(new Dimension(150, 30));
		cboCaLam.setPreferredSize(new Dimension(150, 30));
		cboTrangThai.setPreferredSize(new Dimension(150, 30));

		// Khung 3: Địa chỉ + Giới tính
		bInputNV.add(bKhung3 = new Box(BoxLayout.X_AXIS));
		bKhung3.setAlignmentX(Component.LEFT_ALIGNMENT);
		bKhung3.add(lblDiaChi = new JLabel("Địa chỉ: "));
		bKhung3.add(txtDiaChi = new JTextField(20));
		bKhung3.add(Box.createHorizontalStrut(30));
		bKhung3.add(lblGioiTinh = new JLabel("Giới tính: "));
		rdoNam = new JRadioButton("Nam");
		rdoNu = new JRadioButton("Nữ");
		grpGioiTinh = new ButtonGroup();
		grpGioiTinh.add(rdoNam);
		grpGioiTinh.add(rdoNu);
		JPanel pGioiTinh = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
		pGioiTinh.add(rdoNam);
		pGioiTinh.add(rdoNu);
		bKhung3.add(pGioiTinh);
		bKhung3.add(Box.createHorizontalGlue());

		bInputNV.add(Box.createVerticalStrut(10));
		lblDiaChi.setFont(UIStyle.FONT_CHU);
		txtDiaChi.setFont(UIStyle.FONT_CHU);
		lblGioiTinh.setFont(UIStyle.FONT_CHU);
		rdoNam.setFont(UIStyle.FONT_CHU);
		rdoNu.setFont(UIStyle.FONT_CHU);
		lblDiaChi.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		lblGioiTinh.setPreferredSize(new Dimension(80, 30));
		txtDiaChi.setPreferredSize(new Dimension(400, 30));
		pGioiTinh.setPreferredSize(new Dimension(120, 30));

		// THÔNG BÁO LỖI CHUNG
		pThongBaoCheck = new JPanel(new FlowLayout(FlowLayout.LEFT));
		pThongBaoCheck.setAlignmentX(Component.LEFT_ALIGNMENT);
		bInputNV.add(pThongBaoCheck);
		lblThongBaoCheck = new JLabel(" ");
		lblThongBaoCheck.setFont(UIStyle.FONT_CHU);
		lblThongBaoCheck.setForeground(Color.RED);
		pThongBaoCheck.add(lblThongBaoCheck);
		bInputNV.add(Box.createVerticalStrut(10));

		// Buttons
		pCenterTTNV.add(pNutNV = new JPanel(), BorderLayout.SOUTH);
		btnThemNV = new JButton("Thêm");
		btnSuaNV = new JButton("Sửa");
		btnXoaNV = new JButton("Xóa");
		btnLamMoi = new JButton("Làm mới");
		pNutNV.add(btnThemNV);
		pNutNV.add(Box.createHorizontalStrut(20));
		pNutNV.add(btnSuaNV);
		pNutNV.add(Box.createHorizontalStrut(20));
		pNutNV.add(btnXoaNV);
		pNutNV.add(Box.createHorizontalStrut(20));
		pNutNV.add(btnLamMoi);
		btnThemNV.setFont(UIStyle.FONT_CHU);
		btnSuaNV.setFont(UIStyle.FONT_CHU);
		btnXoaNV.setFont(UIStyle.FONT_CHU);
		btnLamMoi.setFont(UIStyle.FONT_CHU);
		btnThemNV.setPreferredSize(UIStyle.KICHTHUOC_BUTTON);
		btnSuaNV.setPreferredSize(UIStyle.KICHTHUOC_BUTTON);
		btnXoaNV.setPreferredSize(UIStyle.KICHTHUOC_BUTTON);
		btnLamMoi.setPreferredSize(UIStyle.KICHTHUOC_BUTTON);

		// --- Panel Tìm kiếm (HIGHLIGHT + LỌC) ---
		pTimKiemNV = new JPanel(new FlowLayout(FlowLayout.LEFT));
		TitledBorder borderTimKiem = BorderFactory.createTitledBorder("Tìm kiếm nhân viên");
		borderTimKiem.setTitleFont(UIStyle.FONT_CHU);
		pTimKiemNV.setBorder(
				BorderFactory.createCompoundBorder(borderTimKiem, BorderFactory.createEmptyBorder(10, 10, 10, 10)));

		pTimKiemNV.add(lblTimKiemMa = new JLabel("Mã nhân viên:"));
		pTimKiemNV.add(txtTimKiemMa = new JTextField(12));
		pTimKiemNV.add(Box.createHorizontalStrut(10));
		pTimKiemNV.add(lblTimKiemTen = new JLabel("Tên nhân viên:"));
		pTimKiemNV.add(txtTimKiemTen = new JTextField(12));
		pTimKiemNV.add(Box.createHorizontalStrut(10));
		pTimKiemNV.add(lblTimKiemSdt = new JLabel("Số điện thoại:"));
		pTimKiemNV.add(txtTimKiemSdt = new JTextField(12));
		pTimKiemNV.add(Box.createHorizontalStrut(10));
		pTimKiemNV.add(lblCaLamTim = new JLabel("Ca làm: "));
		cboTimCaLam = new JComboBox<>(new String[] { "Tất cả", "Ca sáng", "Ca chiều", "Ca tối", "Toàn thời gian" });
		cboTimCaLam.setFont(UIStyle.FONT_CHU);
		pTimKiemNV.add(cboTimCaLam);
		pTimKiemNV.add(Box.createHorizontalStrut(20));
		lblTimKiemSdt.setFont(UIStyle.FONT_CHU);
		txtTimKiemSdt.setFont(UIStyle.FONT_CHU);
		lblTimKiemTen.setFont(UIStyle.FONT_CHU);
		txtTimKiemTen.setFont(UIStyle.FONT_CHU);
		lblTimKiemMa.setFont(UIStyle.FONT_CHU);
		txtTimKiemMa.setFont(UIStyle.FONT_CHU);
		lblTimKiemMa.setPreferredSize(new Dimension(150, 30));
		lblTimKiemTen.setPreferredSize(new Dimension(150, 30));
		lblTimKiemSdt.setPreferredSize(new Dimension(150, 30));
		lblCaLamTim.setFont(UIStyle.FONT_CHU);
		lblCaLamTim.setPreferredSize(new Dimension(180, 30));

		pMainNhanVien.add(Box.createVerticalStrut(20));
		pMainNhanVien.add(pTimKiemNV);
		pMainNhanVien.add(Box.createVerticalStrut(5));

		// Table
		String[] columnsNV = { "Mã NV", "Tên NV", "Giới tính", "SĐT", "CCCD", "Địa chỉ", "Chức vụ", "Ca làm",
				"Trạng thái" };
		tableModelNV = new DefaultTableModel(columnsNV, 0) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tableNV = new JTable(tableModelNV);
		tableNV.setRowHeight(30);
		sortedNV = new TableRowSorter<>(tableModelNV);
		tableNV.setRowSorter(sortedNV);
		slpTableNV = new JScrollPane(tableNV);
		slpTableNV.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
		pMainNhanVien.add(slpTableNV);
		pMainNhanVien.add(Box.createVerticalStrut(10));

		// --- GÁN SỰ KIỆN VÀ TẢI DỮ LIỆU ---
		khoiTaoSuKien();
		taiDuLieuVaoBang();
		lamMoiForm();
		cboTimCaLam.addActionListener(this);
	}

	private void khoiTaoSuKien() {
		btnThemNV.addActionListener(this);
		btnSuaNV.addActionListener(this);
		btnXoaNV.addActionListener(this);
		btnLamMoi.addActionListener(this);

		txtTimKiemMa.addActionListener(this);
		txtTimKiemTen.addActionListener(this);
		txtTimKiemSdt.addActionListener(this);

		tableNV.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				dienFormTuBang();
			}
		});
	}

	public void resetAll() {
		lamMoiForm();
		taiDuLieuVaoBang();
		resetTimKiem();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object o = e.getSource();
		if (o.equals(btnThemNV))
			themNhanVien();
		else if (o.equals(btnSuaNV))
			suaNhanVien();
		else if (o.equals(btnXoaNV))
			xoaNhanVien();
		else if (o.equals(btnLamMoi))
			lamMoiForm();

		else if (o.equals(txtTimKiemMa))
			timTheoMa();
		else if (o.equals(txtTimKiemTen))
			timTheoTen();
		else if (o.equals(txtTimKiemSdt))
			timTheoSoDienThoai();
		else if (o.equals(cboTimCaLam))
			locTheoCaLam();
	}

	private void locTheoCaLam() {
		// TODO Auto-generated method stub
		String caLam = cboTimCaLam.getSelectedItem().toString();
		if (caLam.equals("Tất cả")) {
			sortedNV.setRowFilter(null);
		} else {
			sortedNV.setRowFilter(RowFilter.regexFilter(caLam, 7));
		}

	}

	private void chonAnh() {
		FileDialog dialog = new FileDialog((Frame) null, "Chọn ảnh nhân viên", FileDialog.LOAD);
		dialog.setVisible(true);
		String dir = dialog.getDirectory();
		String file = dialog.getFile();
		if (file != null) {
			File selectedFile = new File(dir, file);
			tenAnhThem = selectedFile.getName();
			File destDir = new File("image/image_NV");
			if (!destDir.exists())
				destDir.mkdirs();
			File destFile = new File(destDir, tenAnhThem);
			try {
				Files.copy(selectedFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
				hienThiAnh(tenAnhThem);
				JOptionPane.showMessageDialog(this, "Đã chọn ảnh: " + tenAnhThem);
			} catch (IOException e) {
				e.printStackTrace();
				JOptionPane.showMessageDialog(this, "Lỗi khi copy ảnh!", "Lỗi", JOptionPane.ERROR_MESSAGE);
			}
		}
	}

	private void hienThiAnh(String nameImage) {
		try {
			String path = "image/image_NV/" + nameImage;
			ImageIcon icon = new ImageIcon(path);
			Image img = icon.getImage().getScaledInstance(lblAnh.getWidth(), lblAnh.getHeight(), Image.SCALE_SMOOTH);

			lblAnh.setIcon(new ImageIcon(img));
			lblAnh.setToolTipText(nameImage);
			lblAnh.setText(null);
			currentImagePath = nameImage;
		} catch (Exception e) {
			lblAnh.setIcon(null);
			lblAnh.setText("Chưa có ảnh");
			currentImagePath = null;
		}
	}

	private void resetLoi() {
		lblThongBaoCheck.setText(" ");
	}

	private void resetTimKiem() {
		txtTimKiemMa.setText("");
		txtTimKiemTen.setText("");
		txtTimKiemSdt.setText("");
		cboTimCaLam.setSelectedItem("Tất cả");
		tableNV.clearSelection();
	}

	private void highlightDong(int index) {
		if (index >= 0 && index < tableNV.getRowCount()) {
			tableNV.setRowSelectionInterval(index, index);
			tableNV.scrollRectToVisible(new Rectangle(tableNV.getCellRect(index, 0, true)));
			dienFormTuBang();
		}
	}

	private void timTheoMa() {
		String ma = txtTimKiemMa.getText().trim();
		if (ma.isEmpty())
			return;

		for (int i = 0; i < tableNV.getRowCount(); i++) {
			if (tableNV.getValueAt(i, 0).toString().equalsIgnoreCase(ma)) {
				highlightDong(i);
				return;
			}
		}
		JOptionPane.showMessageDialog(this, "Không tìm thấy mã nhân viên nào phù hợp.", "Thông báo",
				JOptionPane.INFORMATION_MESSAGE);
		tableNV.clearSelection();
	}

	private void timTheoTen() {
		String ten = txtTimKiemTen.getText().trim();
		if (ten.isEmpty())
			return;

		for (int i = 0; i < tableNV.getRowCount(); i++) {
			String tenNVT = tableNV.getValueAt(i, 1).toString().toLowerCase();
			if (tenNVT.contains(ten.toLowerCase())) {
				highlightDong(i);
				return;
			}
		}
		JOptionPane.showMessageDialog(this, "Không tìm thấy tên nhân viên nào phù hợp.", "Thông báo",
				JOptionPane.INFORMATION_MESSAGE);
		tableNV.clearSelection();
	}

	private void timTheoSoDienThoai() {
		String sdt = txtTimKiemSdt.getText().trim();
		if (sdt.isEmpty())
			return;

		for (int i = 0; i < tableNV.getRowCount(); i++) {
			if (tableNV.getValueAt(i, 3).toString().equalsIgnoreCase(sdt)) {
				highlightDong(i);
				return;
			}
		}
		JOptionPane.showMessageDialog(this, "Không tìm thấy SĐT nào phù hợp.", "Thông báo",
				JOptionPane.INFORMATION_MESSAGE);
		tableNV.clearSelection();
	}

	private NhanVien kiemTraInput() {
		resetLoi();

		String maNV = txtMaNV.getText().trim();
		String tenNV = txtTenNV.getText().trim();
		String sdt = txtSdt.getText().trim();
		String cmnd = txtCMND.getText().trim();
		String diaChi = txtDiaChi.getText().trim();

		if (tenNV.isEmpty()) {
			lblThongBaoCheck.setText("Tên nhân viên không được để trống!");
			txtTenNV.requestFocus();
			return null;
		}

		if (tenNV.length() > 50) {
			lblThongBaoCheck.setText("Tên nhân viên không được vượt quá 50 ký tự!");
			txtTenNV.requestFocus();
			return null;
		}

		if (!tenNV.matches("^[a-zA-ZÀ-ỹÁ-Ỹ\\s]+$")) {
			lblThongBaoCheck.setText("Tên nhân viên chỉ được chứa chữ cái và khoảng trắng!");
			txtTenNV.requestFocus();
			return null;
		}

		if (sdt.isEmpty()) {
			lblThongBaoCheck.setText("Số điện thoại không được để trống!");
			txtSdt.requestFocus();
			return null;
		}
		if (!sdt.matches("^0\\d{9}$")) {
			lblThongBaoCheck.setText("SĐT phải có 10 số và bắt đầu bằng 0!");
			txtSdt.requestFocus();
			return null;
		}

		if (cmnd.isEmpty()) {
			lblThongBaoCheck.setText("CCCD không được để trống!");
			txtCMND.requestFocus();
			return null;
		}

		if (!cmnd.matches("^\\d{9}|\\d{12}$")) {
			lblThongBaoCheck.setText("CCCD phải có 9 hoặc 12 chữ số!");
			txtCMND.requestFocus();
			return null;
		}

		if (diaChi.isEmpty()) {
			lblThongBaoCheck.setText("Địa chỉ không được để trống!");
			txtDiaChi.requestFocus();
			return null;
		}

		if (!rdoNam.isSelected() && !rdoNu.isSelected()) {
			lblThongBaoCheck.setText("Vui lòng chọn giới tính!");
			return null;
		}

		String gioiTinh = rdoNam.isSelected() ? "Nam" : "Nữ";
		String chucVu = cboChucVu.getSelectedItem().toString();
		String caLam = cboCaLam.getSelectedItem().toString();
		String trangThai = cboTrangThai.getSelectedItem().toString();
		String hinhAnh = currentImagePath;

		return new NhanVien(maNV, tenNV, sdt, cmnd, diaChi, gioiTinh, chucVu, caLam, trangThai, hinhAnh);
	}

	private void taiDuLieuVaoBang() {
		taiDuLieuVaoBang(nhanVienDAO.docTuBanNhanVien());
	}

	private void taiDuLieuVaoBang(ArrayList<NhanVien> dsNV) {
		tableModelNV.setRowCount(0);
		for (NhanVien nv : dsNV) {
			tableModelNV.addRow(new Object[] { nv.getMaNV(), nv.getTenNV(), nv.getGioiTinh(), nv.getsDT(), nv.getcCCD(),
					nv.getDiaChi(), nv.getChucVu(), nv.getCaLam(), nv.getTrangThai() });
		}
	}

	private void lamMoiForm() {
		txtMaNV.setText(nhanVienDAO.phatSinhMaNV());
		txtTenNV.setText("");
		txtSdt.setText("");
		txtCMND.setText("");
		txtDiaChi.setText("");
		grpGioiTinh.clearSelection();
		rdoNam.setSelected(true);
		cboChucVu.setSelectedIndex(0);
		cboCaLam.setSelectedIndex(0);
		cboTrangThai.setSelectedIndex(0);

		resetTimKiem();
		hienThiAnh(null);
		resetLoi();

		btnThemNV.setEnabled(true);
		btnSuaNV.setEnabled(true);
		btnXoaNV.setEnabled(true);
		txtTenNV.requestFocus();
	}

	private void dienFormTuBang() {
		int viewRow = tableNV.getSelectedRow();
		if (viewRow == -1)
			return;

		int modelRow = tableNV.convertRowIndexToModel(viewRow);

		txtMaNV.setText(tableModelNV.getValueAt(modelRow, 0).toString());
		txtTenNV.setText(tableModelNV.getValueAt(modelRow, 1).toString());

		String gioiTinh = tableModelNV.getValueAt(modelRow, 2).toString();
		if (gioiTinh.equalsIgnoreCase("Nam"))
			rdoNam.setSelected(true);
		else
			rdoNu.setSelected(true);

		txtSdt.setText(tableModelNV.getValueAt(modelRow, 3).toString());
		txtCMND.setText(tableModelNV.getValueAt(modelRow, 4).toString());
		txtDiaChi.setText(tableModelNV.getValueAt(modelRow, 5).toString());
		cboChucVu.setSelectedItem(tableModelNV.getValueAt(modelRow, 6));
		cboCaLam.setSelectedItem(tableModelNV.getValueAt(modelRow, 7));
		cboTrangThai.setSelectedItem(tableModelNV.getValueAt(modelRow, 8));

		String maNV = txtMaNV.getText();
		NhanVien nv = nhanVienDAO.layNVTheoMa(maNV);
		String hinhAnhPath = (nv != null) ? nv.getHinhAnh() : null;
		hienThiAnh(hinhAnhPath);

		resetLoi();
		btnThemNV.setEnabled(false);
		btnSuaNV.setEnabled(true);
		btnXoaNV.setEnabled(true);
	}

	private void themNhanVien() {
		NhanVien nv = kiemTraInput();
		if (nv == null)
			return;

		if (nhanVienDAO.kiemTraSDTTonTai(nv.getsDT())) {
			lblThongBaoCheck.setText("Thêm thất bại! SĐT này đã tồn tại trong hệ thống.");
			return;
		}

		if (nhanVienDAO.themNhanVien(nv)) {
			JOptionPane.showMessageDialog(this, "Thêm nhân viên thành công!");
			taiDuLieuVaoBang();
			lamMoiForm();
		} else {
			JOptionPane.showMessageDialog(this, "Thêm nhân viên thất bại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void suaNhanVien() {
		int viewRow = tableNV.getSelectedRow();
		if (viewRow == -1) {
			JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần sửa.");
			return;
		}

		NhanVien nvMoi = kiemTraInput();
		if (nvMoi == null)
			return;

		int modelRow = tableNV.convertRowIndexToModel(viewRow);
		String sdtCu = tableModelNV.getValueAt(modelRow, 3).toString();

		if (!sdtCu.equals(nvMoi.getsDT()) && nhanVienDAO.kiemTraSDTTonTai(nvMoi.getsDT())) {
			lblThongBaoCheck.setText("Cập nhật thất bại! SĐT mới đã tồn tại cho nhân viên khác.");
			return;
		}

		int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn cập nhật thông tin này?", "Xác nhận",
				JOptionPane.YES_NO_OPTION);
		if (confirm != JOptionPane.YES_OPTION)
			return;

		if (nhanVienDAO.updateNhanVien(nvMoi)) {
			JOptionPane.showMessageDialog(this, "Cập nhật nhân viên thành công!");
			taiDuLieuVaoBang();
			lamMoiForm();
		} else {
			JOptionPane.showMessageDialog(this, "Cập nhật nhân viên thất bại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void xoaNhanVien() {
		int viewRow = tableNV.getSelectedRow();
		if (viewRow == -1) {
			JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần xóa.");
			return;
		}

		int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa nhân viên này?", "Xác nhận xóa",
				JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

		if (confirm != JOptionPane.YES_OPTION)
			return;

		String maNV = txtMaNV.getText();

		if (nhanVienDAO.xoaNhanVien(maNV)) {
			JOptionPane.showMessageDialog(this, "Xóa nhân viên thành công!");
			taiDuLieuVaoBang();
			lamMoiForm();
		} else {
			JOptionPane.showMessageDialog(this, "Xóa nhân viên thất bại (Lỗi CSDL hoặc ràng buộc khóa ngoại).", "Lỗi",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		if (e.getSource().equals(tableNV))
			dienFormTuBang();
	}

	@Override
	public void mousePressed(MouseEvent e) {
	}

	@Override
	public void mouseReleased(MouseEvent e) {
	}

	@Override
	public void mouseEntered(MouseEvent e) {
	}

	@Override
	public void mouseExited(MouseEvent e) {
	}
}
package gui;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Calendar;

import common.UIStyle;
import connectDB.connectDB;
import dao.KhachHang_DAO;
import entity.KhachHang;

public class KhachHang_GUI extends JPanel implements ActionListener, MouseListener {

	private JPanel pForm, pButtonLeft, pMainRight, pTimKiemKH, pTableWrapper;
	private JLabel lblTitle;

	private JLabel lblMaKH, lblTenKH, lblNamSinh, lblSdtKH, lblDiaChi, lblGioiTinh, lblDiemTL;
	private JTextField txtMaKH, txtTenKH, txtNamSinh, txtSdtKH, txtDiaChi, txtDiemTL;
	private JRadioButton rdoNam, rdoNu;
	private ButtonGroup groupGioiTinh;
	private JButton btnThemKH, btnSuaKH, btnXoaKH, btnLamMoi;

	private JLabel lblTimKiemSdt, lblTimKiemTen, lblTimKiemMa;
	private JTextField txtTimKiemSdt, txtTimKiemTen, txtTimKiemMa;

	private String[] columnsKhachHang = { "Mã KH", "Tên Khách Hàng", "Năm sinh", "SĐT", "Giới tính", "Địa chỉ",
			"Điểm TL" };
	private JTable tableKhachHang;
	private DefaultTableModel tableModelKhachHang;
	private TableRowSorter<DefaultTableModel> sortedKhachHang;
	private KhachHang_DAO khachHangDAO;
	private JPanel pMainLeft;
	private JPanel pTitle;

	public KhachHang_GUI() {
		setLayout(new BorderLayout());
		try {
			connectDB.getInstance().connect();
		} catch (Exception e) {
			e.printStackTrace();
		}
		khachHangDAO = new KhachHang_DAO();

		add(pTitle = new JPanel(), BorderLayout.NORTH);
		pTitle.add(lblTitle = new JLabel("Quản lý khách hàng", JLabel.CENTER));
		lblTitle.setFont(UIStyle.FONT_TITLE_CHUNG);
		lblTitle.setForeground(UIStyle.COLOR_TITLE_CHUNG);

		add(pMainLeft = new JPanel(new BorderLayout()), BorderLayout.WEST);
		pMainLeft.setPreferredSize(new Dimension(550, 0));
		TitledBorder borderFormKH = BorderFactory.createTitledBorder("Thông tin khách hàng");
		borderFormKH.setTitleFont(UIStyle.FONT_CHU);
		pMainLeft.setBorder(
				BorderFactory.createCompoundBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10), borderFormKH));

		pForm = new JPanel();
		pForm.setLayout(new BoxLayout(pForm, BoxLayout.Y_AXIS));
		pForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		pMainLeft.add(pForm, BorderLayout.CENTER);

		pForm.add(createFieldPanel("Mã khách hàng:", txtMaKH = new JTextField(23)));
		txtMaKH.setEditable(false);
		pForm.add(createFieldPanel("Tên khách hàng:", txtTenKH = new JTextField(23)));
		pForm.add(createFieldPanel("Năm sinh:", txtNamSinh = new JTextField(23)));
		pForm.add(createFieldPanel("Số điện thoại:", txtSdtKH = new JTextField(23)));
		pForm.add(createFieldPanel("Địa chỉ:", txtDiaChi = new JTextField(23)));

		JPanel pGioiTinh = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
		pGioiTinh.setAlignmentX(Component.LEFT_ALIGNMENT);
		pGioiTinh.add(lblGioiTinh = new JLabel("Giới tính:"));
		pGioiTinh.add(rdoNam = new JRadioButton("Nam"));
		pGioiTinh.add(rdoNu = new JRadioButton("Nữ"));
		groupGioiTinh = new ButtonGroup();
		groupGioiTinh.add(rdoNam);
		groupGioiTinh.add(rdoNu);
		rdoNam.setFont(UIStyle.FONT_CHU);
		rdoNu.setFont(UIStyle.FONT_CHU);
		pForm.add(pGioiTinh);
		pForm.add(createFieldPanel("Điểm tích lũy:", txtDiemTL = new JTextField(23)));
		txtDiemTL.setEditable(false);

		pButtonLeft = new JPanel();
		pButtonLeft.add(btnThemKH = new JButton("Thêm"));
		pButtonLeft.add(btnSuaKH = new JButton("Cập nhật"));
		pButtonLeft.add(btnXoaKH = new JButton("Xóa"));
		pButtonLeft.add(btnLamMoi = new JButton("Làm mới"));
		btnThemKH.setFont(UIStyle.FONT_CHU);
		btnSuaKH.setFont(UIStyle.FONT_CHU);
		btnXoaKH.setFont(UIStyle.FONT_CHU);
		btnLamMoi.setFont(UIStyle.FONT_CHU);
		pMainLeft.add(pButtonLeft, BorderLayout.SOUTH);

		add(pMainRight = new JPanel(), BorderLayout.CENTER);
		pMainRight.setLayout(new BoxLayout(pMainRight, BoxLayout.Y_AXIS));
		pMainRight.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 10));

		pTimKiemKH = new JPanel(new FlowLayout(FlowLayout.LEFT));
		TitledBorder borderTimKiem = BorderFactory.createTitledBorder("Tìm kiếm khách hàng");
		borderTimKiem.setTitleFont(UIStyle.FONT_CHU);
		pTimKiemKH.setBorder(
				BorderFactory.createCompoundBorder(borderTimKiem, BorderFactory.createEmptyBorder(10, 10, 10, 10)));

		pTimKiemKH.add(lblTimKiemTen = new JLabel("Tên khách hàng: "));
		pTimKiemKH.add(txtTimKiemTen = new JTextField(9));
		pTimKiemKH.add(Box.createHorizontalStrut(5));
		pTimKiemKH.add(lblTimKiemSdt = new JLabel("Số điện thoại: "));
		pTimKiemKH.add(txtTimKiemSdt = new JTextField(9));
		pTimKiemKH.add(Box.createHorizontalStrut(5));
		pTimKiemKH.add(lblTimKiemMa = new JLabel("Mã khách hàng: "));
		pTimKiemKH.add(txtTimKiemMa = new JTextField(9));

		lblTimKiemSdt.setFont(UIStyle.FONT_CHU);
		txtTimKiemSdt.setFont(UIStyle.FONT_CHU);
		lblTimKiemTen.setFont(UIStyle.FONT_CHU);
		txtTimKiemTen.setFont(UIStyle.FONT_CHU);
		lblTimKiemMa.setFont(UIStyle.FONT_CHU);
		txtTimKiemMa.setFont(UIStyle.FONT_CHU);

		pMainRight.add(pTimKiemKH);
		pMainRight.add(Box.createVerticalStrut(10));

		pTableWrapper = new JPanel(new BorderLayout());
		TitledBorder borderTable = BorderFactory.createTitledBorder("Danh sách khách hàng");
		borderTable.setTitleFont(UIStyle.FONT_CHU);
		pTableWrapper.setBorder(
				BorderFactory.createCompoundBorder(borderTable, BorderFactory.createEmptyBorder(5, 5, 5, 5)));

		tableModelKhachHang = new DefaultTableModel(columnsKhachHang, 0) {
			public boolean isCellEditable(int row, int col) {
				return false;
			}
		};
		tableKhachHang = new JTable(tableModelKhachHang);
		tableKhachHang.setRowHeight(30);
		sortedKhachHang = new TableRowSorter<>(tableModelKhachHang);
		tableKhachHang.setRowSorter(sortedKhachHang);
		pTableWrapper.add(new JScrollPane(tableKhachHang), BorderLayout.CENTER);
		pMainRight.add(pTableWrapper);

		btnThemKH.addActionListener(this);
		btnSuaKH.addActionListener(this);
		btnXoaKH.addActionListener(this);
		btnLamMoi.addActionListener(this);
		txtTimKiemMa.addActionListener(this);
		txtTimKiemTen.addActionListener(this);
		txtTimKiemSdt.addActionListener(this);
		tableKhachHang.addMouseListener(this);

		loadDataToTable();
		lamMoi();
	}

	private JPanel createFieldPanel(String labelText, JTextField txtField) {
		JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
		p.setAlignmentX(Component.LEFT_ALIGNMENT);
		JLabel lbl = new JLabel(labelText);
		lbl.setFont(UIStyle.FONT_CHU);
		lbl.setPreferredSize(new Dimension(130, 30));
		txtField.setFont(UIStyle.FONT_CHU);
		p.add(lbl);
		p.add(txtField);
		return p;
	}

	private void highlightRows(String keyword, int columnIndex) {
		tableKhachHang.clearSelection();
		boolean found = false;
		for (int i = 0; i < tableKhachHang.getRowCount(); i++) {
			String value = tableKhachHang.getValueAt(i, columnIndex).toString().toLowerCase();
			if (value.contains(keyword.toLowerCase())) {
				tableKhachHang.addRowSelectionInterval(i, i);
				tableKhachHang.scrollRectToVisible(new Rectangle(tableKhachHang.getCellRect(i, 0, true)));
				found = true;
			}
		}
		if (!found) {
			JOptionPane.showMessageDialog(this, "Không tìm thấy khách hàng.", "Thông báo",
					JOptionPane.INFORMATION_MESSAGE);
		}
	}

	private boolean kiemTraTimKiemRong() {
		if (txtTimKiemMa.getText().trim().isEmpty() && txtTimKiemTen.getText().trim().isEmpty()
				&& txtTimKiemSdt.getText().trim().isEmpty()) {
			return true;
		}
		return false;
	}

	private void timTheoMa() {
		if (kiemTraTimKiemRong())
			return;
		String ma = txtTimKiemMa.getText().trim();
		if (!ma.isEmpty())
			highlightRows(ma, 0);
	}

	private void timTheoTen() {
		if (kiemTraTimKiemRong())
			return;
		String ten = txtTimKiemTen.getText().trim();
		if (!ten.isEmpty())
			highlightRows(ten, 1);
	}

	private void timTheoSoDienThoai() {
		if (kiemTraTimKiemRong())
			return;
		String sdt = txtTimKiemSdt.getText().trim();
		if (!sdt.isEmpty())
			highlightRows(sdt, 3);
	}

	private boolean checkInputKH() {
		String ten = txtTenKH.getText().trim();
		String namSinh = txtNamSinh.getText().trim();
		String sdt = txtSdtKH.getText().trim();
		String diaChi = txtDiaChi.getText().trim();
		if (ten.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Tên khách hàng không được để trống!", "Lỗi",
					JOptionPane.ERROR_MESSAGE);
			txtTenKH.requestFocus();
			return false;
		}
		if (!ten.matches("^[a-zA-Zà-ỹÀ-Ỹ\\s]+$")) {
			JOptionPane.showMessageDialog(this, "Tên khách hàng chỉ được chứa chữ và khoảng trắng!", "Lỗi",
					JOptionPane.ERROR_MESSAGE);
			txtTenKH.requestFocus();
			return false;
		}

		if (!namSinh.isEmpty()) {
			if (!namSinh.matches("^\\d{4}$")) {
				JOptionPane.showMessageDialog(this, "Năm sinh phải là 4 chữ số!", "Lỗi", JOptionPane.ERROR_MESSAGE);
				txtNamSinh.requestFocus();
				return false;
			}
			try {
				int ns = Integer.parseInt(namSinh);
				int namHienTai = Calendar.getInstance().get(Calendar.YEAR);
				if (ns < 1900 || ns > namHienTai) {
					JOptionPane.showMessageDialog(this, "Năm sinh phải trong khoảng từ 1900 đến " + namHienTai + "!",
							"Lỗi", JOptionPane.ERROR_MESSAGE);
					txtNamSinh.requestFocus();
					return false;
				}
			} catch (NumberFormatException e) {
				JOptionPane.showMessageDialog(this, "Năm sinh không hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
				txtNamSinh.requestFocus();
				return false;
			}
		}

		if (sdt.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Số điện thoại không được để trống!", "Lỗi", JOptionPane.ERROR_MESSAGE);
			txtSdtKH.requestFocus();
			return false;
		}
		if (!sdt.matches("^0\\d{9}$")) {
			JOptionPane.showMessageDialog(this, "Số điện thoại phải có 10 số và bắt đầu bằng 0!", "Lỗi",
					JOptionPane.ERROR_MESSAGE);
			txtSdtKH.requestFocus();
			return false;
		}

		if (!diaChi.isEmpty()) {
			if (!diaChi.matches(".*[\\p{L}0-9].*")) {
				JOptionPane.showMessageDialog(this, "Địa chỉ phải chứa ít nhất một chữ cái hoặc số!", "Lỗi",
						JOptionPane.ERROR_MESSAGE);
				txtDiaChi.requestFocus();
				return false;
			}
		}

		return true;
	}

	private KhachHang layThongTinTuForm() {
		String ma = txtMaKH.getText().trim();
		String ten = txtTenKH.getText().trim();
		String sdt = txtSdtKH.getText().trim();
		String diaChi = txtDiaChi.getText().trim();
		String namSinhStr = txtNamSinh.getText().trim();
		String gioiTinh = rdoNam.isSelected() ? rdoNam.getText() : rdoNu.getText();
		int diemTL = Integer.parseInt(txtDiemTL.getText().isEmpty() ? "0" : txtDiemTL.getText());

		Integer namSinh = 0;
		if (!namSinhStr.isEmpty()) {
			try {
				namSinh = Integer.parseInt(namSinhStr);
			} catch (NumberFormatException e) {
				namSinh = 0;
			}
		}

		return new KhachHang(ma, ten, namSinh, sdt, gioiTinh, diaChi, diemTL);
	}

	private void lamMoi() {
		txtMaKH.setText(khachHangDAO.phatSinhMaKH());
		txtTenKH.setText("");
		txtNamSinh.setText("");
		txtSdtKH.setText("");
		txtDiaChi.setText("");
		txtDiemTL.setText("0");
		rdoNam.setSelected(true);
		btnThemKH.setEnabled(true);
		btnSuaKH.setEnabled(true);
		btnXoaKH.setEnabled(true);
		txtTenKH.requestFocus();
	}

	private void loadDataToTable() {
		tableModelKhachHang.setRowCount(0);
		ArrayList<KhachHang> dsKH = khachHangDAO.docTuBangKhachHang();
		for (KhachHang kh : dsKH) {
			Object[] row = { kh.getMaKH(), kh.getTenKH(), kh.getNamSinh(), kh.getSdt(), kh.getGioiTinh(),
					kh.getDiaChi(), kh.getDiemTichLuy() };
			tableModelKhachHang.addRow(row);
		}
	}

	private void layThongTinKhachHang() {
		int r = tableKhachHang.getSelectedRow();
		if (r == -1)
			return;
		int modelRow = tableKhachHang.convertRowIndexToModel(r);
		txtMaKH.setText(tableModelKhachHang.getValueAt(modelRow, 0).toString());
		txtTenKH.setText(tableModelKhachHang.getValueAt(modelRow, 1).toString());
		Object namSinhObj = tableModelKhachHang.getValueAt(modelRow, 2);
		txtNamSinh.setText((namSinhObj == null || namSinhObj.toString().equals("0")) ? "" : namSinhObj.toString());

		txtSdtKH.setText(tableModelKhachHang.getValueAt(modelRow, 3).toString());
		if (tableModelKhachHang.getValueAt(modelRow, 4).toString().equals("Nam"))
			rdoNam.setSelected(true);
		else
			rdoNu.setSelected(true);

		Object diaChiObj = tableModelKhachHang.getValueAt(modelRow, 5);
		txtDiaChi.setText((diaChiObj == null) ? "" : diaChiObj.toString());

		txtDiemTL.setText(tableModelKhachHang.getValueAt(modelRow, 6).toString());
		btnThemKH.setEnabled(false);
	}

	private void themKhachHang() {
		if (!checkInputKH()) {
			return;
		}
		KhachHang kh = layThongTinTuForm();

		if (khachHangDAO.kiemTraSDTTonTai(kh.getSdt())) {
			JOptionPane.showMessageDialog(this, "Thêm thất bại! Số điện thoại này đã tồn tại trong hệ thống.", "Lỗi",
					JOptionPane.ERROR_MESSAGE);
			return;
		}

		if (khachHangDAO.themKhachHang(kh)) {
			JOptionPane.showMessageDialog(this, "Thêm khách hàng thành công!");
			loadDataToTable();
			lamMoi();
		} else
			JOptionPane.showMessageDialog(this, "Thêm thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
	}

	private void suaKhachHang() {
		int r = tableKhachHang.getSelectedRow();
		if (r == -1) {
			JOptionPane.showMessageDialog(this, "Chọn 1 khách hàng để cập nhật!");
			return;
		}

		if (!checkInputKH()) {
			return;
		}

		KhachHang khMoi = layThongTinTuForm();
		int modelRow = tableKhachHang.convertRowIndexToModel(r);
		String sdtCu = tableModelKhachHang.getValueAt(modelRow, 3).toString();
		if (!sdtCu.equals(khMoi.getSdt()) && khachHangDAO.kiemTraSDTTonTai(khMoi.getSdt())) {
			JOptionPane.showMessageDialog(this, "Cập nhật thất bại! Số điện thoại mới đã tồn tại cho khách hàng khác.",
					"Lỗi", JOptionPane.ERROR_MESSAGE);
			return;
		}

		if (khachHangDAO.updateKhachHang(khMoi)) {
			JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
			loadDataToTable();
			lamMoi();
		} else
			JOptionPane.showMessageDialog(this, "Cập nhật thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
	}

	private void xoaKhachHang() {
		int r = tableKhachHang.getSelectedRow();
		if (r == -1) {
			JOptionPane.showMessageDialog(this, "Chọn 1 khách hàng để xóa!");
			return;
		}
		int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa khách hàng này?", "Xác nhận xóa",
				JOptionPane.YES_NO_OPTION);
		if (confirm != JOptionPane.YES_OPTION) {
			return;
		}

		int modelRow = tableKhachHang.convertRowIndexToModel(r);
		String maKH = tableModelKhachHang.getValueAt(modelRow, 0).toString();
		if (khachHangDAO.xoaKhachHang(maKH)) {
			JOptionPane.showMessageDialog(this, "Xóa thành công!");
			loadDataToTable();
			lamMoi();
		} else
			JOptionPane.showMessageDialog(this, "Xóa thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
	}

	public void resetAll() {
		lamMoi();
		loadDataToTable();
		txtTimKiemMa.setText("");
		txtTimKiemTen.setText("");
		txtTimKiemSdt.setText("");
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object o = e.getSource();
		if (o.equals(btnThemKH))
			themKhachHang();
		else if (o.equals(btnSuaKH))
			suaKhachHang();
		else if (o.equals(btnXoaKH))
			xoaKhachHang();
		else if (o.equals(btnLamMoi)) {
			lamMoi();
			loadDataToTable();
			txtTimKiemMa.setText("");
			txtTimKiemTen.setText("");
			txtTimKiemSdt.setText("");
		} else if (o.equals(txtTimKiemMa))
			timTheoMa();
		else if (o.equals(txtTimKiemTen))
			timTheoTen();
		else if (o.equals(txtTimKiemSdt))
			timTheoSoDienThoai();
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		if (e.getSource().equals(tableKhachHang))
			layThongTinKhachHang();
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
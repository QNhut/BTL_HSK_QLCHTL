package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import common.UIStyle;
import connectDB.connectDB;
import dao.KhachHang_DAO;
import entity.KhachHang;

public class ThemKhachHang_GUI extends JFrame implements ActionListener {

	private JTextField txtMaKH, txtTenKH, txtNamSinh, txtSDT, txtDiaChi;
	private JRadioButton radNam, radNu;
	private JButton btnLuu, btnThoat, btnLamMoi, btnThem;
	private JLabel lblMaKH, lblTenKH, lblNamSinh, lblGioiTinh, lblSDT, lblDiaChi, lblTitle, lblThongBaoLoi;
	private Box bMaKH, bTenKH, bNamSinh, bGioiTinh, bSDT, bDiaChi;
	private JPanel pMain, pForm, pButtons, pTitle, pThongBaoLoi;
	private ButtonGroup bgGioiTinh;

	private KhachHang_DAO khachHang_DAO = new KhachHang_DAO();

	public ThemKhachHang_GUI() {
		setTitle("Thêm Khách Hàng");
		setSize(550, 450);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		try {
			connectDB.getInstance().connect();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

//      Phần Main chính
		add(pTitle = new JPanel(), BorderLayout.NORTH);
		pTitle.add(lblTitle = new JLabel("THÊM KHÁCH HÀNG MỚI", JLabel.CENTER));
		lblTitle.setFont(new Font("Arial", Font.BOLD, 25));
		lblTitle.setForeground(UIStyle.COLOR_TITLE_CHUNG);
		lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

		add(pMain = new JPanel(new BorderLayout()), BorderLayout.CENTER);
		pMain.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10),
				BorderFactory.createTitledBorder("Thông tin khách hàng:")));
//		Phần form nhập thông tin
		pMain.add(pForm = new JPanel(), BorderLayout.CENTER);
		pForm.setLayout(new BoxLayout(pForm, BoxLayout.Y_AXIS));
		pForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		pForm.add(bMaKH = new Box(BoxLayout.X_AXIS));
		bMaKH.add(lblMaKH = new JLabel("Mã khách hàng: "));
		bMaKH.add(txtMaKH = new JTextField(20));
		pForm.add(Box.createVerticalStrut(10));
		txtMaKH.setEditable(false);

		lblMaKH.setFont(UIStyle.FONT_CHU);
		txtMaKH.setFont(UIStyle.FONT_CHU);
		Dimension dim = new Dimension(150, 0);
		lblMaKH.setPreferredSize(dim);

		pForm.add(bTenKH = new Box(BoxLayout.X_AXIS));
		bTenKH.add(lblTenKH = new JLabel("Tên khách hàng: "));
		bTenKH.add(txtTenKH = new JTextField(20));
		pForm.add(Box.createVerticalStrut(10));

		lblTenKH.setFont(UIStyle.FONT_CHU);
		txtTenKH.setFont(UIStyle.FONT_CHU);
		lblTenKH.setPreferredSize(dim);

		pForm.add(bNamSinh = new Box(BoxLayout.X_AXIS));
		bNamSinh.add(lblNamSinh = new JLabel("Năm sinh: "));
		bNamSinh.add(txtNamSinh = new JTextField(20));
		pForm.add(Box.createVerticalStrut(10));

		lblNamSinh.setFont(UIStyle.FONT_CHU);
		txtNamSinh.setFont(UIStyle.FONT_CHU);
		lblNamSinh.setPreferredSize(dim);

		pForm.add(bGioiTinh = new Box(BoxLayout.X_AXIS));
		bGioiTinh.add(lblGioiTinh = new JLabel("Giới tính: "));
		bGioiTinh.add(radNam = new JRadioButton("Nam"));
		bGioiTinh.add(radNu = new JRadioButton("Nữ"));
		bGioiTinh.add(Box.createHorizontalGlue());
		pForm.add(Box.createVerticalStrut(10));

		lblGioiTinh.setFont(UIStyle.FONT_CHU);
		radNam.setFont(UIStyle.FONT_CHU);
		radNu.setFont(UIStyle.FONT_CHU);
		lblGioiTinh.setPreferredSize(dim);
		bgGioiTinh = new ButtonGroup();
		bgGioiTinh.add(radNam);
		bgGioiTinh.add(radNu);
		radNam.setSelected(true);

		pForm.add(bSDT = new Box(BoxLayout.X_AXIS));
		bSDT.add(lblSDT = new JLabel("Số điện thoại: "));
		bSDT.add(txtSDT = new JTextField(20));
		pForm.add(Box.createVerticalStrut(10));

		lblSDT.setFont(UIStyle.FONT_CHU);
		txtSDT.setFont(UIStyle.FONT_CHU);
		lblSDT.setPreferredSize(dim);

		pForm.add(bDiaChi = new Box(BoxLayout.X_AXIS));
		bDiaChi.add(lblDiaChi = new JLabel("Địa chỉ: "));
		bDiaChi.add(txtDiaChi = new JTextField(20));
		pForm.add(Box.createVerticalStrut(10));

		lblDiaChi.setFont(UIStyle.FONT_CHU);
		txtDiaChi.setFont(UIStyle.FONT_CHU);
		lblDiaChi.setPreferredSize(dim);

		pMain.add(pThongBaoLoi = new JPanel(new FlowLayout(FlowLayout.LEFT)), BorderLayout.SOUTH);
		pThongBaoLoi.add(lblThongBaoLoi = new JLabel(" "));
		lblThongBaoLoi.setFont(UIStyle.FONT_CHU);
		lblThongBaoLoi.setForeground(Color.RED);

		add(pButtons = new JPanel(), BorderLayout.SOUTH);
		pButtons.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
		pButtons.add(btnThem = new JButton("Thêm"));
		pButtons.add(btnLamMoi = new JButton("Làm mới"));
		pButtons.add(btnLuu = new JButton("Lưu"));
		pButtons.add(btnThoat = new JButton("Thoát"));

		btnLuu.setPreferredSize(new Dimension(100, 30));
		btnLamMoi.setPreferredSize(new Dimension(100, 30));
		btnThoat.setPreferredSize(new Dimension(100, 30));
		btnThem.setPreferredSize(new Dimension(100, 30));
		btnThem.setFont(UIStyle.FONT_CHU);
		btnLuu.setFont(UIStyle.FONT_CHU);
		btnLamMoi.setFont(UIStyle.FONT_CHU);
		btnThoat.setFont(UIStyle.FONT_CHU);

		btnLamMoi.addActionListener(this);
		btnThoat.addActionListener(this);
		btnThem.addActionListener(this);
		btnLuu.addActionListener(this);

	}

//	Làm mới form
	public void lamMoi() {
		txtMaKH.setText("");
		txtTenKH.setText("");
		txtNamSinh.setText("");
		txtSDT.setText("");
		txtDiaChi.setText("");
		bgGioiTinh.clearSelection();
		lblThongBaoLoi.setText(" ");
		radNam.setSelected(true);
	}

//	Tự sinh mã khách hàng
	public void phatSinhMaKH() {
		String maKH = khachHang_DAO.phatSinhMaKH();
		txtMaKH.setText(maKH);
	}

//	public static void main(String[] args) {
//		try {
//			UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		new ThemKhachHang_GUI().setVisible(true);
//	}

//	Kiểm tra input
	public KhachHang kiemTraInput() {
		String maKH = txtMaKH.getText().trim();
		String checkMaKH = "^KH\\d{3}$";
		if (maKH.isEmpty()) {
			lblThongBaoLoi.setText("Mã khách hàng không được để trống!");
			return null;
		} else if (!maKH.matches(checkMaKH)) {
			lblThongBaoLoi.setText("Mã khách hàng không hợp lệ! (KHxxx (x là số)).");
			return null;
		} else {
			lblThongBaoLoi.setText(" ");
		}

		String tenKH = txtTenKH.getText().trim();
		String checkTenKH = "^[a-zA-ZÀ-ỹ\\s]{1,50}$";
		if (tenKH.isEmpty()) {
			lblThongBaoLoi.setText("Tên khách hàng không được để trống!");
			txtTenKH.requestFocus();
			txtTenKH.selectAll();
			return null;
		} else if (!tenKH.matches(checkTenKH)) {
			lblThongBaoLoi.setText("Tên khách hàng chỉ được chứa chữ và khoảng trắng, không quá 50 ký tự!");
			txtTenKH.requestFocus();
			txtTenKH.selectAll();
			return null;
		} else {
			lblThongBaoLoi.setText(" ");
		}

		String namSinhStr = txtNamSinh.getText().trim();
		String checkNamSinh = "^(19|20)\\d{2}$";
		int namSinh = 0;
		if (!namSinhStr.isEmpty()) {
			if (!namSinhStr.matches(checkNamSinh)) {
				lblThongBaoLoi.setText("Năm sinh không hợp lệ! (YYYY từ 1900 đến 2025)");
				txtNamSinh.requestFocus();
				txtNamSinh.selectAll();
				return null;
			} else {
				namSinh = Integer.parseInt(namSinhStr);
				lblThongBaoLoi.setText(" ");
			}

		} else {
			lblThongBaoLoi.setText(" ");
		}

		String gioiTinh = radNam.isSelected() ? "Nam" : "Nữ";
		String sdt = txtSDT.getText().trim();
		String checkSDT = "^0\\d{9}$";
		if (sdt.isEmpty()) {
			lblThongBaoLoi.setText("Số điện thoại không được để trống!");
			txtSDT.requestFocus();
			txtSDT.selectAll();
			return null;
		} else if (!sdt.matches(checkSDT)) {
			lblThongBaoLoi.setText("Số điện thoại không hợp lệ! (10 chữ số, bắt đầu bằng 0)");
			txtSDT.requestFocus();
			txtSDT.selectAll();
			return null;
		} else {
			lblThongBaoLoi.setText(" ");
		}

		if (khachHang_DAO.layKHTheoSDT(sdt) != null) {
			lblThongBaoLoi.setText("Số điện thoại đã tồn tại trong hệ thống!");
			txtSDT.requestFocus();
			txtSDT.selectAll();
			return null;
		} else {
			lblThongBaoLoi.setText(" ");
		}
		String diaChi = txtDiaChi.getText().trim();

		return new KhachHang(maKH, tenKH, namSinh, sdt, gioiTinh, diaChi, 0);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		Object obj = e.getSource();
		if (obj.equals(btnLamMoi)) {
			lamMoi();
		} else if (obj.equals(btnThoat)) {
			dispose();
		} else if (obj.equals(btnThem)) {
			phatSinhMaKH();
		} else if (obj.equals(btnLuu)) {
			KhachHang khachHang = kiemTraInput();
			if (khachHang != null) {
				if (khachHang_DAO.themKhachHang(khachHang)) {
					JOptionPane.showMessageDialog(this, "Thêm khách hàng thành công!");
					lamMoi();
				} else {
					JOptionPane.showMessageDialog(this, "Thêm khách hàng thất bại!");
				}
			}
		}
	}
}

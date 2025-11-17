package gui;

import java.awt.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

import javax.swing.*;

import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import common.UIStyle;
import connectDB.connectDB;
import dao.NhaCungCap_DAO;
import entity.NhaCungCap;

public class NhaCungCap_GUI extends JFrame implements ActionListener, MouseListener {

	private JPanel pTieuDe, pNoiDung, pButtons;
	private JLabel lblTieuDe, lblMaNCC, lblTenNCC, lblSoDienThoai, lblEmail, lblDiaChi;
	private JTextField txtMaNCC, txtTenNCC, txtSoDienThoai, txtEmail, txtDiaChi;
	private JLabel lblThongBao;
	private JPanel pThongBao;
	private Box bMaTen, bSoDienThoaiEmail, bDiaChi;
	private JButton btnThem, btnLuu, btnSua, btnXoa, btnLamMoi, btnThoat;
	private String[] columns = { "Mã nhà cung cấp", "Tên nhà cung cấp", "Địa chỉ", "Số điện thoại", "Email" };
	private JTable table;
	private JScrollPane scrollPane;
	private DefaultTableModel tableModel;
	private TableRowSorter<DefaultTableModel> sorter;
	private connectDB con;
	private NhaCungCap_DAO nccDAO = new NhaCungCap_DAO();
	private SanPham_GUI sanPhamGUI;

	public NhaCungCap_GUI(SanPham_GUI sanPhamGUI) {
		super("Nhà cung cấp");
		this.sanPhamGUI = sanPhamGUI;
		setSize(800, 600);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);

//		Thêm tiêu đề
		add(pTieuDe = new JPanel(), BorderLayout.NORTH);
		pTieuDe.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
		pTieuDe.add(lblTieuDe = new JLabel("Nhà cung cấp hàng hoá", JLabel.CENTER));
		lblTieuDe.setFont(UIStyle.FONT_TITLE_CHUNG);
		lblTieuDe.setForeground(UIStyle.COLOR_TITLE_CHUNG);

//		Phần nội dung 
		add(pNoiDung = new JPanel(), BorderLayout.CENTER);
		pNoiDung.setLayout(new BoxLayout(pNoiDung, BoxLayout.Y_AXIS));
		pNoiDung.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		pNoiDung.add(bMaTen = new Box(BoxLayout.X_AXIS));
		bMaTen.add(lblMaNCC = new JLabel("Mã NCC:"));
		bMaTen.add(txtMaNCC = new JTextField(10));
		bMaTen.add(Box.createHorizontalStrut(20));
		bMaTen.add(lblTenNCC = new JLabel("Tên NCC:"));
		bMaTen.add(txtTenNCC = new JTextField(10));
		pNoiDung.add(Box.createVerticalStrut(10));

		lblMaNCC.setFont(UIStyle.FONT_CHU);
		lblTenNCC.setFont(UIStyle.FONT_CHU);
		txtMaNCC.setFont(UIStyle.FONT_CHU);
		txtTenNCC.setFont(UIStyle.FONT_CHU);
		lblMaNCC.setPreferredSize(UIStyle.KICHTHUOC_LABLE_NCC);
		lblTenNCC.setPreferredSize(UIStyle.KICHTHUOC_LABLE_NCC);

		pNoiDung.add(bSoDienThoaiEmail = new Box(BoxLayout.X_AXIS));
		bSoDienThoaiEmail.add(lblSoDienThoai = new JLabel("Số điện thoại:"));
		bSoDienThoaiEmail.add(txtSoDienThoai = new JTextField(10));
		bSoDienThoaiEmail.add(Box.createHorizontalStrut(20));
		bSoDienThoaiEmail.add(lblEmail = new JLabel("Email:"));
		bSoDienThoaiEmail.add(txtEmail = new JTextField(10));
		pNoiDung.add(Box.createVerticalStrut(10));

		lblSoDienThoai.setFont(UIStyle.FONT_CHU);
		lblEmail.setFont(UIStyle.FONT_CHU);
		txtSoDienThoai.setFont(UIStyle.FONT_CHU);
		txtEmail.setFont(UIStyle.FONT_CHU);
		lblSoDienThoai.setPreferredSize(UIStyle.KICHTHUOC_LABLE_NCC);
		lblEmail.setPreferredSize(UIStyle.KICHTHUOC_LABLE_NCC);

		pNoiDung.add(bDiaChi = new Box(BoxLayout.X_AXIS));
		bDiaChi.add(lblDiaChi = new JLabel("Địa chỉ:"));
		bDiaChi.add(txtDiaChi = new JTextField(10));
		pNoiDung.add(Box.createVerticalStrut(10));

		lblDiaChi.setFont(UIStyle.FONT_CHU);
		txtDiaChi.setFont(UIStyle.FONT_CHU);
		lblDiaChi.setPreferredSize(UIStyle.KICHTHUOC_LABLE_NCC);

		pNoiDung.add(pThongBao = new JPanel(new FlowLayout(FlowLayout.LEFT)));
		pThongBao.add(lblThongBao = new JLabel(" "));
		lblThongBao.setFont(UIStyle.FONT_CHU);
		pNoiDung.add(Box.createVerticalStrut(10));

//		Phần table 
		tableModel = new DefaultTableModel(columns, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		table = new JTable(tableModel);
		sorter = new TableRowSorter<DefaultTableModel>(tableModel);
		table.setRowSorter(sorter);
		pNoiDung.add(scrollPane = new JScrollPane(table));

//		Phần button
		pNoiDung.add(pButtons = new JPanel());
		pButtons.add(btnThem = new JButton("Thêm"));
		pButtons.add(btnLuu = new JButton("Lưu"));
		pButtons.add(btnSua = new JButton("Sửa"));
		pButtons.add(btnXoa = new JButton("Xoá"));
		pButtons.add(btnLamMoi = new JButton("Làm mới"));
		pButtons.add(btnThoat = new JButton("Thoát"));

		btnThem.setFont(UIStyle.FONT_CHU);
		btnLuu.setFont(UIStyle.FONT_CHU);
		btnSua.setFont(UIStyle.FONT_CHU);
		btnXoa.setFont(UIStyle.FONT_CHU);
		btnLamMoi.setFont(UIStyle.FONT_CHU);
		btnThoat.setFont(UIStyle.FONT_CHU);

//		Thực hiên logic ở đây
		txtMaNCC.setEditable(false);
		con = connectDB.getInstance();
		con.connect();
		refreshTable();

		btnThem.addActionListener(this);
		btnLuu.addActionListener(this);
		btnSua.addActionListener(this);
		btnXoa.addActionListener(this);
		btnLamMoi.addActionListener(this);
		btnThoat.addActionListener(this);
		table.addMouseListener(this);

//		Cập nhật lại
//		this.addWindowListener(new WindowAdapter() {
//		    @Override
//		    public void windowClosed(WindowEvent windowEvent) {
//		        sanPhamGUI.updateCboNCC();
//		    }
//		});

	}

	private void refreshTable() {
		// TODO Auto-generated method stub
		tableModel.setRowCount(0);
		ArrayList<NhaCungCap> danhSachNCC = nccDAO.docTuBangNCC();
		for (NhaCungCap ncc : danhSachNCC) {
			tableModel.addRow(ncc.addRowTable());
		}
	}

//	public static void main(String[] args) {
//		try {
//			UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//
//		SwingUtilities.invokeLater(() -> {
//			new NhaCungCap_GUI();
//		});
//	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		Object o = e.getSource();
		if (o.equals(btnThoat)) {
			sanPhamGUI.updateCboNCC();
			this.dispose();
//			con.disconnect();
		} else if (o.equals(btnLamMoi)) {
			lamMoi();
		} else if (o.equals(btnThem)) {
			lamMoi();
			txtMaNCC.setEditable(true);
			txtMaNCC.setText(nccDAO.phatSinhMaNCC());
			txtTenNCC.requestFocus();
		} else if (o.equals(btnLuu)) {
			NhaCungCap ncc = checkDataNhap();
			if (ncc != null) {
				if (nccDAO.kiemTraMaNCC(ncc.getMaNCC())) {
					lblThongBao.setText("Mã nhà cung cấp đã tồn tại!");
					txtMaNCC.requestFocus();
				} else if (nccDAO.themNCC(ncc)) {
					JOptionPane.showMessageDialog(this, "Thêm nhà cung cấp thành công!");
					refreshTable();
					lamMoi();
					sanPhamGUI.updateCboNCC();
				}
			}
		} else if (o.equals(btnSua)) {
			int selectedRow = table.getSelectedRow();
			if (selectedRow == -1) {
				JOptionPane.showMessageDialog(this, "Vui lòng chọn nhà cung cấp cần sửa!");
			}
			NhaCungCap ncc = checkDataNhap();
			if (ncc != null) {
				if (nccDAO.updateNCC(ncc)) {
					JOptionPane.showMessageDialog(this, "Sửa nhà cung cấp thành công!");
					refreshTable();
					lamMoi();
					sanPhamGUI.updateCboNCC();
				}
			}
		} else if (o.equals(btnXoa)) {
			int selectedRow = table.getSelectedRow();
			if (selectedRow == -1) {
				JOptionPane.showMessageDialog(this, "Vui lòng chọn nhà cung cấp cần xoá!");
				return;
			}
			String maNCC = table.getValueAt(selectedRow, 0).toString();
			int confirm = JOptionPane.showConfirmDialog(this,
					"Bạn có chắc chắn muốn xoá nhà cung cấp " + maNCC + " không?", "Xác nhận xoá",
					JOptionPane.YES_NO_OPTION);
			if (confirm == JOptionPane.YES_OPTION) {
				if (nccDAO.xoaNCC(maNCC)) {
					JOptionPane.showMessageDialog(this, "Xoá nhà cung cấp thành công!");
					refreshTable();
					lamMoi();
					sanPhamGUI.updateCboNCC();
				}
			}
		} else if (o.equals(btnLamMoi)) {
			lamMoi();
		}

	}

	private NhaCungCap checkDataNhap() {
		// TODO Auto-generated method stub
//		Kiểm tra biểu thức chính quy
		String checkMaNCC = "^(NCC)\\d{3}$";
		String checkSoDienThoai = "^(0)\\d{9}$";
		String checkEmail = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
		String checkDiaChi = "^(?!.*  )[a-zA-Z0-9à-ỹ\\s,-]+$";
		String checkTenNCC = "^(?!.*  )[a-zA-Z0-9à-ỹ\\s]+$";

		String maNCC = txtMaNCC.getText().trim();
		if (maNCC.isEmpty()) {
			lblThongBao.setText("Vui lòng nhập mã nhà cung cấp!");
			txtMaNCC.requestFocus();
			return null;
		} else if (!maNCC.matches(checkMaNCC)) {
			lblThongBao.setText("Mã nhà cung cấp không đúng định dạng! (VD: NCC001)");
			txtMaNCC.requestFocus();
			return null;
		} else {
			lblThongBao.setText(" ");
		}

		String tenNCC = txtTenNCC.getText().trim();
		if (tenNCC.isEmpty()) {
			lblThongBao.setText("Vui lòng nhập tên nhà cung cấp!");
			txtTenNCC.requestFocus();
			return null;
		} else if (!tenNCC.matches(checkTenNCC)) {
			lblThongBao.setText("Tên nhà cung cấp không đúng định dạng!");
			txtTenNCC.requestFocus();
			return null;
		} else {
			lblThongBao.setText(" ");
		}

		String soDienThoai = txtSoDienThoai.getText().trim();
		if (!soDienThoai.matches(checkSoDienThoai) && !soDienThoai.isEmpty()) {
			lblThongBao.setText("Số điện thoại không đúng định dạng! (VD: 0xxxxxxxxx)");
			txtSoDienThoai.requestFocus();
			return null;
		} else {
			lblThongBao.setText(" ");
		}

		String email = txtEmail.getText().trim();
		if (!email.matches(checkEmail) && !email.isEmpty()) {
			lblThongBao.setText("Email không đúng định dạng! (VD: hungCao@gmail.com)");
			txtEmail.requestFocus();
			return null;
		} else {
			lblThongBao.setText(" ");
		}

		String diaChi = txtDiaChi.getText().trim();
		if (!diaChi.matches(checkDiaChi) && !diaChi.isEmpty()) {
			lblThongBao.setText("Địa chỉ không đúng định dạng!");
			txtDiaChi.requestFocus();
			return null;
		} else {
			lblThongBao.setText(" ");
		}

		soDienThoai = soDienThoai.isEmpty() ? null : soDienThoai;
		email = email.isEmpty() ? null : email;
		diaChi = diaChi.isEmpty() ? null : diaChi;

		return new NhaCungCap(maNCC, tenNCC, diaChi, soDienThoai, email);
	}

	private void lamMoi() {
		// TODO Auto-generated method stub
		txtMaNCC.setText("");
		txtTenNCC.setText("");
		txtSoDienThoai.setText("");
		txtEmail.setText("");
		txtDiaChi.setText("");
		txtMaNCC.requestFocus();
		txtMaNCC.setEditable(false);
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		int selectedRow = table.getSelectedRow();
		if (selectedRow != -1) {
			String maNCC = table.getValueAt(selectedRow, 0).toString();
			String tenNCC = table.getValueAt(selectedRow, 1).toString();
			String diaChi = table.getValueAt(selectedRow, 2) != null ? table.getValueAt(selectedRow, 2).toString() : "";
			String soDienThoai = table.getValueAt(selectedRow, 3) != null ? table.getValueAt(selectedRow, 3).toString()
					: "";
			String email = table.getValueAt(selectedRow, 4) != null ? table.getValueAt(selectedRow, 4).toString() : "";

			txtMaNCC.setText(maNCC);
			txtTenNCC.setText(tenNCC);
			txtSoDienThoai.setText(soDienThoai);
			txtEmail.setText(email);
			txtDiaChi.setText(diaChi);
		}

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

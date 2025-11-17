package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import connectDB.connectDB;
import dao.TaiKhoan_DAO;
import entity.TaiKhoan;

public class DangNhap_GUI extends JFrame implements ActionListener {
	private JLabel lblNen, lblTitle1, lblTitle2, lblUser, lblPWD, lblTitle3, lblYC;
	private JPanel pWest, pCenter, pInput;
	private Font fo, fo1;
	private JTextField txtUser;
	private JPasswordField pwdUser;
	private JButton btnDangNhap;
	private Box bUser, bPWD, bDN, bCheck, bButton, bYC;
	private JCheckBox chkShowPWD;

//	Đăng nhập
	private TaiKhoan_DAO tk = new TaiKhoan_DAO();

	public DangNhap_GUI() {
		super("Đăng nhập");
// West
// Ảnh logo
		ImageIcon nen = new ImageIcon("image/logo/Logo.png");
		Image img = nen.getImage();
		img = img.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
		nen = new ImageIcon(img);
		lblNen = new JLabel(nen);
		lblNen.setAlignmentX(CENTER_ALIGNMENT);
		lblNen.setHorizontalAlignment(SwingConstants.CENTER);
		

		lblTitle1 = new JLabel("QUẢN LÝ");
		lblTitle2 = new JLabel("BÁN HÀNG");
		lblTitle1.setFont(fo = new Font("Arial", Font.BOLD, 28));
		lblTitle2.setFont(fo);
		lblTitle1.setForeground(new Color(0, 102, 204));
		lblTitle2.setForeground(new Color(0, 102, 204));
		lblTitle1.setAlignmentX(CENTER_ALIGNMENT);
		lblTitle2.setAlignmentX(CENTER_ALIGNMENT);

		add(pWest = new JPanel(), BorderLayout.WEST);
		pWest.setLayout(new BoxLayout(pWest, BoxLayout.Y_AXIS));
		pWest.setBackground(new Color(217, 217, 217));
		pWest.setPreferredSize(new Dimension(250, 0));
		lblTitle2.setOpaque(true);
		lblTitle2.setBackground(new Color(254, 228, 152));
		lblTitle2.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
//      Thêm khoảng cách và căn giữa
		pWest.add(Box.createVerticalGlue());
		pWest.add(lblNen);
		pWest.add(Box.createVerticalStrut(15));
		pWest.add(lblTitle1);
		pWest.add(Box.createVerticalStrut(10));
		pWest.add(lblTitle2);
		pWest.add(Box.createVerticalGlue());
//		Center
		add(pCenter = new JPanel(new BorderLayout()), BorderLayout.CENTER);
		lblTitle3 = new JLabel("Đăng nhập hệ thống", JLabel.CENTER);
		lblTitle3.setFont(new Font("Arial", Font.BOLD, 30));
		lblTitle3.setForeground(new Color(0, 102, 204));
		pCenter.add(lblTitle3, BorderLayout.NORTH);

		pCenter.add(pInput = new JPanel(new FlowLayout(FlowLayout.LEFT)), BorderLayout.CENTER);
		pInput.add(bDN = new Box(BoxLayout.Y_AXIS));
		bDN.add(Box.createVerticalStrut(20));
		bDN.add(bUser = new Box(BoxLayout.X_AXIS));
		bUser.add(lblUser = new JLabel("Tài khoản: "));
		bUser.add(txtUser = new JTextField(25));
		bDN.add(Box.createVerticalStrut(20));

		bDN.add(bPWD = new Box(BoxLayout.X_AXIS));
		bPWD.add(lblPWD = new JLabel("Mật khẩu: "));
		bPWD.add(pwdUser = new JPasswordField(25));
		bDN.add(Box.createVerticalStrut(10));

		bDN.add(bCheck = new Box(BoxLayout.X_AXIS));
		bCheck.add(chkShowPWD = new JCheckBox("Hiện mật khẩu"));
		bCheck.add(Box.createHorizontalGlue());
		bDN.add(Box.createVerticalStrut(10));

		bDN.add(bYC = new Box(BoxLayout.X_AXIS));
		bYC.add(lblYC = new JLabel(""));
		lblYC.setForeground(Color.red);
		bYC.add(Box.createHorizontalGlue());
		bDN.add(Box.createVerticalStrut(10));

		bDN.add(bButton = new Box(BoxLayout.X_AXIS));
		bButton.add(btnDangNhap = new JButton("Đăng nhập"));

		btnDangNhap.setPreferredSize(new Dimension(120, 35));
		pCenter.setBorder(BorderFactory.createEmptyBorder(50, 20, 20, 20));

		Dimension kt = new Dimension(100, 0);
		lblUser.setPreferredSize(kt);
		lblPWD.setPreferredSize(kt);

		lblUser.setFont(fo1 = new Font("Arial", Font.PLAIN, 20));
		lblPWD.setFont(fo1);
		chkShowPWD.setFont(fo1);
		lblYC.setFont(fo1);
		btnDangNhap.setFont(fo1);

		txtUser.setPreferredSize(new Dimension(0, 25));
		pwdUser.setPreferredSize(new Dimension(0, 25));

//      Cấu hình frame
		setSize(650, 400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setVisible(true);

//		Sự kiên đăng nhập
		connectDB.getInstance().connect();
		TaiKhoan taiKhoan = tk.getOnlineTaiKhoan();
		btnDangNhap.addActionListener(this);
		chkShowPWD.addActionListener(this);

	}

	public static void main(String[] args) {
		try {
			UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
		} catch (Exception e) {
			e.printStackTrace();
		}

//      Kết nối CSDL
		connectDB.getInstance().connect();

//      Kiểm tra tài khoản online
		TaiKhoan_DAO checkTK = new TaiKhoan_DAO();
		SwingUtilities.invokeLater(() -> {
			if (checkTK.getOnlineTaiKhoan() != null) {
				new Main_GUI(checkTK.getOnlineTaiKhoan()).setVisible(true);
			} else {
				new DangNhap_GUI().setVisible(true);
			}
		});
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		Object o = e.getSource();
		if (o.equals(chkShowPWD)) {
			if (chkShowPWD.isSelected()) {
				pwdUser.setEchoChar((char) 0);
			} else {
				pwdUser.setEchoChar('•');
			}
		}
		if (o.equals(btnDangNhap)) {
			String user = txtUser.getText().trim();
			String pass = new String(pwdUser.getPassword()).trim();
			if (user.isEmpty()) {
				lblYC.setText("Vui lòng nhập tài khoản!");
				txtUser.requestFocus();
				return;
			}
			if (pass.isEmpty()) {
				lblYC.setText("Vui lòng nhập mật khẩu!");
				pwdUser.requestFocus();
				return;
			}

			TaiKhoan taiKhoan = tk.login(user, pass);
			if (taiKhoan != null) {
				JOptionPane.showMessageDialog(this, "Xin chào " + taiKhoan.getNhanVien().getTenNV());
				Main_GUI mainFram = new Main_GUI(taiKhoan);
				mainFram.setVisible(true);
				this.dispose();
			} else {
				lblYC.setText("Sai tài khoản hoặc mật khẩu!");
				txtUser.requestFocus();
				return;
			}
		}

	}
}

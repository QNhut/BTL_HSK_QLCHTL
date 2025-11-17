package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import common.UIStyle;
import connectDB.connectDB;
import customComponent.MenuBarPanel;
import dao.TaiKhoan_DAO;
import entity.TaiKhoan;

public class Main_GUI extends JFrame implements ActionListener {
//	Chung
	private JPanel pMenuBar, pHeader, pMainHeader, pMainChinh, pDangXuat, pLogo;
	private JButton btnDangXuat;
	private JPanel contentPanel;
	private CardLayout cardLayout;
//	Phần header
	private MenuBarPanel menuBarPanel;
//	Phần Main chính
	private JLabel lblTitle, lblNhanVienTK, lblLogo;
	private JPanel pTitle;

//	Tài khoản
	private TaiKhoan taiKhoanDN;
	private TaiKhoan_DAO tk = new TaiKhoan_DAO();
	private TrangChu_GUI trangChuGUI;
	private TaoDonHang_GUI taoHoaDonGUI;
	private SanPham_GUI sanPhanGUI;
	private NhapHang_GUI nhapHangGUI;
	private ThongKe_GUI thongKeGUI;
	private NhanVien_GUI nhanVienGUI;
	private KhachHang_GUI khachHangGUI;

	public Main_GUI(TaiKhoan tk) {
		setTitle("Quản lý cửa hàng tiện lợi");
		this.taiKhoanDN = tk;
		connectDB.getInstance().connect();

		setSize(1450, 900);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
//		Phần Header: 
		add(pHeader = new JPanel(new BorderLayout()), BorderLayout.NORTH);
		pHeader.setPreferredSize(new Dimension(0, 100));

//      Phần Header: MenuBar nằm ngang
		pHeader.add(pMainHeader = new JPanel(new BorderLayout()), BorderLayout.NORTH);

		pMainHeader.setPreferredSize(new Dimension(0, 50));
		pMainHeader.add(pLogo = new JPanel(new FlowLayout(FlowLayout.LEFT)), BorderLayout.CENTER);
		pLogo.add(lblLogo = new JLabel());

		chinhAnhLogo();
		pLogo.setBackground(new Color(141, 141, 141));
		pMainHeader.add(pDangXuat = new JPanel(new FlowLayout(FlowLayout.RIGHT)), BorderLayout.EAST);
		pDangXuat.setBackground(new Color(141, 141, 141));
		pDangXuat.setBorder(BorderFactory.createEmptyBorder(7, 10, 0, 10));
		pDangXuat.add(lblNhanVienTK = new JLabel(tk.getNhanVien().getTenNV() + " "));
		chinhTaiKhoanNhanVien();
		lblNhanVienTK.setFont(UIStyle.FONT_CHU);
		pDangXuat.add(Box.createHorizontalStrut(30));
		pDangXuat.add(btnDangXuat = new JButton("Đăng xuất"));
		btnDangXuat.addActionListener(this);

		pHeader.add(pMenuBar = new JPanel(new BorderLayout()), BorderLayout.CENTER);

		pMenuBar.add(menuBarPanel = new MenuBarPanel(this), BorderLayout.NORTH);
		menuBarPanel.setPreferredSize(new Dimension(0, 40));

//		Phần Main:
		cardLayout = new CardLayout();
		add(contentPanel = new JPanel(cardLayout), BorderLayout.CENTER);

		contentPanel.add(trangChuGUI = new TrangChu_GUI(tk), "TrangChu");
		contentPanel.add(taoHoaDonGUI = new TaoDonHang_GUI(tk), "TaoDonHang");
		contentPanel.add(sanPhanGUI = new SanPham_GUI(), "SanPham");
		contentPanel.add(nhapHangGUI = new NhapHang_GUI(tk), "NhapHang");
		contentPanel.add(thongKeGUI = new ThongKe_GUI(), "ThongKe");
		contentPanel.add(nhanVienGUI = new NhanVien_GUI(), "NhanVien");
		contentPanel.add(khachHangGUI = new KhachHang_GUI(), "KhachHang");

	}

	private void chinhTaiKhoanNhanVien() {
		// TODO Auto-generated method stub
		String imgPath = "image/icon/user.png";
		ImageIcon originalIcon = new ImageIcon(imgPath);
		Image originalImage = originalIcon.getImage();
		int iconWidth = 32;
		int iconHeight = 32;
		Image scaledImage = originalImage.getScaledInstance(iconWidth, iconHeight, Image.SCALE_SMOOTH);
		ImageIcon scaledIcon = new ImageIcon(scaledImage);
		lblNhanVienTK.setIcon(scaledIcon);

	}

	private void chinhAnhLogo() {
		// TODO Auto-generated method stub
		String imagePath = "image/logo/logo_ten.png";
		ImageIcon originalIcon = new ImageIcon(imagePath);
		Image originalImage = originalIcon.getImage();
		int logoWidth = 200;
		int logoHeight = 50;
		Image scaledImage = originalImage.getScaledInstance(logoWidth, logoHeight, Image.SCALE_SMOOTH);
		ImageIcon scaledIcon = new ImageIcon(scaledImage);
		lblLogo.setIcon(scaledIcon);
	}

	public void showPage(String pageName) {
		if (!taiKhoanDN.getNhanVien().getChucVu().equals("Quản lý")) {
			if (pageName.equals("NhanVien")) {
				JOptionPane.showMessageDialog(this, "Bạn không có quyền truy cập trang này.");
				return;
			}
		}
		switch (pageName) {
		case "TrangChu":
			trangChuGUI.resetAll();
			break;
		case "TaoDonHang":
			taoHoaDonGUI.resetAll();
			break;
		case "SanPham":
			sanPhanGUI.resetAll();
			break;
		case "NhapHang":
			nhapHangGUI.resetAll();
			break;
		case "ThongKe":
			thongKeGUI.resetAll();
			break;
		case "NhanVien":
			nhanVienGUI.resetAll();
			break;
		case "KhachHang":
			khachHangGUI.resetAll();
			break;
		}
		cardLayout.show(contentPanel, pageName);
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		Object o = e.getSource();
		if (o.equals(btnDangXuat)) {
			int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn đăng xuất?", "Xác nhận",
					JOptionPane.YES_NO_OPTION);
			if (confirm == JOptionPane.YES_OPTION) {
				if (tk.logout(taiKhoanDN.getTenDangNhap())) {
					JOptionPane.showMessageDialog(this, "Đăng xuất thành công.");
					this.dispose();
					SwingUtilities.invokeLater(() -> new DangNhap_GUI().setVisible(true));
				} else {
					JOptionPane.showMessageDialog(this, "Đăng xuất không thành công.");
				}
			}
		}
	}

}

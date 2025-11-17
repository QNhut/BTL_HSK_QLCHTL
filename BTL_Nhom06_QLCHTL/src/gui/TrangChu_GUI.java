package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;

import javax.swing.*;
import javax.swing.border.TitledBorder;

import common.UIStyle;
import connectDB.connectDB;
import customComponent.MenuBarPanel;
import dao.TaiKhoan_DAO;
import entity.TaiKhoan;

public class TrangChu_GUI extends JPanel implements ActionListener {
//	Phần Main chính
	private JLabel lblTitle, lblNhanVienTK;
	private JPanel pTitle;
//	Phần trang chủ
	private JPanel pTrangChu, pThongTinChung, pNgayGioHeThong, pDiaChi, pThongTinNhanVien;
	private JPanel pHinhAnhCuaHang, pChuyenAnhCuaHang, pTaoDonHang;
	private JLabel lblHinhAnhCuaHang, lblTenNhanVien, lblNgayGio, lblDiaChi, lblChucVu, lblCaLamViec, lblIndexHinhAnh,
			lblSDT;
	private JButton btnTienLen, btnLuiXuong, btnTaoDonHang;

//	Tài khoản
	private TaiKhoan taiKhoanDN;
	private TaiKhoan_DAO tk = new TaiKhoan_DAO();

	public TrangChu_GUI(TaiKhoan tk) {
		this.taiKhoanDN = tk;
		connectDB.getInstance().connect();
//	    Phần Main: Phần Title Main
		setLayout(new BorderLayout());
		add(pTitle = new JPanel(), BorderLayout.NORTH);
//		pTitleTHD.setBorder(BorderFactory.createEmptyBorder(0,0,10,0));
		pTitle.add(lblTitle = new JLabel("Trang chủ", JLabel.CENTER));
		lblTitle.setFont(UIStyle.FONT_TITLE_CHUNG);
		lblTitle.setForeground(UIStyle.COLOR_TITLE_CHUNG);
//		Phần main chứa thông tin trang chủ
		add(pTrangChu = new JPanel(), BorderLayout.CENTER);
		pTrangChu.setLayout(new BoxLayout(pTrangChu, BoxLayout.Y_AXIS));
		pTrangChu.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

//		Phần thông tin chung
		pTrangChu.add(pThongTinChung = new JPanel());
		pThongTinChung.setLayout(new BoxLayout(pThongTinChung, BoxLayout.X_AXIS));
//		Phần giờ hệ thống
		pThongTinChung.add(pNgayGioHeThong = new JPanel(new FlowLayout(FlowLayout.LEFT)));
		pNgayGioHeThong.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
//		Hàng cập nhật ngày giờ hệ thống
		pNgayGioHeThong.add(lblNgayGio = new JLabel());
		capNhatNgayGioHeThong();
		lblNgayGio.setFont(UIStyle.FONT_CHU);

		pThongTinChung.add(pDiaChi = new JPanel(new FlowLayout(FlowLayout.RIGHT)));
		pDiaChi.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
//		Địa chỉ
		pDiaChi.add(
				lblDiaChi = new JLabel("Địa chỉ: 12 Đường Nguyễn Văn Bảo, Phường Hạng Thông, Thành phố Hồ Chí Minh"));
		lblDiaChi.setFont(UIStyle.FONT_CHU);
//		Phần thông tin nhân viên
		pTrangChu.add(pThongTinNhanVien = new JPanel());
		pThongTinNhanVien.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		TitledBorder titleThongTinNhanVien = BorderFactory.createTitledBorder("Thông tin nhân viên");
		titleThongTinNhanVien.setTitleFont(UIStyle.FONT_CHU);
		pThongTinNhanVien.setBorder(titleThongTinNhanVien);

//		Tên nhân viên
		pThongTinNhanVien.add(lblTenNhanVien = new JLabel("Nhân viên: " + tk.getNhanVien().getTenNV()));
		lblTenNhanVien.setFont(UIStyle.FONT_CHU);
		pThongTinNhanVien.add(Box.createHorizontalStrut(30));
//		Chức vụ
		pThongTinNhanVien.add(lblChucVu = new JLabel("Chức vụ: " + tk.getNhanVien().getChucVu()));
		lblChucVu.setFont(UIStyle.FONT_CHU);
		pThongTinNhanVien.add(Box.createHorizontalStrut(30));
//		Ca làm việc
		pThongTinNhanVien.add(lblCaLamViec = new JLabel("Ca làm việc: " + tk.getNhanVien().getCaLam()));
		lblCaLamViec.setFont(UIStyle.FONT_CHU);
		pThongTinNhanVien.add(Box.createHorizontalStrut(70));
//		Số điện thoai
		pThongTinNhanVien.add(lblSDT = new JLabel("Số điện thoại: " + tk.getNhanVien().getsDT()));
		lblSDT.setFont(UIStyle.FONT_CHU);
		pThongTinNhanVien.add(Box.createHorizontalStrut(30));

		lblTenNhanVien.setPreferredSize(new Dimension(300, 30));
		lblChucVu.setPreferredSize(UIStyle.KICHTHUOC_LABLE_THONGTIN);
		lblCaLamViec.setPreferredSize(UIStyle.KICHTHUOC_LABLE_THONGTIN);

		pTrangChu.add(Box.createVerticalStrut(10));

//		Hình ảnh cửa hàng
		pTrangChu.add(pHinhAnhCuaHang = new JPanel(new BorderLayout()));

		pHinhAnhCuaHang.add(lblHinhAnhCuaHang = new JLabel(), BorderLayout.CENTER);

		lblHinhAnhCuaHang.setHorizontalAlignment(JLabel.CENTER);
		lblHinhAnhCuaHang.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

		pHinhAnhCuaHang.add(pChuyenAnhCuaHang = new JPanel(), BorderLayout.SOUTH);
		chinhAnhHinhCuaHang(1);
		pChuyenAnhCuaHang.add(btnLuiXuong = new JButton("<<"));
		pChuyenAnhCuaHang.add(lblIndexHinhAnh = new JLabel("1/4"));
		pChuyenAnhCuaHang.add(btnTienLen = new JButton(">>"));
		lblIndexHinhAnh.setFont(UIStyle.FONT_CHU);
		btnTienLen.setFont(UIStyle.FONT_CHU);
		btnLuiXuong.setFont(UIStyle.FONT_CHU);
		btnTienLen.addActionListener(this);
		btnLuiXuong.addActionListener(this);

	}

	private void capNhatNgayGioHeThong() {
		// TODO Auto-generated method stub
//		Cập nhật mỗi giây
		Timer time = new Timer(1000, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
//				Lấy ngày hiện tại
				LocalDateTime now = LocalDateTime.now();
//				Lấy thứ trong tuần
				String thu = "";
				switch (now.getDayOfWeek()) {
				case MONDAY:
					thu = "Thứ Hai";
					break;
				case TUESDAY:
					thu = "Thứ Ba";
					break;
				case WEDNESDAY:
					thu = "Thứ Tư";
					break;
				case THURSDAY:
					thu = "Thứ Năm";
					break;
				case FRIDAY:
					thu = "Thứ Sáu";
					break;
				case SATURDAY:
					thu = "Thứ Bảy";
					break;
				case SUNDAY:
					thu = "Chủ Nhật";
				}
				int day = now.getDayOfMonth();
				int month = now.getMonthValue();
				int year = now.getYear();
				int hour = now.getHour();
				int minute = now.getMinute();
				int second = now.getSecond();
//				Định dạng ngày giờ
				String timeString = String.format("%s, ngày %02d tháng %02d năm %04d - Thời gian: %02d:%02d:%02d", thu,
						day, month, year, hour, minute, second);
				lblNgayGio.setText(timeString);
			}
		});
		time.start();
	}

	private void chinhAnhHinhCuaHang(int index) {
		// TODO Auto-generated method stub
		String imagePath = "image/image_CH/anh" + index + ".png";
		ImageIcon originalIcon = new ImageIcon(imagePath);
		Image originalImage = originalIcon.getImage();
		int hinhWidth = 1450;
		int hinhHeight = 560;
		Image scaledImage = originalImage.getScaledInstance(hinhWidth, hinhHeight, Image.SCALE_SMOOTH);
		ImageIcon scaledIcon = new ImageIcon(scaledImage);
		lblHinhAnhCuaHang.setIcon(scaledIcon);
	}

	public void resetAll() {
		chinhAnhHinhCuaHang(1);
		lblIndexHinhAnh.setText("1/4");
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		Object o = e.getSource();
		if (o.equals(btnTienLen)) {
			int index = Integer.parseInt(lblIndexHinhAnh.getText().split("/")[0]);
			if (index < 4) {
				index++;
				chinhAnhHinhCuaHang(index);
				lblIndexHinhAnh.setText(index + "/4");
			}
		} else if (o.equals(btnLuiXuong)) {
			int index = Integer.parseInt(lblIndexHinhAnh.getText().split("/")[0]);
			if (index > 1) {
				index--;
				chinhAnhHinhCuaHang(index);
				lblIndexHinhAnh.setText(index + "/4");
			}
		}

	}

//	public static void main(String[] args) {
//		try {
//			UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		SwingUtilities.invokeLater(() -> new TrangChu_GUI().setVisible(true));
//	}

}

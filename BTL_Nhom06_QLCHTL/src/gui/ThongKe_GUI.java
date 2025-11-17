package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import common.UIStyle;
import connectDB.connectDB;
import dao.HoaDon_DAO;
import entity.HoaDon;
import entity.PhieuNhap;

public class ThongKe_GUI extends JPanel implements ActionListener {

//	Phần Main chính
	private JLabel lblTitle, lblNhanVienTK, lblTuNgay, lblDenNgay, lblTongHoaDon, lblTongDoanhThu, lblPhuongThuc;
	private JPanel pTitle;
	private JPanel pThongKe, pThongtinTK;
	private Box bLocTK, bThongTinTien;
	private JTextField txtTuNgay, txtDenNgay, txtTongHoaDon, txtTongDoanhThu;
	private String[] phuongThuc = { "Tất cả", "Tiền mặt", "Chuyển khoản", "Quẹt thẻ" };
	private JButton btnLocTK;

	private String[] colThongKe = { "Mã hóa đơn", "Ngày lập", "Nhân viên lập", "Tổng tiền", "Phương thức thanh toán",
			"Khách hàng" };
	private JTable tablThongKe;
	private DefaultTableModel modelThongKe;
	private TableRowSorter<DefaultTableModel> sorterThongKe;
	private JScrollPane scrThongKe;
	private JComboBox cbPhuongThuc;

//	Xử lý phần Thống kê danh thu
	private HoaDon_DAO hoaDon_DAO = new HoaDon_DAO();
	private ArrayList<HoaDon> dsHoaDon;
	private LocalDate ngayHienTai = LocalDate.now();
	private DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	public ThongKe_GUI() {
		setLayout(new BorderLayout());
		try {
			connectDB.getInstance().connect();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		add(pTitle = new JPanel(), BorderLayout.NORTH);
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
//		pTitleTHD.setBorder(BorderFactory.createEmptyBorder(0,0,10,0));
		pTitle.add(lblTitle = new JLabel("Thống kê doanh thu", JLabel.CENTER));
		lblTitle.setFont(UIStyle.FONT_TITLE_CHUNG);
		lblTitle.setForeground(UIStyle.COLOR_TITLE_CHUNG);

//		Phần main thống kê danh thu:
		add(pThongKe = new JPanel(new BorderLayout()), BorderLayout.CENTER);
		pThongKe.add(pThongtinTK = new JPanel(new BorderLayout()), BorderLayout.CENTER);

//		pThongtinTK.setLayout(new BoxLayout(pThongtinTK, BoxLayout.Y_AXIS));

//		Phần bản thống k
		modelThongKe = new DefaultTableModel(colThongKe, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tablThongKe = new JTable(modelThongKe);
		tablThongKe.setRowHeight(30);

		sorterThongKe = new TableRowSorter<>(modelThongKe);
		tablThongKe.setRowSorter(sorterThongKe);

		pThongtinTK.add(bLocTK = new Box(BoxLayout.X_AXIS), BorderLayout.NORTH);
		bLocTK.setBorder(BorderFactory.createTitledBorder("Thông tin thống kê:"));
		bLocTK.add(Box.createHorizontalStrut(20));
		bLocTK.add(lblTuNgay = new JLabel("Từ ngày: "));
		bLocTK.add(txtTuNgay = new JTextField(10));
		bLocTK.add(Box.createHorizontalStrut(20));
		bLocTK.add(lblDenNgay = new JLabel("Đến ngày: "));
		bLocTK.add(txtDenNgay = new JTextField(10));
		bLocTK.add(Box.createHorizontalStrut(10));
		bLocTK.add(btnLocTK = new JButton("Lọc"));
		bLocTK.add(Box.createHorizontalStrut(20));
		bLocTK.add(lblPhuongThuc = new JLabel("Phương thức: "));
		bLocTK.add(cbPhuongThuc = new JComboBox<>(phuongThuc));
		bLocTK.add(Box.createHorizontalStrut(20));

		lblTuNgay.setFont(UIStyle.FONT_CHU);
		lblDenNgay.setFont(UIStyle.FONT_CHU);
		lblPhuongThuc.setFont(UIStyle.FONT_CHU);
		btnLocTK.setFont(UIStyle.FONT_CHU);
		cbPhuongThuc.setFont(UIStyle.FONT_CHU);

//		Lấy ngày hôm nay làm mặc định
		txtTuNgay.setText(ngayHienTai.format(dtf));
		txtDenNgay.setText(ngayHienTai.format(dtf));

		lblTuNgay.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		lblDenNgay.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		lblPhuongThuc.setPreferredSize(UIStyle.KICHTHUOC_LABLE);

		pThongtinTK.add(scrThongKe = new JScrollPane(tablThongKe), BorderLayout.CENTER);
		pThongtinTK.add(bThongTinTien = new Box(BoxLayout.X_AXIS), BorderLayout.SOUTH);

		bThongTinTien.setBorder(BorderFactory.createTitledBorder("Thông tin tổng:"));
		bThongTinTien.add(Box.createHorizontalStrut(20));
		bThongTinTien.add(lblTongHoaDon = new JLabel("Tổng hóa đơn: "));
		bThongTinTien.add(txtTongHoaDon = new JTextField(10));
		bThongTinTien.add(Box.createHorizontalStrut(20));
		bThongTinTien.add(lblTongDoanhThu = new JLabel("Tổng doanh thu: "));
		bThongTinTien.add(txtTongDoanhThu = new JTextField(10));
		bThongTinTien.add(Box.createHorizontalStrut(20));

		lblTongHoaDon.setFont(UIStyle.FONT_CHU);
		lblTongDoanhThu.setFont(UIStyle.FONT_CHU);
		txtTongHoaDon.setFont(UIStyle.FONT_CHU);
		txtTongDoanhThu.setFont(UIStyle.FONT_CHU);
		lblTongHoaDon.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		lblTongDoanhThu.setPreferredSize(UIStyle.KICHTHUOC_LABLE);
		txtTongHoaDon.setEditable(false);
		txtTongDoanhThu.setEditable(false);

		refreshDataHoaDon();
		btnLocTK.addActionListener(this);
		cbPhuongThuc.addActionListener(this);

//		
	}

	private void refreshDataHoaDon() {
		// TODO Auto-generated method stub
		modelThongKe.setRowCount(0);
		dsHoaDon = hoaDon_DAO.docTuBangHoaDon();
		for (HoaDon hd : dsHoaDon) {
			modelThongKe.addRow(hd.addToRowTable());
		}
		tinhTongHoaDonVaDoanhThu(dsHoaDon);

	}

	private void locTheoPhuongThuc() {
		if (cbPhuongThuc.getSelectedIndex() == 0) {
			refreshDataHoaDon();
		} else {
			String phuongThucChon = cbPhuongThuc.getSelectedItem().toString();
			ArrayList<HoaDon> dsLoc = new ArrayList<>();
			for (HoaDon hd : dsHoaDon) {
				if (hd.getPhuongThucThanhToan().equals(phuongThucChon)) {
					dsLoc.add(hd);
				}
			}
			modelThongKe.setRowCount(0);
			for (HoaDon hd : dsLoc) {
				modelThongKe.addRow(hd.addToRowTable());
			}
			tinhTongHoaDonVaDoanhThu(dsLoc);
		}

	}

	private void locTheoNgay() {
		// TODO Auto-generated method stub
		String tuNgayText = txtTuNgay.getText().trim();
		String denNgayText = txtDenNgay.getText().trim();
		String regexNgay = "^\\d{2}/\\d{2}/\\d{4}$";
		LocalDate tuNgay = ngayHienTai;
		LocalDate denNgay = ngayHienTai;
		try {
			tuNgay = tuNgayText.matches(regexNgay) ? LocalDate.parse(tuNgayText, dtf) : ngayHienTai;
			denNgay = denNgayText.matches(regexNgay) ? LocalDate.parse(denNgayText, dtf) : ngayHienTai;
			if (tuNgay.isAfter(ngayHienTai))
				tuNgay = ngayHienTai;
			if (denNgay.isAfter(ngayHienTai))
				denNgay = ngayHienTai;
			if (denNgay.isBefore(tuNgay))
				denNgay = tuNgay;
			if (tuNgay.isAfter(denNgay))
				tuNgay = denNgay;

			txtTuNgay.setText(dtf.format(tuNgay));
			txtDenNgay.setText(dtf.format(denNgay));

		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Định dạng ngày không hợp lệ! (dd/MM/yyyy)");
			return;
		}

		dsHoaDon = hoaDon_DAO.layDSHDTheoKhoangNgay(tuNgay, denNgay);
		modelThongKe.setRowCount(0);
		for (HoaDon hd : dsHoaDon) {
			modelThongKe.addRow(hd.addToRowTable());
		}
		tinhTongHoaDonVaDoanhThu(dsHoaDon);
	}

	private void tinhTongHoaDonVaDoanhThu(ArrayList<HoaDon> dsHoaDon) {
		int tongHoaDon = dsHoaDon.size();
		double tongDoanhThu = 0;
		for (HoaDon hd : dsHoaDon) {
			tongDoanhThu += hd.getTongTien();
		}
		txtTongHoaDon.setText(String.valueOf(tongHoaDon));
		DecimalFormat df = new DecimalFormat("#,###");
		txtTongDoanhThu.setText(df.format(tongDoanhThu));
	}

	public void resetAll() {
		txtTuNgay.setText(ngayHienTai.format(dtf));
		txtDenNgay.setText(ngayHienTai.format(dtf));
		cbPhuongThuc.setSelectedIndex(0);
		refreshDataHoaDon();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		Object o = e.getSource();
		if (o.equals(btnLocTK)) {
			locTheoNgay();
		} else if (o.equals(cbPhuongThuc)) {
			locTheoPhuongThuc();
		}
	}

}

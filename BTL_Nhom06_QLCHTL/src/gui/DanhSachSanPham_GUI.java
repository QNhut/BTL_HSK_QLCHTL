package gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

import javax.swing.JScrollPane;

import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import common.UIStyle;

public class DanhSachSanPham_GUI extends JPanel {
	private JLabel lblSanPham, lblTimMaSP, lblLocLoaiSP, lblSoLuong;
	private JPanel pTitleSP, pMainSP, pTimSP, pSoLuong;
	private JButton btnTimMaSP, btnCapNhatHDSP;
	private JTextField txtTimMaSP, txtSoLuong;
	private JComboBox<String> cboLoaiSP = new JComboBox<String>();
	private String[] columnsSanPhan = { "Mã sản phẩm", "Hình ảnh", "Tên sản phẩm", "Loại sản phẩm", "Số lượng tồn",
			"Giả bán" };
	private JTable tableSanPham;
	private DefaultTableModel tableModelSanPham;
	private TableRowSorter<DefaultTableModel> sortedSanPham;
	private JScrollPane slpTableSP;

	public DanhSachSanPham_GUI() {
		setLayout(new BorderLayout());
		setBorder(BorderFactory.createEmptyBorder(20, 20, 0, 20));
		setBackground(UIStyle.COLOR_BACKGROUD);
//		Title sản phẩm
		add(pTitleSP = new JPanel(), BorderLayout.NORTH);
		pTitleSP.add(lblSanPham = new JLabel("Danh sách sản phẩm", JLabel.CENTER));
		pTitleSP.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
		lblSanPham.setFont(UIStyle.FONT_TITLE_SP);
		lblSanPham.setForeground(UIStyle.COLOR_BLUE);

//		Phần Main sản phẩm
		add(pMainSP = new JPanel(), BorderLayout.CENTER);
		pMainSP.setLayout(new BoxLayout(pMainSP, BoxLayout.Y_AXIS));
//		Phần tìm kiếm
		pMainSP.add(pTimSP = new JPanel(new FlowLayout(FlowLayout.LEFT)));
		pTimSP.add(lblTimMaSP = new JLabel("Mã sản phẩm: "));
		pTimSP.add(txtTimMaSP = new JTextField(10));
		pTimSP.add(btnTimMaSP = new JButton("Tìm"));
		pTimSP.add(Box.createHorizontalStrut(50));
		pTimSP.add(lblLocLoaiSP = new JLabel("Loại sản phẩm: "));
		pTimSP.add(cboLoaiSP);
		pMainSP.add(Box.createVerticalStrut(10));

		lblTimMaSP.setFont(UIStyle.FONT_LBLSanPham);
		btnTimMaSP.setFont(UIStyle.FONT_LBLSanPham);
		txtTimMaSP.setFont(UIStyle.FONT_LBLSanPham);
		lblLocLoaiSP.setFont(UIStyle.FONT_LBLSanPham);
		cboLoaiSP.setFont(UIStyle.FONT_LBLSanPham);

		cboLoaiSP.setPreferredSize(new Dimension(150, 32));
		txtTimMaSP.setPreferredSize(new Dimension(150, 32));

		tableModelSanPham = new DefaultTableModel(columnsSanPhan, 0) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		tableSanPham = new JTable(tableModelSanPham);
		tableSanPham.setRowHeight(30);

		sortedSanPham = new TableRowSorter<>(tableModelSanPham);
		tableSanPham.setRowSorter(sortedSanPham);
//      Giới hạn dòng
		int visibleRowsSP = 15;
		tableSanPham.setPreferredScrollableViewportSize(new Dimension(753, tableSanPham.getRowHeight() * visibleRowsSP));

//		 JScrollPane
		slpTableSP = new JScrollPane(tableSanPham);
		JPanel pTableSP = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
		pTableSP.add(slpTableSP);
		pMainSP.add(pTableSP);

//		Phần chi tiết sản phẩm: Phần Sout
		add(pSoLuong = new JPanel(), BorderLayout.SOUTH);
		pSoLuong.setBorder(BorderFactory.createTitledBorder(""));
		pSoLuong.add(lblSoLuong = new JLabel("Số lượng: "));
		pSoLuong.add(txtSoLuong = new JTextField(10));
		pSoLuong.add(Box.createHorizontalStrut(50));
		pSoLuong.add(btnCapNhatHDSP = new JButton("Cập nhật vào hoá đơn"));

		lblSoLuong.setFont(UIStyle.FONT_LBLSanPham);
		btnCapNhatHDSP.setFont(UIStyle.FONT_LBLSanPham);
		txtSoLuong.setPreferredSize(new Dimension(150, 32));

	}

}

package customComponent;

import javax.swing.*;

import gui.Main_GUI;

import java.awt.*;
import java.util.ArrayList;


public class MenuBarPanel extends JPanel {
    private ArrayList<MenuButton> menuButtons = new ArrayList<>();
    private Main_GUI mainFrame;

    public MenuBarPanel(Main_GUI mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));
        setBackground(Color.WHITE);

        addMenuButton(new MenuButton("Trang chủ", "image/icon/house.png"), "TrangChu");
        addMenuButton(new MenuButton("Tạo đơn hàng", "image/icon/invoice.png"), "TaoDonHang");
        addMenuButton(new MenuButton("Quản lý sản phẩm", "image/icon/box.png"), "SanPham");
        addMenuButton(new MenuButton("Nhập hàng", "image/icon/shopping.png"), "NhapHang");
        addMenuButton(new MenuButton("Thống kê", "image/icon/analytics.png"), "ThongKe");
        addMenuButton(new MenuButton("Quản lý khách hàng", "image/icon/client.png"), "KhachHang");
        addMenuButton(new MenuButton("Quản lý nhân viên", "image/icon/staff.png"), "NhanVien");
       

        if (!menuButtons.isEmpty()) {
            menuButtons.get(0).setSelected(true);
        }
    }

    private void addMenuButton(MenuButton btn, String pageName) {
        menuButtons.add(btn);
        add(btn);

        btn.getMainButton().addActionListener(e -> {
            for (MenuButton mb : menuButtons) {
                mb.setSelected(mb == btn);
            }
            mainFrame.showPage(pageName);
        });
    }
}

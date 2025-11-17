package customComponent;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MenuButton extends JPanel {
    private JButton mainButton;
    private ImageIcon icon;
    private boolean selected = false;

    public MenuButton(String text, String iconPath, String... subItems) {
        setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));
        setBackground(Color.WHITE);
//        Icon
        if (iconPath != null && !iconPath.isEmpty()) {
            ImageIcon originalIcon = new ImageIcon(iconPath);
            Image scaledImage = originalIcon.getImage().getScaledInstance(22, 22, Image.SCALE_SMOOTH);
            icon = new ImageIcon(scaledImage);
        }
//        Nút chính
        mainButton = new JButton(text, icon);
        mainButton.setFocusPainted(false);
        mainButton.setOpaque(true);
        mainButton.setBackground(Color.WHITE);
        mainButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        mainButton.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        mainButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        mainButton.setHorizontalAlignment(SwingConstants.LEFT);

//        Hiệu ứng hover cho nút chính
        mainButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (!selected) {
                    mainButton.setBackground(new Color(124, 163, 206));
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!selected) {
                    mainButton.setBackground(Color.WHITE);
                }
            }
        });


        add(mainButton);
    }
    public void setSelected(boolean isSelected) {
        this.selected = isSelected;
        if (isSelected) {
            mainButton.setBackground(new Color(124, 163, 206));
            mainButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        } else {
            mainButton.setBackground(Color.WHITE);
            mainButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        }
    }

    public JButton getMainButton() {
        return mainButton;
    }
    
}

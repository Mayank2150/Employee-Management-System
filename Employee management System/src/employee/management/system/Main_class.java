package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main_class extends JFrame {

    Main_class() {
        setTitle("Employee Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(false);

        // Background Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/home3.png"));
        Image i2 = i1.getImage().getScaledInstance(1120, 630, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel background = new JLabel(i3);
        background.setBounds(0, 0, 1120, 630);
        add(background);

        // Glass-like overlay panel
        JPanel overlay = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setColor(new Color(255, 255, 255, 60));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            }
        };
        overlay.setBounds(300, 100, 520, 400);
        overlay.setOpaque(false);
        overlay.setLayout(null);
        background.add(overlay);

        // Heading Label
        JLabel heading = new JLabel("Employee Management System");
        heading.setBounds(40, 30, 440, 40);
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 29));
        overlay.add(heading);

        // Buttons with style
        JButton add = createAnimatedButton("➕ Add Employee", 60, 120, new Color(72, 219, 251), new Color(19, 84, 122));
        JButton view = createAnimatedButton("📋 View Employee", 280, 120, new Color(253, 114, 114), new Color(131, 58, 180));
        JButton remove = createAnimatedButton("❌ Remove Employee", 60, 220, new Color(4, 33, 66), new Color(225, 16, 16));
        JButton about = createAnimatedButton("➕ About", 280, 220, new Color(20, 2, 48), new Color(225, 29, 59));

        overlay.add(add);
        overlay.add(view);
        overlay.add(remove);
        overlay.add(about);


        // Action Listeners
        add.addActionListener(e -> new AddEmployee());
        view.addActionListener(e -> new View_employee());
        remove.addActionListener(e -> new Remove_emp());
       // about.addActionListener(e -> new showAboutDialog());


        setSize(1120, 630);
        setLocationRelativeTo(null);
        setLayout(null);
        setVisible(true);
    }

    private JButton createAnimatedButton(String text, int x, int y, Color startColor, Color endColor) {
        JButton button = new JButton(text) {
            float scale = 1f;

            {
                setContentAreaFilled(false);
                setFocusPainted(false);
                setForeground(Color.WHITE);
                setFont(new Font("Segoe UI", Font.BOLD, 14));
                setBounds(x, y, 180, 50);
                setCursor(new Cursor(Cursor.HAND_CURSOR));
                setBorder(BorderFactory.createEmptyBorder());

                // Mouse hover animation
                addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) {
                        setSize((int) (getWidth() * 1.05), (int) (getHeight() * 1.05));
                        setLocation(getX() - 5, getY() - 3);
                    }

                    public void mouseExited(MouseEvent e) {
                        setSize(180, 50);
                        setLocation(x, y);
                    }
                });
            }







            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, startColor, getWidth(), getHeight(), endColor);
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                super.paintComponent(g2);
                g2.dispose();
            }

            public void paint(Graphics g) {
                setOpaque(false);
                super.paint(g);
            }
        };

        return button;
    }

    public static void main(String[] args) {
        new Main_class();
    }
}

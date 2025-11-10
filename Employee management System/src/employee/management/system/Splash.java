package employee.management.system;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame {

    Splash() {
        // Remove default window decorations for a sleek look
        setUndecorated(true);

        // Load and scale the background image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/front.gif"));
        Image i2 = i1.getImage().getScaledInstance(1170, 650, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 1170, 650);
        add(image);

        // Add a progress bar (optional visual feedback)
        JProgressBar progressBar = new JProgressBar();
        progressBar.setIndeterminate(true);
        progressBar.setBackground(Color.WHITE);
        progressBar.setForeground(new Color(50, 150, 250));
        progressBar.setBounds(50, 600, 1070, 20);
        image.add(progressBar);

        setSize(1170, 650);
        setLocationRelativeTo(null); // Center on screen
        setLayout(null);
        setVisible(true);

        // Sleep for a while then switch to Login screen
        try {
            Thread.sleep(5000);
            setVisible(false);
            new Login();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Splash(); // Fixed from calling Login directly
    }
}

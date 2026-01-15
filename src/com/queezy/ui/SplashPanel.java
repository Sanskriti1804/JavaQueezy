package com.queezy.ui;


import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.*;

import com.queezy.AppFrame;
import com.queezy.util.Assets;
import com.queezy.util.Ui;

public class SplashPanel extends JPanel {

    private final AppFrame appFrame;
    private Image bgImage;
    private final ImageIcon logoIcon;

    public SplashPanel(AppFrame appFrame) {
        this.appFrame = appFrame;
        this.logoIcon = Assets.loadLogo();
        setLayout(new BorderLayout());
        setOpaque(false);

        ImageIcon bgIcon = Assets.loadBackgroundGraph();
        if (bgIcon != null) {
            this.bgImage = bgIcon.getImage();
        }

        JPanel center = new JPanel();
        center.setOpaque(false);

        int logoWidth = 520;  // change width here
        int logoHeight = 520; // change height here
        Image scaledLogo = logoIcon.getImage().getScaledInstance(logoWidth, logoHeight, Image.SCALE_SMOOTH);


        JLabel logoLabel = new JLabel(new ImageIcon(scaledLogo));
        logoLabel.setAlignmentX(CENTER_ALIGNMENT);


        center.add(javax.swing.Box.createVerticalGlue());
        center.add(logoLabel);
        center.add(javax.swing.Box.createVerticalStrut(18));
        center.add(javax.swing.Box.createVerticalStrut(6));
        center.add(javax.swing.Box.createVerticalGlue());

        add(center, BorderLayout.CENTER);
    }

    public void startAutoTransition() {
        Timer timer = new Timer(5200, e -> appFrame.showScreen(AppFrame.SCREEN_LOGIN));
        timer.setRepeats(false);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (bgImage != null) {
            g2.drawImage(bgImage, 0, 0, getWidth(), getHeight(), null);
        } else {
            g2.setColor(Ui.COLOR_BG);
            g2.fillRect(0, 0, getWidth(), getHeight());
        }

        g2.dispose();
    }
}



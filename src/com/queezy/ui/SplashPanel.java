package com.queezy.ui;


import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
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

        JLabel logoLabel = new JLabel(logoIcon);
        logoLabel.setAlignmentX(CENTER_ALIGNMENT);

        JLabel title = new JLabel("Queezy");
        title.setFont(Assets.primaryFont(28f));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel subtitle = Ui.mutedLabel("Smart quiz analytics for modern learners");
        subtitle.setAlignmentX(CENTER_ALIGNMENT);

        center.add(javax.swing.Box.createVerticalGlue());
        center.add(logoLabel);
        center.add(javax.swing.Box.createVerticalStrut(18));
        center.add(title);
        center.add(javax.swing.Box.createVerticalStrut(6));
        center.add(subtitle);
        center.add(javax.swing.Box.createVerticalGlue());

        add(center, BorderLayout.CENTER);
    }

    public void startAutoTransition() {
        Timer timer = new Timer(2200, e -> appFrame.showScreen(AppFrame.SCREEN_LOGIN));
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



package com.queezy.ui;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import com.queezy.AppFrame;
import com.queezy.util.Assets;
import com.queezy.util.Ui;

public class LoginPanel extends JPanel {

    private final AppFrame appFrame;
    private Image bgImage;

    private final JTextField usernameField;
    private final JTextField nameField;
    private final JPasswordField passwordField;

    public LoginPanel(AppFrame appFrame) {
        this.appFrame = appFrame;
        setLayout(new BorderLayout());
        setOpaque(false);

        ImageIcon bgIcon = Assets.loadBackgroundGraph();
        if (bgIcon != null) {
            this.bgImage = bgIcon.getImage();
        }

        JPanel rightCard = new JPanel();
        rightCard.setOpaque(false);
        rightCard.setLayout(new BorderLayout());

        JPanel content = new JPanel();
        content.setOpaque(true);
        content.setBackground(new Color(18, 20, 36, 220));
        content.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JLabel heading = Ui.titleLabel("Welcome back");
        JLabel sub = Ui.subtitleLabel("Log in to view your quiz performance");

        content.add(heading);
        content.add(Box.createVerticalStrut(4));
        content.add(sub);
        content.add(Box.createVerticalStrut(18));

        JLabel usernameLabel = Ui.mutedLabel("Username");
        usernameField = Ui.textField();
        Ui.setPreferredHeight(usernameField, 38);

        JLabel nameLabel = Ui.mutedLabel("Name");
        nameField = Ui.textField();
        Ui.setPreferredHeight(nameField, 38);

        JLabel passwordLabel = Ui.mutedLabel("Password");
        passwordField = Ui.passwordField();
        Ui.setPreferredHeight(passwordField, 38);

        JButton loginButton = Ui.primaryButton("Login");
        loginButton.addActionListener(e -> validateAndLogin());

        content.add(usernameLabel);
        content.add(Box.createVerticalStrut(4));
        content.add(usernameField);
        content.add(Box.createVerticalStrut(10));

        content.add(nameLabel);
        content.add(Box.createVerticalStrut(4));
        content.add(nameField);
        content.add(Box.createVerticalStrut(10));

        content.add(passwordLabel);
        content.add(Box.createVerticalStrut(4));
        content.add(passwordField);
        content.add(Box.createVerticalStrut(18));

        content.add(loginButton);

        rightCard.add(Box.createVerticalGlue(), BorderLayout.NORTH);
        rightCard.add(content, BorderLayout.CENTER);
        rightCard.add(Box.createVerticalGlue(), BorderLayout.SOUTH);

        JPanel rightWrapper = new JPanel();
        rightWrapper.setOpaque(false);
        rightWrapper.setLayout(new BorderLayout());
        rightWrapper.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 80));
        rightWrapper.add(rightCard, BorderLayout.CENTER);

        add(rightWrapper, BorderLayout.EAST);
    }

    public void clearFields() {
        usernameField.setText("");
        nameField.setText("");
        passwordField.setText("");
    }

    private void validateAndLogin() {
        String username = usernameField.getText().trim();
        String name = nameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (username.isEmpty() || name.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields.",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Basic validation only; accept any non-empty credentials
        appFrame.onLoginSuccess(username, name);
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



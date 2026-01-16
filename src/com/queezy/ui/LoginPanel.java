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
import java.awt.Font;
import java.awt.Dimension;

import com.queezy.AppFrame;
import com.queezy.util.Assets;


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

        JPanel centerWrapper = new JPanel();
        centerWrapper.setOpaque(false);
        centerWrapper.setLayout(new BorderLayout());

        JPanel card = new JPanel();
        card.setOpaque(true);
        card.setBackground(new Color(181, 140, 99, 220));
        card.setBorder(BorderFactory.createEmptyBorder(50, 60, 50, 60));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("WELCOME");
        heading.setFont(heading.getFont().deriveFont(Font.BOLD, 36f));
        heading.setForeground(new Color(0, 0, 0, 200));
        heading.setAlignmentX(CENTER_ALIGNMENT);

        card.add(heading);
        card.add(Box.createVerticalStrut(40));

        JLabel usernameLabel = new JLabel("USERNAME");
        usernameLabel.setFont(usernameLabel.getFont().deriveFont(Font.BOLD, 18f));
        usernameLabel.setForeground(new Color(101, 67, 33));
        usernameLabel.setAlignmentX(CENTER_ALIGNMENT);

        usernameField = new JTextField();
        usernameField.setMaximumSize(new Dimension(250, 40));
        usernameField.setBackground(new Color(245, 240, 230));
        usernameField.setAlignmentX(CENTER_ALIGNMENT);

        JLabel nameLabel = new JLabel("NAME");
        nameLabel.setFont(nameLabel.getFont().deriveFont(Font.BOLD, 18f));
        nameLabel.setForeground(new Color(101, 67, 33));
        nameLabel.setAlignmentX(CENTER_ALIGNMENT);

        nameField = new JTextField();
        nameField.setMaximumSize(new Dimension(250, 40));
        nameField.setBackground(new Color(245, 240, 230));
        nameField.setAlignmentX(CENTER_ALIGNMENT);


        JLabel passwordLabel = new JLabel("PASSWORD");
        passwordLabel.setFont(passwordLabel.getFont().deriveFont(Font.BOLD, 18f));
        passwordLabel.setForeground(new Color(101, 67, 33));
        passwordLabel.setAlignmentX(CENTER_ALIGNMENT);

        passwordField = new JPasswordField();
        passwordField.setMaximumSize(new Dimension(250, 40));
        passwordField.setBackground(new Color(245, 240, 230));
        passwordField.setAlignmentX(CENTER_ALIGNMENT);

        // Login button
        JButton loginButton = new JButton("LOGIN");
        loginButton.setFont(loginButton.getFont().deriveFont(Font.BOLD, 20f)); // bigger button
        loginButton.setBackground(new Color(101, 67, 33)); // dark brown
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setMaximumSize(new Dimension(200, 45));
        loginButton.setAlignmentX(CENTER_ALIGNMENT);
        loginButton.addActionListener(e -> validateAndLogin());


        card.add(usernameLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(usernameField);
        card.add(Box.createVerticalStrut(20));

        card.add(nameLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(nameField);
        card.add(Box.createVerticalStrut(20));

        card.add(passwordLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(passwordField);
        card.add(Box.createVerticalStrut(30));

        card.add(loginButton);


        centerWrapper.add(Box.createVerticalGlue(), BorderLayout.NORTH);
        centerWrapper.add(card, BorderLayout.CENTER);
        centerWrapper.add(Box.createVerticalGlue(), BorderLayout.SOUTH);

        add(centerWrapper, BorderLayout.CENTER);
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
            g2.setColor(new Color(245, 240, 230, 0));
            g2.fillRect(0, 0, getWidth(), getHeight());
        }

        g2.dispose();
    }
}

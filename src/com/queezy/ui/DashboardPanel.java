package com.queezy.ui;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import com.queezy.AppFrame;
import com.queezy.model.QuizAttempt;
import com.queezy.model.QuizStats;
import com.queezy.util.Assets;
import com.queezy.util.Ui;

public class DashboardPanel extends JPanel {

    private final AppFrame appFrame;
    private final QuizStats stats;
    private Image bgImage;

    private final JLabel greetingLabel;
    private final JLabel summaryLabel;

    public DashboardPanel(AppFrame appFrame) {
        this.appFrame = appFrame;
        this.stats = new QuizStats();

        setLayout(new BorderLayout());
        setOpaque(false);

        ImageIcon bgIcon = Assets.loadDashboardBackground();
        if (bgIcon == null) {
            bgIcon = Assets.loadBackgroundGraph();
        }
        if (bgIcon != null) {
            this.bgImage = bgIcon.getImage();
        }

        // Top bar
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));

        greetingLabel = Ui.titleLabel("Welcome, User");
        summaryLabel = Ui.subtitleLabel("Here is a quick overview of your quizzes");

        JPanel titleCol = new JPanel();
        titleCol.setOpaque(false);
        titleCol.setLayout(new BoxLayout(titleCol, BoxLayout.Y_AXIS));
        titleCol.add(greetingLabel);
        titleCol.add(Box.createVerticalStrut(4));
        titleCol.add(summaryLabel);

        JButton logout = Ui.primaryButton("Logout");
        logout.setBackground(new Color(70, 80, 110));
        logout.addActionListener(e -> appFrame.onLogout());

        top.add(titleCol, BorderLayout.WEST);
        top.add(logout, BorderLayout.EAST);

        // Center content with cards
        JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false);
        center.setBorder(BorderFactory.createEmptyBorder(0, 24, 24, 24));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 0, 16, 16);
        gbc.fill = GridBagConstraints.BOTH;

        // Main quiz status card
        JPanel mainCard = Ui.cardPanel();
        mainCard.setLayout(new BoxLayout(mainCard, BoxLayout.Y_AXIS));

        QuizAttempt latest = stats.getLatestAttempt();
        String title = latest != null ? latest.getTitle() : "No quizzes yet";
        int totalQ = latest != null ? latest.getTotalQuestions() : 0;
        int correct = latest != null ? latest.getCorrectAnswers() : 0;
        int score = latest != null ? latest.getScorePercent() : 0;

        JLabel mainTitle = Ui.subtitleLabel("Current Quiz");
        mainTitle.setForeground(Ui.COLOR_TEXT_MUTED);

        JLabel quizName = new JLabel(title);
        quizName.setFont(Assets.primaryFont(18f));
        quizName.setForeground(Ui.COLOR_TEXT);

        JLabel scoreLabel = new JLabel(score + "%");
        scoreLabel.setFont(Assets.primaryFont(32f));
        scoreLabel.setForeground(Ui.COLOR_PRIMARY);

        JLabel detailLabel = Ui.mutedLabel(
                "Correct " + correct + " / " + totalQ + " questions"
        );

        JLabel statusLabel = new JLabel(latest != null && latest.isPassed() ? "Passed" : "Not passed");
        statusLabel.setFont(Assets.primaryFont(13f));
        statusLabel.setForeground(latest != null && latest.isPassed()
                ? Ui.COLOR_ACCENT_SUCCESS
                : Ui.COLOR_ACCENT_FAIL);

        mainCard.add(mainTitle);
        mainCard.add(Box.createVerticalStrut(8));
        mainCard.add(quizName);
        mainCard.add(Box.createVerticalStrut(12));
        mainCard.add(scoreLabel);
        mainCard.add(Box.createVerticalStrut(4));
        mainCard.add(detailLabel);
        mainCard.add(Box.createVerticalStrut(6));
        mainCard.add(statusLabel);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.6;
        gbc.weighty = 0.7;
        center.add(mainCard, gbc);

        // Right column metrics
        JPanel metricsCol = new JPanel();
        metricsCol.setOpaque(false);
        metricsCol.setLayout(new BoxLayout(metricsCol, BoxLayout.Y_AXIS));

        JPanel totalCard = Ui.cardPanel();
        totalCard.setLayout(new BoxLayout(totalCard, BoxLayout.Y_AXIS));
        JLabel totalLabel = Ui.mutedLabel("Total quizzes attempted");
        JLabel totalValue = new JLabel(String.valueOf(stats.getTotalAttempts()));
        totalValue.setFont(Assets.primaryFont(20f));
        totalValue.setForeground(Ui.COLOR_TEXT);
        totalCard.add(totalLabel);
        totalCard.add(Box.createVerticalStrut(6));
        totalCard.add(totalValue);

        JPanel avgCard = Ui.cardPanel();
        avgCard.setLayout(new BoxLayout(avgCard, BoxLayout.Y_AXIS));
        JLabel avgLabel = Ui.mutedLabel("Average score");
        JLabel avgValue = new JLabel(stats.getAverageScore() + "%");
        avgValue.setFont(Assets.primaryFont(20f));
        avgValue.setForeground(Ui.COLOR_TEXT);
        avgCard.add(avgLabel);
        avgCard.add(Box.createVerticalStrut(6));
        avgCard.add(avgValue);

        JPanel passCard = Ui.cardPanel();
        passCard.setLayout(new BoxLayout(passCard, BoxLayout.Y_AXIS));
        JLabel passLabel = Ui.mutedLabel("Quizzes passed");
        JLabel passValue = new JLabel(stats.getPassCount() + "/" + stats.getTotalAttempts());
        passValue.setFont(Assets.primaryFont(20f));
        passValue.setForeground(Ui.COLOR_TEXT);
        passCard.add(passLabel);
        passCard.add(Box.createVerticalStrut(6));
        passCard.add(passValue);

        metricsCol.add(totalCard);
        metricsCol.add(Box.createVerticalStrut(10));
        metricsCol.add(avgCard);
        metricsCol.add(Box.createVerticalStrut(10));
        metricsCol.add(passCard);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.4;
        gbc.weighty = 0.7;
        center.add(metricsCol, gbc);

        // Bottom: list of attempts
        JPanel attemptsCard = Ui.cardPanel();
        attemptsCard.setLayout(new BorderLayout());
        attemptsCard.setPreferredSize(new Dimension(0, 180));

        JLabel attemptsTitle = Ui.subtitleLabel("Quiz history");
        attemptsCard.add(attemptsTitle, BorderLayout.NORTH);

        JPanel listPanel = new JPanel();
        listPanel.setOpaque(false);
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        for (QuizAttempt a : stats.getAttempts()) {
            JPanel row = new JPanel(new BorderLayout());
            row.setOpaque(false);
            row.setBorder(BorderFactory.createEmptyBorder(6, 0, 6, 0));

            JLabel name = new JLabel(a.getTitle());
            name.setFont(Assets.primaryFont(14f));
            name.setForeground(Ui.COLOR_TEXT);

            JLabel meta = Ui.mutedLabel(
                    a.getScorePercent() + "%  •  " + a.getCorrectAnswers() + "/" + a.getTotalQuestions()
            );

            JPanel left = new JPanel();
            left.setOpaque(false);
            left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
            left.add(name);
            left.add(meta);

            JLabel status = new JLabel(a.isPassed() ? "Pass" : "Fail");
            status.setFont(Assets.primaryFont(12f));
            status.setForeground(a.isPassed() ? Ui.COLOR_ACCENT_SUCCESS : Ui.COLOR_ACCENT_FAIL);

            row.add(left, BorderLayout.WEST);
            row.add(status, BorderLayout.EAST);

            listPanel.add(row);
            listPanel.add(new javax.swing.JSeparator());
        }

        JScrollPane scrollPane = new JScrollPane(listPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setOpaque(false);

        attemptsCard.add(scrollPane, BorderLayout.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 0.3;
        gbc.insets = new Insets(16, 0, 0, 0);
        center.add(attemptsCard, gbc);

        add(top, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);

        // Bottom logout aligned left (thin strip)
        JPanel bottomBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomBar.setOpaque(false);
        bottomBar.setBorder(BorderFactory.createEmptyBorder(0, 24, 16, 24));
        JButton bottomLogout = Ui.primaryButton("Logout");
        bottomLogout.setBackground(new Color(70, 80, 110));
        bottomLogout.addActionListener(e -> appFrame.onLogout());
        bottomBar.add(bottomLogout);
        add(bottomBar, BorderLayout.SOUTH);
    }

    public void setUserContext(String username, String name) {
        greetingLabel.setText("Welcome, " + name);
        summaryLabel.setText("Signed in as " + username + " • Dashboard overview");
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



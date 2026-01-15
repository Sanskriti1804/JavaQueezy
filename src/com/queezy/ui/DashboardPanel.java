package com.queezy.ui;

import com.queezy.AppFrame;
import com.queezy.model.QuizAttempt;
import com.queezy.model.QuizResult;
import com.queezy.model.QuizStats;
import com.queezy.util.Assets;
import com.queezy.util.Ui;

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

public class DashboardPanel extends JPanel {

    private final AppFrame appFrame;
    private final QuizStats stats;
    private Image bgImage;

    private final JLabel greetingLabel;
    private final JLabel summaryLabel;

    // Main card labels
    private final JLabel quizNameLabel;
    private final JLabel scoreLabel;
    private final JLabel detailLabel;
    private final JLabel statusLabel;

    // Metrics labels
    private final JLabel totalValueLabel;
    private final JLabel avgValueLabel;
    private final JLabel passValueLabel;

    private final JPanel attemptsListPanel;

    private QuizResult lastResult;

    public DashboardPanel(AppFrame appFrame, QuizStats stats) {
        this.appFrame = appFrame;
        this.stats = stats;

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

        JLabel mainTitle = Ui.subtitleLabel("Last Quiz");
        mainTitle.setForeground(Ui.COLOR_TEXT_MUTED);

        quizNameLabel = new JLabel("No quizzes yet");
        quizNameLabel.setFont(Assets.primaryFont(18f));
        quizNameLabel.setForeground(Ui.COLOR_TEXT);

        scoreLabel = new JLabel("0%");
        scoreLabel.setFont(Assets.primaryFont(32f));
        scoreLabel.setForeground(Ui.COLOR_PRIMARY);

        detailLabel = Ui.mutedLabel("Correct 0 / 0 questions");

        statusLabel = new JLabel("Not attempted");
        statusLabel.setFont(Assets.primaryFont(13f));
        statusLabel.setForeground(Ui.COLOR_TEXT_MUTED);

        mainCard.add(mainTitle);
        mainCard.add(Box.createVerticalStrut(8));
        mainCard.add(quizNameLabel);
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
        totalValueLabel = new JLabel("0");
        totalValueLabel.setFont(Assets.primaryFont(20f));
        totalValueLabel.setForeground(Ui.COLOR_TEXT);
        totalCard.add(totalLabel);
        totalCard.add(Box.createVerticalStrut(6));
        totalCard.add(totalValueLabel);

        JPanel avgCard = Ui.cardPanel();
        avgCard.setLayout(new BoxLayout(avgCard, BoxLayout.Y_AXIS));
        JLabel avgLabel = Ui.mutedLabel("Average score");
        avgValueLabel = new JLabel("0%");
        avgValueLabel.setFont(Assets.primaryFont(20f));
        avgValueLabel.setForeground(Ui.COLOR_TEXT);
        avgCard.add(avgLabel);
        avgCard.add(Box.createVerticalStrut(6));
        avgCard.add(avgValueLabel);

        JPanel passCard = Ui.cardPanel();
        passCard.setLayout(new BoxLayout(passCard, BoxLayout.Y_AXIS));
        JLabel passLabel = Ui.mutedLabel("Quizzes passed");
        passValueLabel = new JLabel("0/0");
        passValueLabel.setFont(Assets.primaryFont(20f));
        passValueLabel.setForeground(Ui.COLOR_TEXT);
        passCard.add(passLabel);
        passCard.add(Box.createVerticalStrut(6));
        passCard.add(passValueLabel);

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

        attemptsListPanel = new JPanel();
        attemptsListPanel.setOpaque(false);
        attemptsListPanel.setLayout(new BoxLayout(attemptsListPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(attemptsListPanel);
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

        // Initial render based on current stats
        refreshFromStats();
    }

    public void setUserContext(String username, String name) {
        greetingLabel.setText("Welcome, " + name);
        summaryLabel.setText("Signed in as " + username + " • Dashboard overview");
    }

    public void setLastResult(QuizResult result) {
        this.lastResult = result;
    }

    public void refreshFromStats() {
        QuizAttempt latest = stats.getLatestAttempt();
        if (latest == null && lastResult != null) {
            latest = new QuizAttempt(
                    lastResult.getQuizTitle(),
                    lastResult.getTotalQuestions(),
                    lastResult.getCorrectAnswers()
            );
        }

        if (latest == null) {
            quizNameLabel.setText("No quizzes yet");
            scoreLabel.setText("0%");
            detailLabel.setText("Correct 0 / 0 questions");
            statusLabel.setText("Not attempted");
            statusLabel.setForeground(Ui.COLOR_TEXT_MUTED);
        } else {
            quizNameLabel.setText(latest.getTitle());
            scoreLabel.setText(latest.getScorePercent() + "%");
            detailLabel.setText("Correct " + latest.getCorrectAnswers()
                    + " / " + latest.getTotalQuestions() + " questions");

            boolean passed = latest.isPassed();
            statusLabel.setText(passed ? "Passed" : "Failed");
            statusLabel.setForeground(passed ? Ui.COLOR_ACCENT_SUCCESS : Ui.COLOR_ACCENT_FAIL);
        }

        totalValueLabel.setText(String.valueOf(stats.getTotalAttempts()));
        avgValueLabel.setText(stats.getAverageScore() + "%");
        passValueLabel.setText(stats.getPassCount() + "/" + stats.getTotalAttempts());

        // Rebuild history list
        attemptsListPanel.removeAll();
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

            attemptsListPanel.add(row);
            attemptsListPanel.add(new javax.swing.JSeparator());
        }

        attemptsListPanel.revalidate();
        attemptsListPanel.repaint();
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



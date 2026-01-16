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
import java.awt.*;

public class DashboardPanel extends JPanel {

    private final AppFrame appFrame;
    private final QuizStats stats;
    private Image bgImage;

    private final JLabel greetingLabel;
    private final JLabel summaryLabel;

    private final JLabel quizNameLabel;
    private final JLabel scoreLabel;
    private final JLabel detailLabel;
    private final JLabel statusLabel;

    private final JLabel totalValueLabel;
    private final JLabel avgValueLabel;
    private final JLabel passValueLabel;

    private final JPanel attemptsListPanel;

    private QuizResult lastResult;

    // UI palette (brown theme)
    private static final Color BROWN_PRIMARY = new Color(141, 85, 65);
    private static final Color BROWN_ACCENT = new Color(119, 69, 50);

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

        /* ---------- TOP ---------- */
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.setBorder(BorderFactory.createEmptyBorder(24, 32, 16, 32));

        greetingLabel = new JLabel("WELCOME, USER");
        greetingLabel.setFont(Assets.primaryFont(32f).deriveFont(java.awt.Font.BOLD));
        greetingLabel.setForeground(Color.BLACK);

        summaryLabel = Ui.subtitleLabel(""); // kept for functionality, not shown

        top.add(greetingLabel, BorderLayout.WEST);

        /* ---------- CENTER ---------- */
        JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false);
        center.setBorder(BorderFactory.createEmptyBorder(0, 32, 32, 32));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(0, 0, 0, 0);

        JPanel mainCard = Ui.cardPanel();
        mainCard.setLayout(new BoxLayout(mainCard, BoxLayout.Y_AXIS));
        mainCard.setBackground(BROWN_PRIMARY);
        mainCard.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        quizNameLabel = new JLabel("No quizzes yet");
        quizNameLabel.setFont(Assets.primaryFont(20f));
        quizNameLabel.setForeground(Color.WHITE);

        scoreLabel = new JLabel("0%");
        scoreLabel.setFont(Assets.primaryFont(36f));
        scoreLabel.setForeground(Color.WHITE);

        detailLabel = new JLabel("Correct 0 / 0 questions");
        detailLabel.setFont(Assets.primaryFont(14f));
        detailLabel.setForeground(new Color(245, 235, 230));

        statusLabel = new JLabel("Not attempted");
        statusLabel.setFont(Assets.primaryFont(14f));
        statusLabel.setForeground(new Color(235, 215, 205));

        mainCard.add(quizNameLabel);
        mainCard.add(Box.createVerticalStrut(16));
        mainCard.add(scoreLabel);
        mainCard.add(Box.createVerticalStrut(8));
        mainCard.add(detailLabel);
        mainCard.add(Box.createVerticalStrut(10));
        mainCard.add(statusLabel);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.weighty = 1;
        center.add(mainCard, gbc);

        /* ---------- BOTTOM ---------- */
        JPanel bottomBar = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomBar.setOpaque(false);
        bottomBar.setBorder(BorderFactory.createEmptyBorder(0, 32, 24, 32));

        JButton logout = Ui.primaryButton("Logout");
        logout.setBackground(BROWN_ACCENT);
        logout.setPreferredSize(new Dimension(140, 40));
        logout.addActionListener(e -> appFrame.onLogout());

        bottomBar.add(logout);

        add(top, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(bottomBar, BorderLayout.SOUTH);

        // Dummy holders (functionality untouched)
        totalValueLabel = new JLabel();
        avgValueLabel = new JLabel();
        passValueLabel = new JLabel();
        attemptsListPanel = new JPanel();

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
        } else {
            quizNameLabel.setText(latest.getTitle());
            scoreLabel.setText(latest.getScorePercent() + "%");
            detailLabel.setText("Correct " + latest.getCorrectAnswers()
                    + " / " + latest.getTotalQuestions() + " questions");

            boolean passed = latest.isPassed();
            statusLabel.setText(passed ? "Passed" : "Failed");
        }

        totalValueLabel.setText(String.valueOf(stats.getTotalAttempts()));
        avgValueLabel.setText(stats.getAverageScore() + "%");
        passValueLabel.setText(stats.getPassCount() + "/" + stats.getTotalAttempts());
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

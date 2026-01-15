package com.queezy.ui;

import com.queezy.AppFrame;
import com.queezy.model.Question;
import com.queezy.model.QuizResult;
import com.queezy.service.QuizService;
import com.queezy.util.Assets;
import com.queezy.util.Ui;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JToggleButton;
import javax.swing.JOptionPane;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;

/**
 * Quiz screen: shows one question at a time with 4 options.
 */
public class QuizPanel extends JPanel {

    private final AppFrame appFrame;
    private final QuizService quizService;

    private Image bgImage;

    private final JLabel lblTitle;
    private final JLabel lblQuestion;
    private final JLabel lblProgressText;
    private final JProgressBar progressBar;

    private final JToggleButton[] optionButtons = new JToggleButton[4];
    private final ButtonGroup optionGroup = new ButtonGroup();
    private final JButton submitButton;

    public QuizPanel(AppFrame appFrame, QuizService quizService) {
        this.appFrame = appFrame;
        this.quizService = quizService;

        setLayout(new BorderLayout());
        setOpaque(false);

        ImageIcon bgIcon = Assets.loadBackgroundGraph();
        if (bgIcon != null) {
            this.bgImage = bgIcon.getImage();
        }

        // Top bar with quiz title and progress
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));

        lblTitle = Ui.titleLabel("Java Basics Quiz");
        top.add(lblTitle, BorderLayout.WEST);

        JPanel progressPanel = new JPanel();
        progressPanel.setOpaque(false);
        progressPanel.setLayout(new BoxLayout(progressPanel, BoxLayout.Y_AXIS));

        lblProgressText = Ui.subtitleLabel("Question 1 / 10");
        progressBar = new JProgressBar();
        progressBar.setForeground(Ui.COLOR_PRIMARY);
        progressBar.setBackground(new Color(30, 32, 48));

        progressPanel.add(lblProgressText);
        progressPanel.add(Box.createVerticalStrut(4));
        progressPanel.add(progressBar);

        top.add(progressPanel, BorderLayout.EAST);

        // Center card with question & options
        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BorderLayout());
        center.setBorder(BorderFactory.createEmptyBorder(0, 24, 24, 24));

        JPanel card = Ui.cardPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        lblQuestion = new JLabel("Question text will appear here");
        lblQuestion.setFont(Assets.primaryFont(18f));
        lblQuestion.setForeground(Ui.COLOR_TEXT);
        lblQuestion.setAlignmentX(LEFT_ALIGNMENT);

        card.add(lblQuestion);
        card.add(Box.createVerticalStrut(18));

        for (int i = 0; i < optionButtons.length; i++) {
            JToggleButton btn = new JToggleButton("Option " + (i + 1));
            btn.setFont(Assets.primaryFont(14f));
            btn.setForeground(Ui.COLOR_TEXT);
            btn.setBackground(new Color(25, 27, 42));
            btn.setFocusPainted(false);
            btn.setOpaque(true);
            btn.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(60, 70, 100)),
                    BorderFactory.createEmptyBorder(8, 12, 8, 12)
            ));
            btn.setHorizontalAlignment(JToggleButton.LEFT);

            final int index = i;
            btn.addActionListener(e -> onOptionSelected(index));

            optionButtons[i] = btn;
            optionGroup.add(btn);
            card.add(btn);
            card.add(Box.createVerticalStrut(10));
        }

        submitButton = Ui.primaryButton("Submit & Next");
        submitButton.setAlignmentX(LEFT_ALIGNMENT);
        submitButton.addActionListener(e -> onSubmit());

        card.add(Box.createVerticalStrut(10));
        card.add(submitButton);

        center.add(card, BorderLayout.CENTER);

        // Bottom bar (optional helper text)
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottom.setOpaque(false);
        bottom.setBorder(BorderFactory.createEmptyBorder(0, 24, 16, 24));
        JLabel hint = Ui.mutedLabel("Select one option and click Submit to continue");
        bottom.add(hint);

        add(top, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    public void loadFirstQuestion() {
        lblTitle.setText(quizService.getCurrentQuizTitle());
        updateUiForCurrentQuestion();
    }

    private void onOptionSelected(int selectedIndex) {
        // Visual feedback: bold selected, reset others
        for (int i = 0; i < optionButtons.length; i++) {
            JToggleButton btn = optionButtons[i];
            if (i == selectedIndex && btn.isSelected()) {
                btn.setFont(Assets.primaryFont(14f).deriveFont(java.awt.Font.BOLD));
                btn.setBackground(new Color(40, 44, 70));
                btn.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Ui.COLOR_PRIMARY, 2),
                        BorderFactory.createEmptyBorder(8, 12, 8, 12)
                ));
            } else {
                btn.setFont(Assets.primaryFont(14f));
                btn.setBackground(new Color(25, 27, 42));
                btn.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(60, 70, 100)),
                        BorderFactory.createEmptyBorder(8, 12, 8, 12)
                ));
            }
        }
    }

    private void onSubmit() {
        int selectedIndex = -1;
        for (int i = 0; i < optionButtons.length; i++) {
            if (optionButtons[i].isSelected()) {
                selectedIndex = i;
                break;
            }
        }

        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select an option before submitting.",
                    "No selection",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        boolean correct = quizService.submitAnswer(selectedIndex);

        if (!quizService.hasNextQuestion()) {
            // Last question: finish quiz and go to dashboard
            QuizResult result = quizService.finishQuiz();
            appFrame.onQuizFinished(result);
        } else {
            // Go to next question
            optionGroup.clearSelection();
            for (JToggleButton btn : optionButtons) {
                btn.setFont(Assets.primaryFont(14f));
                btn.setBackground(new Color(25, 27, 42));
                btn.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(60, 70, 100)),
                        BorderFactory.createEmptyBorder(8, 12, 8, 12)
                ));
            }
            updateUiForCurrentQuestion();
        }
    }

    private void updateUiForCurrentQuestion() {
        Question q = quizService.getCurrentQuestion();
        if (q == null) return;

        lblQuestion.setText(q.getQuestion());

        String[] options = q.getOptions();
        for (int i = 0; i < optionButtons.length; i++) {
            String text = i < options.length ? options[i] : "";
            optionButtons[i].setText(text);
            optionButtons[i].setSelected(false);
            optionButtons[i].setFont(Assets.primaryFont(14f));
            optionButtons[i].setBackground(new Color(25, 27, 42));
            optionButtons[i].setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(60, 70, 100)),
                    BorderFactory.createEmptyBorder(8, 12, 8, 12)
            ));
        }

        int current = quizService.getCurrentQuestionNumber();
        int total = quizService.getTotalQuestions();
        lblProgressText.setText("Question " + current + " / " + total);
        progressBar.setMinimum(0);
        progressBar.setMaximum(total);
        progressBar.setValue(current);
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



package com.queezy;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;

import com.queezy.data.DummyQuizRepository;
import com.queezy.model.QuizResult;
import com.queezy.model.QuizStats;
import com.queezy.service.QuizService;
import com.queezy.ui.DashboardPanel;
import com.queezy.ui.LoginPanel;
import com.queezy.ui.QuizPanel;
import com.queezy.ui.SplashPanel;
import com.queezy.util.Assets;

public class AppFrame extends JFrame {

    public static final String SCREEN_SPLASH = "splash";
    public static final String SCREEN_LOGIN = "login";
    public static final String SCREEN_QUIZ = "quiz";
    public static final String SCREEN_DASHBOARD = "dashboard";

    private final CardLayout cardLayout;
    private final JPanel rootPanel;

    private final SplashPanel splashPanel;
    private final LoginPanel loginPanel;
    private final QuizPanel quizPanel;
    private final DashboardPanel dashboardPanel;

    private final QuizService quizService;
    private final QuizStats quizStats;

    public AppFrame() {
        super("Queezy Quiz");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(960, 600);
        setLocationRelativeTo(null);
        setResizable(true);

        Assets.initialize(); // preload fonts/images if needed

        quizStats = new QuizStats();
        quizService = new QuizService(new DummyQuizRepository(), quizStats);

        cardLayout = new CardLayout();
        rootPanel = new JPanel(cardLayout);

        splashPanel = new SplashPanel(this);
        loginPanel = new LoginPanel(this);
        quizPanel = new QuizPanel(this, quizService);
        dashboardPanel = new DashboardPanel(this, quizStats);

        rootPanel.add(splashPanel, SCREEN_SPLASH);
        rootPanel.add(loginPanel, SCREEN_LOGIN);
        rootPanel.add(quizPanel, SCREEN_QUIZ);
        rootPanel.add(dashboardPanel, SCREEN_DASHBOARD);

        setContentPane(rootPanel);
    }

    public void showSplashThenLogin() {
        setVisible(true);
        showScreen(SCREEN_SPLASH);
        splashPanel.startAutoTransition();
    }

    public void showScreen(String name) {
        cardLayout.show(rootPanel, name);
    }

    public void onLoginSuccess(String username, String name) {
        dashboardPanel.setUserContext(username, name);

        // Start quiz after login
        quizService.startNewQuiz("java_basics", "Java Basics Quiz");
        quizPanel.loadFirstQuestion();
        showScreen(SCREEN_QUIZ);
    }

    public void onQuizFinished(QuizResult result) {
        dashboardPanel.setLastResult(result);
        dashboardPanel.refreshFromStats();
        showScreen(SCREEN_DASHBOARD);
    }

    public void onLogout() {
        loginPanel.clearFields();
        showScreen(SCREEN_LOGIN);
    }
}


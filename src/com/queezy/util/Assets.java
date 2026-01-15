package com.queezy.util;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class Assets {

    private static boolean initialized = false;

    public static final String FONT_PRIMARY = "QueezySans";

    public static void initialize() {
        if (initialized) return;
        initialized = true;

        // Attempt to load custom font from resources folder if present
        // Expected path (place your TTF/OTF here): src/res/fonts/queezy_sans.ttf
        registerFont("/fonts/queezy_sans.ttf");
    }

    private static void registerFont(String resourcePath) {
        try (InputStream is = Assets.class.getResourceAsStream(resourcePath)) {
            if (is == null) {
                return; // fail silently; app will fall back to default fonts
            }
            Font font = Font.createFont(Font.TRUETYPE_FONT, is);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(font);
        } catch (Exception ignored) {
        }
    }

    public static Font primaryFont(float size) {
        // Try named font first, fallback to system SansSerif
        Font base = new Font(FONT_PRIMARY, Font.PLAIN, (int) size);
        if (!FONT_PRIMARY.equals(base.getName())) {
            base = new Font("SansSerif", Font.PLAIN, (int) size);
        }
        return base.deriveFont(size);
    }

    public static ImageIcon loadLogo() {
        // Preferred: packaged resource under /images
        ImageIcon icon = loadIconFromResource("/images/queezy_logo.png");
        if (icon != null) return icon;

        // Fallback: file path under src/res/images
        return loadIconFromFile("src/res/images/queezy_logo.png");
    }

    public static ImageIcon loadBackgroundGraph() {
        ImageIcon icon = loadIconFromResource("/images/graphbg.png");
        if (icon != null) return icon;
        return loadIconFromFile("src/res/images/graphbg.png");
    }

    public static ImageIcon loadDashboardBackground() {
        ImageIcon icon = loadIconFromResource("/images/result_bg.png");
        if (icon != null) return icon;
        return loadIconFromFile("src/res/images/result_bg.png");
    }

    private static ImageIcon loadIconFromResource(String path) {
        try {
            if (Assets.class.getResource(path) == null) return null;
            return new ImageIcon(Assets.class.getResource(path));
        } catch (Exception e) {
            return null;
        }
    }

    private static ImageIcon loadIconFromFile(String path) {
        try {
            File file = new File(path);
            if (!file.exists()) return null;
            Image img = ImageIO.read(file);
            return new ImageIcon(img);
        } catch (IOException e) {
            return null;
        }
    }
}



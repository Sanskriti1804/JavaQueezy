## Queezy Java Desktop App

Modern Swing-based quiz dashboard application with splash, login, and dashboard screens.

### Structure

- **Entry point**: `src/java/com/queezy/Main.java`
- **Main frame & navigation**: `AppFrame` using `CardLayout`
- **UI panels**: `SplashPanel`, `LoginPanel`, `DashboardPanel` in `com.queezy.ui`
- **Models (dummy data)**: `QuizAttempt`, `QuizStats` in `com.queezy.model`
- **Styling & assets helpers**: `Ui`, `Assets` in `com.queezy.util`

### Assets

Place your files so they match one of these options:

- **Packaged resources (recommended)** under `src/java/resources` on the classpath:
  - `images/queezy_logo.png`
  - `images/graphbg.png` (used for splash/login/dashboard background)
  - `images/result_bg.png` (optional dashboard background)
  - `fonts/queezy_sans.ttf` (primary custom font)

Or:

- **Existing project structure** under `src/res/images` (already present):
  - `graphbg.png`
  - `queezy_logo.png`
  - `result_bg.png`

`Assets` tries classpath resources first and then falls back to `src/res/images`. If font or images are missing, the app will still run with default fonts and a solid background.

### Running

From the project root:

```bash
javac -d out src/java/com/queezy/**/*.java
java -cp out com.queezy.Main
```

Or use your IDE (IntelliJ/VS Code/Cursor):

- Mark `src/java` as a source root.
- Run the `Main` class.

### Behavior

- **Splash screen**: Shows logo, app name, and tagline with background image; auto-navigates to Login after ~2.2 seconds.
- **Login screen**: Uses background image, three fields (username, name, password) with basic non-empty validation; on success, navigates to dashboard.
- **Dashboard**:
  - Card-based layout showing latest quiz summary, total quizzes, average score, pass count, and a scrollable quiz history list (dummy data).
  - Logout button on top-right and bottom-left returns to Login and clears fields.

The UI uses consistent colors, typography, and spacing for a clean, modern look with no absolute positioning.



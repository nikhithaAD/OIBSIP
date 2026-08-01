# 🎯 Number Guessing Game — OIBSIP Java Task 2

**Oasis Infobyte Summer Internship Program (OIBSIP)**
Track: Java Development | Task 2: Number Guessing Game

A polished Java Swing desktop application where the computer picks a secret
number and the player tries to guess it, with live "Too High / Too Low"
feedback, difficulty levels, an attempt limit, and a running score history —
all wrapped in a branded, dark-themed UI with a login screen.

---

## ✨ Features

| Requirement (from task brief) | Implemented as |
|---|---|
| Random number generation | `GameEngine.startNewRound()` using `java.util.Random`, range depends on difficulty |
| User guess input | Rounded `JTextField` in the gameplay card |
| "Too High! / Too Low! / Correct!" feedback | Large centered feedback label, color-coded |
| Attempt counter | Live counter + animated progress bar |
| Max attempts limit → "You Lost!" | Round ends automatically, reveals the number |
| Play Again option | Button after each round returns to difficulty selection |
| Score tracking across rounds | Persistent sidebar scoreboard: round #, result, attempts |
| **Bonus:** Difficulty levels | Easy (1–50, 10 attempts) · Medium (1–100, 7 attempts) · Hard (1–200, 5 attempts) |

**Extra polish added on top of the brief:**
- Branded login/splash screen ("Oasis Infobyte") that captures the player's name
- Custom dark-navy + gold theme, rounded cards, rounded buttons, gradient background
- Player name shown throughout the session
- Input validation (non-numeric guesses, out-of-range guesses handled gracefully)
- Clean multi-class architecture separating game logic from UI (easy to extend or unit test)

---

## 🗂️ Project Structure

```
Java-Task2-NumberGuessingGame/
├── src/com/oasisinfobyte/numberguess/
│   ├── Main.java            → application entry point
│   ├── LoginScreen.java     → branded login/splash screen
│   ├── GameFrame.java       → main window (difficulty select + gameplay + scoreboard)
│   ├── GameEngine.java      → core game logic (no UI code — random number, guess evaluation)
│   ├── RoundResult.java     → simple data class for one round's outcome
│   └── UITheme.java         → shared colors, fonts, and reusable styled Swing components
├── screenshots/              → add your screenshots here before submitting
└── README.md
```

Logic (`GameEngine`, `RoundResult`) is fully decoupled from the UI, which is
good practice and easy to explain if asked about your design in an interview
or review.

---

## ▶️ How to Run

**Requirements:** JDK 8 or later installed (`java -version` / `javac -version` to check).

### Option A — Command line
```bash
cd Java-Task2-NumberGuessingGame
javac -d bin src/com/oasisinfobyte/numberguess/*.java
java -cp bin com.oasisinfobyte.numberguess.Main
```

### Option B — IntelliJ IDEA / Eclipse / VS Code
1. Open the `Java-Task2-NumberGuessingGame` folder as a project.
2. Mark `src` as the sources root (IntelliJ) or just open it (VS Code Java extension auto-detects).
3. Run `Main.java`.

A window will open showing the **Oasis Infobyte login screen** — enter a name,
click **Start Game**, pick a difficulty, and play.

---

## 📸 Screenshots (add before submitting)

The `screenshots/` folder is ready for you — run the app locally and capture:
1. The login screen with the Oasis Infobyte branding
2. The difficulty selection screen
3. Mid-game with a "Too High!" or "Too Low!" hint showing
4. The "Correct!" / round-won state with the score sidebar updated
5. The "You Lost!" state after running out of attempts

Save them as `01_login.png`, `02_difficulty.png`, `03_gameplay.png`, etc.

---

## ✅ OIBSIP Submission Checklist

- [ ] GitHub repo named exactly `OIBSIP`
- [ ] This folder placed at `OIBSIP/Java-Task2-NumberGuessingGame/`
- [ ] Screenshots added to `screenshots/`
- [ ] Record a demo video: 2-second title card (Name, Track, Task Title) → full walkthrough
- [ ] Post on LinkedIn tagging Oasis Infobyte + `#oasisinfobyte`
- [ ] Comment on 2 other interns' demo videos
- [ ] Submit the GitHub repo link via the official form

---

## 🧠 Concepts Demonstrated

`java.util.Random` · `Scanner`-equivalent GUI input handling · loops & conditionals ·
enums (`Difficulty`, `GuessResult`) · OOP separation of concerns (engine vs. UI) ·
Swing custom components (`Graphics2D`, gradients, rounded shapes) · `CardLayout` for
screen navigation · event-driven programming (`ActionListener`)

---

*Built for the Oasis Infobyte Summer Internship Program — Java Development Track.*

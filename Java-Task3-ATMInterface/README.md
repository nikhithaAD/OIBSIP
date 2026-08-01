# 🏧 ATM Interface — OIBSIP Java Task 3

**Oasis Infobyte Summer Internship Program (OIBSIP)**
Track: Java Development | Task 3: ATM Interface

A console-based ATM simulation built with clean object-oriented design —
login authentication with attempt lockout, balance-checked withdrawals and
transfers, deposits, and a full transaction history — styled with a
branded, color-coded console UI.

---

## ✨ Features

| Requirement (from task brief) | Implemented as |
|---|---|
| User ID + PIN login, deny after 3 wrong attempts | `ATM.login()` — loops up to `MAX_LOGIN_ATTEMPTS = 3` |
| Main menu after login | `ATM.runMenu()` — switch-case on 5 options |
| 1. Transaction History | `Account.getHistory()` printed via `Transaction.toLogLine()` |
| 2. Withdraw (validate balance, update, log) | `Account.withdraw()` |
| 3. Deposit (update, log) | `Account.deposit()` |
| 4. Transfer (validate, update both accounts, log) | `Bank.transfer()` |
| 5. Quit with goodbye message | Exits the menu loop cleanly |
| Balance check + "Insufficient Funds" message | `Account.hasSufficientFunds()`, checked before withdraw/transfer |
| Transactions stored in ArrayList | `Account.history` (`List<Transaction>`) |
| 5+ distinct classes | `Main`, `ATM`, `Account`, `Transaction`, `Bank` (+ `ConsoleUI` helper) |

**Extra polish added on top of the brief:**
- Branded "OASIS INFOBYTE" console banner and color-coded output (green for success, red for errors, gold/cyan for headers)
- Two pre-loaded demo accounts so the Transfer feature can actually be tested end-to-end
- Encapsulation throughout: `Account` fields are private; balance can only change through `deposit()`/`withdraw()`/transfer methods, so every balance change is guaranteed to be logged
- Input validation for non-numeric amounts and self-transfers

---

## 🗂️ Project Structure

```
Java-Task3-ATMInterface/
├── src/com/oasisinfobyte/atm/
│   ├── Main.java          → entry point, sets up demo accounts, starts a session
│   ├── ATM.java            → login flow + main menu loop (console I/O only)
│   ├── Bank.java           → account registry + transfer logic between accounts
│   ├── Account.java        → encapsulated account (balance, PIN, history)
│   ├── Transaction.java    → immutable record of one banking operation
│   └── ConsoleUI.java      → shared banner/color/formatting helpers
├── screenshots/             → add your screenshots here before submitting
└── README.md
```

---

## ▶️ How to Run

**Requirements:** JDK 8 or later.

```bash
cd Java-Task3-ATMInterface
javac -d bin src/com/oasisinfobyte/atm/*.java
java -cp bin com.oasisinfobyte.atm.Main
```

### Demo login credentials

| User ID | PIN | Holder | Opening Balance |
|---|---|---|---|
| `1001` | `1234` | Aditi Sharma | ₹50,000 |
| `1002` | `5678` | Rahul Verma | ₹30,000 |

Log in as `1001` and try transferring money to `1002` (or vice versa) to see
the full transfer flow in action.

---

## 📸 Screenshots (add before submitting)

Run the app and capture:
1. The login prompt and a successful login
2. The main menu
3. A withdrawal, and a deposit
4. A transfer between the two demo accounts
5. The Transaction History screen showing logged operations
6. An "Insufficient Funds" message
7. The "3 incorrect attempts → access denied" flow

---

## ✅ OIBSIP Submission Checklist

- [ ] Folder placed at `OIBSIP/Java-Task3-ATMInterface/` (same repo as Task 2)
- [ ] Screenshots added to `screenshots/`
- [ ] Record a demo video: 2-second title card (Name, Track, Task Title) → full walkthrough
- [ ] Post on LinkedIn tagging Oasis Infobyte + `#oasisinfobyte`
- [ ] Comment on 2 other interns' demo videos
- [ ] Submit the GitHub repo link via the official form

---

## 🧠 Concepts Demonstrated

Encapsulation (private fields + controlled access methods) · multi-class OOP
design · `ArrayList`/`List` for transaction history · `switch` expressions for
menu handling · `Scanner` for console input · exception handling for invalid
numeric input · separation of concerns (UI vs. domain logic vs. data)

---

*Built for the Oasis Infobyte Summer Internship Program — Java Development Track.*

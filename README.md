# ♟️ Chess Game in Java (Console)

This is a chess game developed in Java, running in the terminal, focused on logic, Object-Oriented Programming (OOP), and real game rules.

---

## 🚀 Features

* ✔ Full piece movement
* ✔ Move validation
* ✔ Turn system (White vs Black)
* ✔ **Check** detection
* ✔ **Checkmate** detection
* ✔ Prevention of illegal moves (self-check)
* ✔ Piece capture system

---

## 🧠 Concepts Used

* Object-Oriented Programming (OOP)
* Inheritance and Polymorphism
* Encapsulation
* Data structures (8x8 matrix)
* Game logic
* State simulation

---

## 📥 Installation & Setup

### 1. Clone the repository

```bash
git clone https://github.com/BernardodoJAVAKKj/chess-java.git
```

---

### 2. Navigate to the project folder

```bash
cd chess-java
```

---

### 3. Compile the project

```bash
javac -d bin src/org/example/**/*.java
```

---

### 4. Run the game

```bash
java -cp bin org.example.Principal.Main
```

---

## 🎮 How to Play

### 1. Start the Game

When you run the program, you will be asked to register two players:

* Player 1 → **White pieces**
* Player 2 → **Black pieces**

---

### 2. Board Visualization

The board is displayed in the terminal with coordinates:

```
  a b c d e f g h
8 t . . . . . . t 8
7 . . . . . . . . 7
...
1 T . . . . . . T 1
  a b c d e f g h
```

* Uppercase letters → **White pieces**
* Lowercase letters → **Black pieces**
* `.` → empty square

---

### 3. Select a Piece

Enter the position of the piece you want to move:

```
Example:
a1
```

---

### 4. Choose Destination

Then enter where you want to move it:

```
Example:
a4
```

---

### 5. Important Rules

* You can only move pieces on your turn
* You cannot capture your own pieces
* Invalid moves are blocked
* You cannot put yourself in check

---

## ⚠️ Check System

When the king is under threat:

```
CHECK!
```

---

## 💀 Checkmate

When no moves can prevent check:

```
CHECKMATE! Game over.
```

---

## 🛠️ Technologies Used

* Java
* Object-Oriented Programming

---

## 💡 About the Project

This project was developed to practice and improve software development skills, focusing on complex logic and clean code structure.

---

## 👨‍💻 Author

Developed by you 🚀

---

## ⭐ If you like this project

Give it a star on GitHub!

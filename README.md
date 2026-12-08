<p align="center">
  <img src="./public/readme/animated-hero.svg" alt="Array Rotation Visualizer — Java Swing Graphics GUI. Visualize clockwise and anti-clockwise array rotation step-by-step." width="100%">
</p>

<p align="center">
  <img alt="Java" src="https://img.shields.io/badge/Java-Swing%20%2B%20Graphics-007BA7?style=flat-square&labelColor=050505&logo=openjdk&logoColor=F8FAFC">
  <img alt="DSA" src="https://img.shields.io/badge/DSA-Array%20Rotation-00A6D6?style=flat-square&labelColor=050505">
  <img alt="Branch" src="https://img.shields.io/badge/Source-javacode%20branch-8B5CF6?style=flat-square&labelColor=050505">
</p>

<h3 align="center">An interactive Java Swing application with custom Graphics rendering that visualizes clockwise and anti-clockwise array rotations.</h3>

<p align="center">
  <a href="#-the-problem">The problem</a> ·
  <a href="#-the-solution">The solution</a> ·
  <a href="#-how-it-works">How it works</a> ·
  <a href="#-interactive-rotation-canvas">Interactive Rotation Canvas</a> ·
  <a href="#-workflow">Workflow</a> ·
  <a href="#-architecture">Architecture</a> ·
  <a href="#-local-setup--usage">Setup</a>
</p>

---

## ◆ The problem

Array rotation index shifting—moving the last element to the front (clockwise) or the first element to the back (anti-clockwise)—can feel abstract when traced only on paper.

Seeing elements shift visually in real time makes circular indexing intuitive:

**How do clockwise and anti-clockwise shifts transform an array across each step?**

---

## ◆ The solution

Array Rotation Visualizer (`SimpleRotateGUI.java`) pairs an integer array parser with a custom Swing `RotatePanel` canvas:

- Space-separated integer array input (`JTextField`) with validation dialog (`JOptionPane`)
- Direction toggle via `Clockwise` and `Anti-clockwise` `JRadioButton` controls
- `rotateOnce()` shifting elements in `ArrayList<Integer>` cleanly on each click
- Custom `RotatePanel extends JPanel` overriding `paintComponent(Graphics g)` to render the updated array visually

```text
Space-Separated Integer Input
       ↓
Direction Selection (CW / CCW)
       ↓
rotateOnce() List Shift
       ↓
rotatePanel.repaint()
       ↓
Updated Visual Array Display
       ↺
```

Implemented in `SimpleRotateGUI.java` on the `javacode` branch.

---

## ◆ How it works

<p align="center">
  <b>Parse Array → Select Direction → Shift Element → Repaint Canvas → Inspect</b>
</p>

<table>
<tr>
<td width="33%" valign="top">

**Top Control Bar**

Houses the integer input field, CW/CCW radio group, and `Rotate` trigger in `BorderLayout.NORTH`.

</td>
<td width="33%" valign="top">

**Clockwise Shift**

Moves `arr.get(arr.size() - 1)` to index `0` on each rotation step.

</td>
<td width="33%" valign="top">

**Anti-Clockwise Shift**

Moves `arr.get(0)` to the end of the `ArrayList` cleanly.

</td>
</tr>
<tr>
<td valign="top">

**Custom `RotatePanel`**

Overrides `paintComponent(Graphics g)` in an `800x500` frame to draw array elements prominently.

</td>
<td valign="top">

**Input Validation**

Catches non-integer tokens and alerts the user via `JOptionPane`.

</td>
<td valign="top">

**Zero Dependencies**

Uses standard Swing, AWT `Graphics`, and `java.util.ArrayList`.

</td>
</tr>
</table>

---

## ◆ Interactive Rotation Canvas

`SimpleRotateGUI` combines event-driven Swing controls with custom 2D panel painting:

- `BorderLayout` separates top controls (`NORTH`) from the `700x350` `RotatePanel` (`CENTER`).
- `rotateOnce()` executes deterministic O(n) list shifts and triggers `repaint()`.

<table>
<tr>
<td width="50%" valign="top"><img src="./public/readme/feature-illustrations/rotation-logic.svg" alt="Clockwise & Anti-Clockwise" width="100%"></td>
<td width="50%" valign="top"><img src="./public/readme/feature-illustrations/custom-canvas.svg" alt="Custom RotatePanel Canvas" width="100%"></td>
</tr>
</table>

---

## ◆ Workflow

<p align="center">
  <img src="./public/readme/workflow.svg" alt="Array Rotation Visualizer Workflow" width="100%">
</p>

Each click parses the input tokens, executes one directional shift, and repaints the custom Swing canvas.

---

## ◆ Why Array Rotation Visualizer

Algorithmic concepts stick faster when learners can manipulate inputs and watch data structures move on screen.

**One canvas. Two rotation directions. Instant visual intuition.**

---

## ◆ Product

### Control Toolbar (`BorderLayout.NORTH`)

Provides `inputField`, `cwBtn`, `ccwBtn`, and `rotateBtn`.

### Visual Canvas (`RotatePanel`)

Custom `JPanel` painting the current state of `arr` on every `repaint()`.

---

## ◆ Technology

| Layer | Technology |
| --- | --- |
| Language | Java (JDK) |
| UI & Graphics | Java Swing (`JFrame`, `JPanel`, `Graphics`, `BorderLayout`) |
| Data Structure | `java.util.ArrayList<Integer>` |
| Source Branch | `javacode` (`SimpleRotateGUI.java`) |

---

## ◆ Architecture

<p align="center">
  <img src="./public/readme/architecture.svg" alt="Array Rotation Visualizer System Architecture" width="100%">
</p>

- Source code (`SimpleRotateGUI.java`) resides on the `javacode` branch.

---

## ◆ Local Setup & Usage

Checkout the `javacode` branch where `SimpleRotateGUI.java` resides:

```bash
git clone https://github.com/pothireddybhavyasri/array_rotation.git
cd array_rotation
git checkout javacode
javac SimpleRotateGUI.java
java SimpleRotateGUI
```

---

## ◆ Source

[**https://github.com/pothireddybhavyasri/array_rotation**](https://github.com/pothireddybhavyasri/array_rotation)

---

## ◆ Built with purpose

> **Visualizing how elements shift turns dry array indexing exercises into lasting algorithmic intuition.**

**One input list. Two directions. Visual array shifts.**

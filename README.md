# Native-Window-Decor

A simple Java Swing project for custom window decorations using JNA.

## Overview

This project shows how to replace the default window title bar with a custom design while keeping basic native window
behavior.

It uses Java Swing for UI and JNA [(Java Native Access)](https://github.com/java-native-access/jna) to interact with the
operating system.

## Example

```java
public class TestFrame extends RFrame {

    public TestFrame() {
        // apply theme
        super(new GradientTitleTheme());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(new Dimension(800, 500));
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TestFrame().setVisible(true));
    }
}
```

## Screenshot

<img src="screenshot/win-1.jpg" alt="timepicker dark" width="500"/>&nbsp;
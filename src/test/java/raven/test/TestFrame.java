package raven.test;

import raven.window.RFrame;
import raven.window.theme.GradientTitleTheme;

import javax.swing.*;
import java.awt.*;

public class TestFrame extends RFrame {

    public TestFrame() {
        super(new GradientTitleTheme());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(new Dimension(800, 500));
        setLocationRelativeTo(null);
        initMenubar();
    }

    private void initMenubar() {
        // Create menu bar
        JMenuBar menuBar = new JMenuBar();
        menuBar.setOpaque(false);
        menuBar.setBorder(BorderFactory.createEmptyBorder());
        // Create menus
        JMenu fileMenu = createMenu("File");
        JMenu helpMenu = createMenu("Help");

        // Create menu items
        JMenuItem exitItem = new JMenuItem("Exit");
        JMenuItem aboutItem = new JMenuItem("About");

        exitItem.addActionListener(e -> dispose());

        fileMenu.add(exitItem);
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    private JMenu createMenu(String text) {
        JMenu item = new JMenu(text);
        item.setForeground(new Color(237, 237, 237));
        return item;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TestFrame().setVisible(true));
    }
}

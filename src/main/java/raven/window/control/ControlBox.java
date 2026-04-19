package raven.window.control;

import raven.window.WindowFrameType;
import raven.window.theme.Theme;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * @author Raven
 */
public class ControlBox extends JPanel {

    public ControlBoxButton getMinimizeButton() {
        return minimizeButton;
    }

    public ControlBoxButton getRestoreButton() {
        return restoreButton;
    }

    public ControlBoxButton getCloseButton() {
        return closeButton;
    }

    private final Window window;
    private final WindowFrameType widowType;
    private final Theme theme;
    private ControlBoxButton minimizeButton;
    private ControlBoxButton restoreButton;
    private ControlBoxButton closeButton;

    public ControlBox(Window window, WindowFrameType widowType, Theme theme) {
        this.window = window;
        this.widowType = widowType;
        this.theme = theme;
        setOpaque(false);
        if (widowType == WindowFrameType.NORMAL) {
            setLayout(new GridLayout(0, 3));
            minimizeButton = new ControlBoxButton(ButtonType.MINIMIZE, theme);
            restoreButton = new ControlBoxButton(ButtonType.MAXIMIZE, theme);
            add(minimizeButton);
            add(restoreButton);
        } else {
            setLayout(new GridLayout(0, 1));
        }
        if (widowType != WindowFrameType.NONE) {
            closeButton = new ControlBoxButton(ButtonType.CLOSE, theme);
            add(closeButton);
        }
        initEvent();
    }

    private void initEvent() {
        if (restoreButton != null) {
            restoreButton.addActionListener((ActionEvent e) -> {
                if (window instanceof JFrame) {
                    JFrame fram = (JFrame) window;
                    if (fram.getExtendedState() == JFrame.MAXIMIZED_BOTH) {
                        fram.setExtendedState(JFrame.NORMAL);
                    } else {
                        fram.setExtendedState(JFrame.MAXIMIZED_BOTH);
                    }
                }
            });
        }
        if (minimizeButton != null) {
            minimizeButton.addActionListener((ActionEvent e) -> {
                if (window instanceof JFrame) {
                    JFrame fram = (JFrame) window;
                    fram.setExtendedState(JFrame.ICONIFIED);
                }
            });
        }
        closeButton.addActionListener(e -> {
            int operation;
            if (window instanceof JFrame) {
                operation = ((JFrame) window).getDefaultCloseOperation();
            } else if (window instanceof JDialog) {
                operation = ((JDialog) window).getDefaultCloseOperation();
            } else {
                return;
            }

            switch (operation) {
                case WindowConstants.EXIT_ON_CLOSE:
                    System.exit(0);
                    break;
                case WindowConstants.HIDE_ON_CLOSE:
                    window.setVisible(false);
                    break;
                case WindowConstants.DISPOSE_ON_CLOSE:
                    window.dispose();
                    break;
                default:
                    break;
            }
        });
    }

    public int getControlWidth() {
        if (null == widowType) {
            return 0;
        } else {
            switch (widowType) {
                case NORMAL:
                    return theme.getDecorationParameters().getControlButtonWidth() * 3;
                case TOOL:
                    return theme.getDecorationParameters().getControlButtonWidth();
                default:
                    return 0;
            }
        }
    }
}

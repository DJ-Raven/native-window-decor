package raven.window.control;

import raven.window.WindowFrameType;
import raven.window.theme.Theme;

import javax.swing.*;
import java.awt.*;

/**
 * @author Raven
 */
public class TitlePane extends JComponent {

    public ControlBox getControlBox() {
        return controlBox;
    }

    public WindowsIcon getWindowIcon() {
        return windowIcon;
    }

    public JLabel getWindowTitle() {
        return windowTitle;
    }

    public JMenuBar getMenuBar() {
        return menuBar;
    }

    public void setMenuBar(JMenuBar menuBar) {
        if (menuBar == null) {
            if (this.menuBar != null) {
                remove(this.menuBar);
            }
        } else {
            add(menuBar);
        }
        revalidate();
        this.menuBar = menuBar;
        theme.getDecorationParameters().setExtraLeftWidth(getExtraLeft());
    }

    private int getExtraLeft() {
        int extraLeft = 5;
        if (windowIcon.getIcon() != null) {
            extraLeft += theme.getDecorationParameters().getIconWidth() + 5;
        }
        if (menuBar != null) {
            extraLeft += menuBar.getPreferredSize().width + 5;
        }
        return extraLeft;
    }

    private final Window window;
    private final Theme theme;
    private ControlBox controlBox;
    private WindowsIcon windowIcon;
    private JLabel windowTitle;
    private JMenuBar menuBar;

    public TitlePane(Window window, Theme theme, WindowFrameType type) {
        this.window = window;
        this.theme = theme;
        init(type);
    }

    private void init(WindowFrameType type) {
        controlBox = new ControlBox(window, type, theme);
        windowIcon = new WindowsIcon();
        windowTitle = new JLabel();
        windowTitle.setForeground(theme.getTitlePaneForeground());
        setOpaque(true);
        add(controlBox);
        add(windowIcon);
        add(windowTitle);
        setLayout(new TitlePaneLayout());
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(theme.getTitlePaneBackground());
        g2.fillRect(0, 0, getWidth(), getHeight());
        Color gradient = theme.getTitlePaneGradientBackground();
        if (gradient != null) {
            Number w = theme.getTitlePaneGradientWidth();
            int x;
            if (w instanceof Float) {
                x = (int) (getWidth() * w.floatValue());
            } else {
                x = w.intValue();
            }
            g2.setPaint(new GradientPaint(0, 0, gradient, x, 0, theme.getTitlePaneBackground()));
        }
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.dispose();
        super.paintComponent(g);
    }

    private class TitlePaneLayout implements LayoutManager {

        @Override
        public void addLayoutComponent(String name, Component comp) {
        }

        @Override
        public void removeLayoutComponent(Component comp) {
        }

        @Override
        public Dimension preferredLayoutSize(Container parent) {
            return new Dimension(5, 5);
        }

        @Override
        public Dimension minimumLayoutSize(Container parent) {
            return new Dimension(0, 0);
        }

        @Override
        public void layoutContainer(Container parent) {
            int width = parent.getWidth();
            int height = parent.getHeight();
            int controlWidth = controlBox.getControlWidth();
            int titleWidth = windowTitle.getPreferredSize().width;
            int x = 5;
            if (windowIcon != null && windowIcon.getIcon() != null) {
                windowIcon.setBounds(x, 0, theme.getDecorationParameters().getIconWidth(), height);
                x += 16 + 5;
            }
            if (menuBar != null) {
                int menuBarWidth = menuBar.getPreferredSize().width;
                menuBar.setBounds(x, 0, menuBarWidth, height);
                if (windowTitle != null) {
                    x += menuBarWidth + 5;
                    int size = width - x - controlWidth - 5;
                    int titleX = x + ((size - windowTitle.getPreferredSize().width) / 2);
                    x = Math.max(x, titleX);
                }
            }
            if (windowTitle != null) {
                int size = width - x - controlWidth - 5;
                if (size < titleWidth) {
                    titleWidth = Math.max(size, 50);
                }
                windowTitle.setBounds(x, 0, titleWidth, height);
            }
            controlBox.setBounds(width - controlWidth, 0, controlWidth, height);
        }
    }
}

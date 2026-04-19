package raven.window.control;

import raven.window.theme.Theme;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class ControlBoxButton extends JButton implements MouseListener {

    public ButtonType controlBoxButtonType;
    private final Theme theme;

    public ControlBoxButton(ButtonType controlBoxButtonType, Theme theme) {
        this.controlBoxButtonType = controlBoxButtonType;
        this.theme = theme;
        init();
    }

    private void init() {
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder());
        addMouseListener(ControlBoxButton.this);
        setBackground(theme.getTitlePaneBackground());
        setForeground(theme.getControlIconColor());
        setFocusable(false);
    }

    public void setControlBoxButtonType(ButtonType controlBoxButtonType) {
        this.controlBoxButtonType = controlBoxButtonType;
    }

    @Override
    public Insets getInsets() {
        return new Insets(0, 0, 0, 0);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        int width = getWidth();
        int height = getHeight();
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(isEnabled() ? getBackground() : theme.getTitlePaneBackground());
        g2d.fillRect(0, 0, width, height);
        g2d.setStroke(new BasicStroke(1.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2d.setColor(isEnabled() ? getForeground() : theme.getControlDisableIconColor());
        Point markStPt = new Point(width / 2 - 5, height / 2 - 5);
        Point markEnPt = new Point(width / 2 + 5, height / 2 + 5);
        switch (controlBoxButtonType) {
            case MINIMIZE:
                markStPt = new Point(width / 2 - 5, height / 2);
                markEnPt = new Point(width / 2 + 5, height / 2);
                g2d.drawLine(markStPt.x, markStPt.y, markEnPt.x, markEnPt.y);
                break;
            case MAXIMIZE:
                g2d.drawRect(markStPt.x, markStPt.y, 10, 10);
                break;
            case RESTORE:
                markStPt = new Point(width / 2 - 5, height / 2 - 3);
                g2d.drawRect(markStPt.x, markStPt.y, 8, 8);
                markStPt = new Point(width / 2 + 5, height / 2 - 5);
                g2d.drawLine(markStPt.x, markStPt.y, markStPt.x - 8, markStPt.y);
                g2d.drawLine(markStPt.x, markStPt.y, markStPt.x, markStPt.y + 8);
                g2d.drawLine(markStPt.x - 8, markStPt.y, markStPt.x - 8, markStPt.y + 2);
                g2d.drawLine(markStPt.x, markStPt.y + 8, markStPt.x - 2, markStPt.y + 8);
                break;
            case CLOSE:
                g2d.drawLine(markStPt.x, markStPt.y, markEnPt.x, markEnPt.y);
                markStPt = new Point(width / 2 + 5, height / 2 - 5);
                markEnPt = new Point(width / 2 - 5, height / 2 + 5);
                g2d.drawLine(markStPt.x, markStPt.y, markEnPt.x, markEnPt.y);
                break;
        }
        g2d.dispose();
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (isEnabled()) {
            if (controlBoxButtonType == ButtonType.CLOSE) {
                setBackground(theme.getCloseButtonPressedColor());
            } else {
                setBackground(theme.getControlButtonPressedColor());
            }
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        if (isEnabled()) {
            if (controlBoxButtonType == ButtonType.CLOSE) {
                setForeground(theme.getCloseIconHoverColor());
                setBackground(theme.getCloseButtonHoverColor());
            } else {
                setBackground(theme.getControlButtonHoverColor());
            }
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        if (isEnabled()) {
            setBackground(theme.getTitlePaneBackground());
            setForeground(theme.getControlIconColor());
        }
    }
}

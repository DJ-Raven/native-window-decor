package raven.window.theme;

import java.awt.*;

public class DarkTheme extends DefaultTheme {

    @Override
    public Color getBackground() {
        return new Color(50, 50, 50);
    }

    @Override
    public Color getTitlePaneBackground() {
        return new Color(50, 50, 50);
    }

    @Override
    public Color getFrameBorderColor() {
        return new Color(60, 60, 60);
    }

    @Override
    public Color getTitlePaneForeground() {
        return new Color(245, 245, 245);
    }

    @Override
    public Color getControlButtonHoverColor() {
        return new Color(80, 80, 80);
    }

    @Override
    public Color getControlButtonPressedColor() {
        return new Color(70, 70, 70);
    }

    @Override
    public Color getControlIconColor() {
        return new Color(230, 230, 230);
    }

    @Override
    public Color getControlDisableIconColor() {
        return new Color(100, 100, 100);
    }
}

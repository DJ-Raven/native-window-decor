package raven.window.theme;

import raven.window.decoration.DecorationParameters;

import java.awt.*;

/**
 * @author Raven
 */
public class DefaultTheme extends Theme {

    @Override
    public DecorationParameters installDecorationParameters() {
        return new DecorationParameters();
    }

    @Override
    public Color getBackground() {
        return new Color(250, 250, 250);
    }

    @Override
    public Color getTitlePaneBackground() {
        return new Color(250, 250, 250);
    }

    @Override
    public Color getFrameBorderColor() {
        return new Color(150, 150, 150);
    }

    @Override
    public Color getTitlePaneForeground() {
        return new Color(50, 50, 50);
    }

    @Override
    public Color getControlButtonHoverColor() {
        return new Color(230, 230, 230);
    }

    @Override
    public Color getControlButtonPressedColor() {
        return new Color(210, 210, 210);
    }

    @Override
    public Color getControlIconColor() {
        return new Color(50, 50, 50);
    }

    @Override
    public Color getControlDisableIconColor() {
        return new Color(180, 180, 180);
    }

    @Override
    public Color getCloseButtonHoverColor() {
        return new Color(232, 17, 35);
    }

    @Override
    public Color getCloseButtonPressedColor() {
        return new Color(241, 112, 122);
    }

    @Override
    public Color getCloseIconHoverColor() {
        return new Color(230, 230, 230);
    }
}

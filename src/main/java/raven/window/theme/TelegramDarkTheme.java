package raven.window.theme;

import raven.window.decoration.DecorationParameters;

import java.awt.*;

public class TelegramDarkTheme extends DarkTheme {

    @Override
    public DecorationParameters installDecorationParameters() {
        DecorationParameters para = super.installDecorationParameters();
        para.setTitlePaneHeight(23);
        para.setTitlePaneHeightMaximized(23);
        para.setControlButtonWidth(30);
        para.setFrameBorderThickness(0);
        return para;
    }

    @Override
    public Color getTitlePaneBackground() {
        return new Color(65, 65, 65);
    }

    @Override
    public Color getControlButtonHoverColor() {
        return new Color(95, 95, 95);
    }

    @Override
    public Color getControlButtonPressedColor() {
        return new Color(85, 85, 85);
    }

    @Override
    public Color getControlIconColor() {
        return new Color(170, 170, 170);
    }
}

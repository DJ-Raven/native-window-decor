package raven.window.theme;


import raven.window.decoration.DecorationParameters;

import java.awt.*;

public abstract class Theme {

    public Theme() {
        init();
    }

    private void init() {
        decorationParameters = installDecorationParameters();
    }

    private DecorationParameters decorationParameters;

    public abstract Color getBackground();

    public abstract Color getTitlePaneBackground();

    public Color getTitlePaneGradientBackground() {
        return null;
    }

    public Number getTitlePaneGradientWidth() {
        return 0.5f;
    }

    public abstract Color getFrameBorderColor();

    public abstract Color getTitlePaneForeground();

    public abstract Color getControlButtonHoverColor();

    public abstract Color getControlButtonPressedColor();

    public abstract Color getControlIconColor();

    public abstract Color getControlDisableIconColor();

    public abstract Color getCloseButtonHoverColor();

    public abstract Color getCloseButtonPressedColor();

    public abstract Color getCloseIconHoverColor();

    public abstract DecorationParameters installDecorationParameters();

    public DecorationParameters getDecorationParameters() {
        return decorationParameters;
    }
}

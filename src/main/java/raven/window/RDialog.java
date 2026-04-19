package raven.window;

import raven.window.theme.DefaultTheme;
import raven.window.theme.Theme;

import javax.swing.*;
import java.awt.*;

/**
 * @author Raven
 */
public class RDialog extends JDialog implements RWindow {

    private final WindowsComponent windowsComponent;

    public RDialog() {
        this(new DefaultTheme());
    }

    public RDialog(Theme theme) {
        this(null, false, theme);
    }

    public RDialog(java.awt.Frame parent, boolean modal) {
        this(parent, modal, new DefaultTheme());
    }

    public RDialog(java.awt.Frame parent, boolean modal, Theme theme) {
        this(parent, modal, theme, WindowFrameType.TOOL);
    }

    public RDialog(java.awt.Frame parent, boolean modal, Theme theme, WindowFrameType windowFrameType) {
        super(parent, modal);
        windowsComponent = WindowsCustom.install(RDialog.this, theme, windowFrameType);
    }

    @Override
    public Container getContentPane() {
        return windowsComponent.getContainer();
    }

    @Override
    public int getExtendedState() {
        return 0;
    }

    @Override
    public void setJMenuBar(JMenuBar menubar) {
        if (windowsComponent.getTitlePane() != null) {
            windowsComponent.getTitlePane().setMenuBar(menubar);
        }
    }

    @Override
    public void setResizable(boolean resizable) {
        super.setResizable(resizable);
        if (windowsComponent.getTitlePane() != null) {
            windowsComponent.getTitlePane().getControlBox().getRestoreButton().setEnabled(resizable);
        }
    }
}

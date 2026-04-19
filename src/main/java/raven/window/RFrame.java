package raven.window;

import raven.window.theme.DefaultTheme;
import raven.window.theme.Theme;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * @author Raven
 */
public class RFrame extends JFrame implements RWindow {

    private final WindowsComponent windowsComponent;

    public RFrame() {
        this(new DefaultTheme());
    }

    public RFrame(WindowFrameType windowFrameType) {
        this(new DefaultTheme(), windowFrameType);
    }

    public RFrame(Theme theme) {
        this(theme, WindowFrameType.NORMAL);
    }

    public RFrame(Theme theme, WindowFrameType windowFrameType) {
        windowsComponent = WindowsCustom.install(RFrame.this, theme, windowFrameType);
    }

    @Override
    public Container getContentPane() {
        return windowsComponent.getContainer();
    }

    @Override
    public void setTitle(String title) {
        super.setTitle(title);
        if (windowsComponent.getTitlePane() != null) {
            windowsComponent.getTitlePane().getWindowTitle().setText(title);
        }
    }

    @Override
    public void setIconImage(Image image) {
        super.setIconImage(image);
        initIcon();
    }

    @Override
    public synchronized void setIconImages(List<? extends Image> icons) {
        super.setIconImages(icons);
        initIcon();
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

    private void initIcon() {
        if (windowsComponent.getTitlePane() != null) {
            windowsComponent.getTitlePane().getWindowIcon().setImage(getIconImage());
            windowsComponent.getTitlePane().getWindowIcon().setVisible(getIconImage() != null);
            windowsComponent.getTitlePane().revalidate();
        }
    }
}

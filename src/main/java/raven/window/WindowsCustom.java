package raven.window;

import com.sun.jna.Native;
import com.sun.jna.platform.win32.WinDef;
import raven.window.control.ButtonType;
import raven.window.control.TitlePane;
import raven.window.decoration.CustomDecorationWindowProc;
import raven.window.theme.Theme;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowEvent;

/**
 * @author Raven
 */
public class WindowsCustom {

    private final Window window;
    private final Theme theme;
    private final CustomDecorationWindowProc windowProcEx;
    private final WindowFrameType windowFrameType;
    private TitlePane titlePane;
    private JPanel frameContentPane;
    private Container clientContentPane;

    public static WindowsComponent install(Window window, Theme theme, WindowFrameType windowFrameType) {
        WindowsCustom windowsCustom = new WindowsCustom(window, theme, windowFrameType);
        return windowsCustom.initializeFrame(window);
    }

    public WindowsCustom(Window window, Theme theme, WindowFrameType windowFrameType) {
        this.window = window;
        this.theme = theme;
        this.windowFrameType = windowFrameType;
        windowProcEx = new CustomDecorationWindowProc(theme.getDecorationParameters());
    }

    private WindowsComponent initializeFrame(Window window) {
        if (window == null) {
            return null;
        }
        frameContentPane = new JPanel();
        frameContentPane.setLayout(new BorderLayout());
        frameContentPane.setOpaque(false);
        initTitlePane();
        if (window instanceof JFrame) {
            JFrame frame = (JFrame) window;
            frame.setContentPane(frameContentPane);
            frame.getRootPane().setBorder(BorderFactory.createLineBorder(theme.getFrameBorderColor(), theme.getDecorationParameters().getFrameBorderThickness()));
        } else if (window instanceof JDialog) {
            JDialog dialog = (JDialog) window;
            dialog.setContentPane(frameContentPane);
            dialog.getRootPane().setBorder(BorderFactory.createLineBorder(theme.getFrameBorderColor(), theme.getDecorationParameters().getFrameBorderThickness()));
        }
        window.setBackground(theme.getBackground());
        if (titlePane != null) {
            titlePane.setPreferredSize(new Dimension(0, theme.getDecorationParameters().getTitlePaneHeight()));
            window.addWindowStateListener((WindowEvent e) -> {
                RWindow windowFrame = (RWindow) e.getSource();
                if (windowFrame.getExtendedState() == JFrame.MAXIMIZED_BOTH) {
                    theme.getDecorationParameters().setWindowMaximized(true);
                    titlePane.setPreferredSize(new Dimension(0, theme.getDecorationParameters().getTitlePaneHeightMaximized()));
                    windowFrame.getRootPane().setBorder(BorderFactory.createLineBorder(window.getBackground(), theme.getDecorationParameters().getFrameBorderThicknessMaximized()));
                    if (titlePane.getControlBox().getRestoreButton() != null) {
                        titlePane.getControlBox().getRestoreButton().setControlBoxButtonType(ButtonType.RESTORE);
                    }
                } else {
                    theme.getDecorationParameters().setWindowMaximized(false);
                    titlePane.setPreferredSize(new Dimension(0, theme.getDecorationParameters().getTitlePaneHeight()));
                    windowFrame.getRootPane().setBorder(BorderFactory.createLineBorder(theme.getFrameBorderColor(), theme.getDecorationParameters().getFrameBorderThickness()));
                    if (titlePane.getControlBox().getRestoreButton() != null) {
                        titlePane.getControlBox().getRestoreButton().setControlBoxButtonType(ButtonType.MAXIMIZE);
                    }
                }
            });
        }
        window.pack();
        if (titlePane != null) {
            theme.getDecorationParameters().setControlPaneWidth(titlePane.getControlBox().getControlWidth() + 10);
        }
        windowProcEx.init(getHwnd(window));
        return new WindowsComponent(clientContentPane, titlePane);
    }

    private WinDef.HWND getHwnd(Window window) {
        WinDef.HWND hwnd = new WinDef.HWND();
        hwnd.setPointer(Native.getComponentPointer(window));
        return hwnd;
    }

    private void initTitlePane() {
        if (windowFrameType == WindowFrameType.NONE) {
            theme.getDecorationParameters().setTitlePaneHeight(0);
        } else {
            titlePane = new TitlePane(window, theme, windowFrameType);
            titlePane.setBackground(theme.getTitlePaneBackground());
            frameContentPane.add(titlePane, BorderLayout.NORTH);
        }
        initClientContentPane();
    }

    private void initClientContentPane() {
        clientContentPane = new JPanel();
        clientContentPane.setBackground(theme.getBackground());
        frameContentPane.add(clientContentPane);
    }
}

package raven.window;

import javax.swing.*;

/**
 * @author Raven
 */
public interface RWindow {

    int getExtendedState();

    JRootPane getRootPane();

    void setJMenuBar(JMenuBar menubar);
}

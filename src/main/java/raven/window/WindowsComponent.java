package raven.window;

import raven.window.control.TitlePane;

import java.awt.*;

/**
 * @author Raven
 */
public class WindowsComponent {

    public Container getContainer() {
        return container;
    }

    public TitlePane getTitlePane() {
        return titlePane;
    }

    public WindowsComponent(Container container, TitlePane titlePane) {
        this.container = container;
        this.titlePane = titlePane;
    }

    private final Container container;
    private final TitlePane titlePane;
}

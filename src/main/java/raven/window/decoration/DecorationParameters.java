package raven.window.decoration;

/**
 * @author Raven
 */
public class DecorationParameters {

    public boolean isWindowMaximized() {
        return windowMaximized;
    }

    public void setWindowMaximized(boolean windowMaximized) {
        this.windowMaximized = windowMaximized;
    }

    public int getTitlePaneHeight() {
        return titlePaneHeight;
    }

    public void setTitlePaneHeight(int titlePaneHeight) {
        this.titlePaneHeight = titlePaneHeight;
    }

    public int getTitlePaneHeightMaximized() {
        return titlePaneHeightMaximized;
    }

    public void setTitlePaneHeightMaximized(int titlePaneHeightMaximized) {
        this.titlePaneHeightMaximized = titlePaneHeightMaximized;
    }

    public int getControlPaneWidth() {
        return controlPaneWidth;
    }

    public void setControlPaneWidth(int controlPaneWidth) {
        this.controlPaneWidth = controlPaneWidth;
    }

    public int getControlButtonWidth() {
        return controlButtonWidth;
    }

    public void setControlButtonWidth(int controlButtonWidth) {
        this.controlButtonWidth = controlButtonWidth;
    }

    public int getIconWidth() {
        return iconWidth;
    }

    public void setIconWidth(int iconWidth) {
        this.iconWidth = iconWidth;
    }

    public int getFrameResizeBorderThickness() {
        return frameResizeBorderThickness;
    }

    public void setFrameResizeBorderThickness(int frameResizeBorderThickness) {
        this.frameResizeBorderThickness = frameResizeBorderThickness;
    }

    public int getFrameBorderThickness() {
        return frameBorderThickness;
    }

    public void setFrameBorderThickness(int frameBorderThickness) {
        this.frameBorderThickness = frameBorderThickness;
    }

    public int getFrameBorderThicknessMaximized() {
        return frameBorderThicknessMaximized;
    }

    public void setFrameBorderThicknessMaximized(int frameBorderThicknessMaximized) {
        this.frameBorderThicknessMaximized = frameBorderThicknessMaximized;
    }

    public int getExtraLeftWidth() {
        return extraLeftWidth;
    }

    public void setExtraLeftWidth(int extraLeftWidth) {
        this.extraLeftWidth = extraLeftWidth;
    }

    public int getExtraRightWidth() {
        return extraRightWidth;
    }

    public void setExtraRightWidth(int extraRightWidth) {
        this.extraRightWidth = extraRightWidth;
    }

    private boolean windowMaximized;
    private int titlePaneHeight = 28;
    private int titlePaneHeightMaximized = 23;
    private int controlPaneWidth = 0;
    private int controlButtonWidth = 34;
    private int iconWidth = 16;
    private int frameResizeBorderThickness = 5;
    private int frameBorderThickness = 1;
    private int frameBorderThicknessMaximized = 9;
    private int extraLeftWidth = 0;
    private int extraRightWidth = 0;
}

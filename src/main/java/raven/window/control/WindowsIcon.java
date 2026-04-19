package raven.window.control;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JComponent;

/**
 *
 * @author Raven
 */
public class WindowsIcon extends JComponent {

    public Image getIcon() {
        return image;
    }

    public void setImage(Image image) {
        this.image = image;
        createImage();
        repaint();

    }

    private BufferedImage buffImage;
    private Image image;

    public WindowsIcon() {
    }

    private void createImage() {
        if (image != null) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                buffImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
                Graphics2D g2 = buffImage.createGraphics();
                g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                Rectangle rec = getAutoSize(new ImageIcon(image), 16);
                g2.drawImage(image, rec.x, rec.y, rec.width, rec.height, null);
                g2.dispose();
            } else {
                buffImage = null;
            }
        } else {
            buffImage = null;
        }
    }

    private Rectangle getAutoSize(Icon image, int size) {
        int width = getWidth();
        int height = getHeight();
        int iw = image.getIconWidth();
        int ih = image.getIconHeight();
        double xScale = (double) size / iw;
        double yScale = (double) size / ih;
        double scale = Math.min(xScale, yScale);
        int w = (int) (scale * iw);
        int h = (int) (scale * ih);
        int x = (width - w) / 2;
        int y = (height - h) / 2;
        return new Rectangle(new Point(x, y), new Dimension(w, h));
    }

    @Override
    protected void paintComponent(Graphics g) {
        if (buffImage != null) {
            g.drawImage(buffImage, 0, 0, null);
        }
        super.paintComponent(g);
    }

    @Override
    public void setBounds(int x, int y, int width, int height) {
        super.setBounds(x, y, width, height);
        createImage();
    }
}

package view;

import javax.swing.*;
import java.awt.*;

public class BackgroundUtama extends JPanel {
    private final Image image;
    private final Color overlay;

    public BackgroundUtama(String fileName, Color overlay) {
        this.overlay = overlay;
        this.image = loadImage(fileName);
    }

    private Image loadImage(String fileName) {
        java.net.URL url = BackgroundUtama.class.getResource("/images/" + fileName);
        if (url != null) return new ImageIcon(url).getImage();

        java.io.File file = new java.io.File("src/images/" + fileName);
        if (file.exists()) return new ImageIcon(file.getAbsolutePath()).getImage();

        System.out.println("Gambar latar tidak ditemukan: " + fileName);
        return null;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (image == null) return;

        int panelW = getWidth(), panelH = getHeight();
        int imgW = image.getWidth(this), imgH = image.getHeight(this);
        if (imgW <= 0 || imgH <= 0) return;

        double scale = Math.max((double) panelW / imgW, (double) panelH / imgH);
        int drawW = (int) (imgW * scale);
        int drawH = (int) (imgH * scale);
        int x = (panelW - drawW) / 2;
        int y = panelH - drawH;

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.drawImage(image, x, y, drawW, drawH, this);

        g2.setColor(overlay);
        g2.fillRect(0, 0, panelW, panelH);
        g2.dispose();
    }
}
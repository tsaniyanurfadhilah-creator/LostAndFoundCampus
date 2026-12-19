import data.LostFoundData;
import view.MainFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) { }

        SwingUtilities.invokeLater(() -> {
            LostFoundData data = new LostFoundData("items.csv");
            new MainFrame(data).setVisible(true);
        });
    }
}

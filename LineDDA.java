import java.awt.*;
import javax.swing.*;

class LineDDA extends JPanel {
    int x0, y0, xend, yend;

    // Constructor to accept coordinates
    public LineDDA(int x0, int y0, int xend, int yend) {
        this.x0 = x0;
        this.y0 = y0;
        this.xend = xend;
        this.yend = yend;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int dx = xend - x0;
        int dy = yend - y0;
        float x = x0;
        float y = y0;
        float steps = Math.max(Math.abs(dx), Math.abs(dy));

        float xinc = dx / steps;
        float yinc = dy / steps;

        g.fillRect(x0, y0, 1, 1);

        for (int i = 0; i < steps; i++) {
            x += xinc;
            y += yinc;
            g.fillRect(Math.round(x), Math.round(y), 1, 1);
        }
    }

    public static void main(String[] args) {
        try {
            // Take input from user using JOptionPane
            int x0 = Integer.parseInt(JOptionPane.showInputDialog("Enter x0:"));
            int y0 = Integer.parseInt(JOptionPane.showInputDialog("Enter y0:"));
            int xend = Integer.parseInt(JOptionPane.showInputDialog("Enter xend:"));
            int yend = Integer.parseInt(JOptionPane.showInputDialog("Enter yend:"));

            // Set up JFrame
            JFrame frame = new JFrame("Line DDA Algorithm");
            LineDDA panel = new LineDDA(x0, y0, xend, yend);
            frame.add(panel);
            frame.setSize(1000, 1000);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid input! Please enter integers.");
        }
    }
}

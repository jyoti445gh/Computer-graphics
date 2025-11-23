import java.awt.*;
import javax.swing.*;

public class MidPointEllipse extends JPanel {

    int xc, yc, a, b;

    MidPointEllipse(int xc, int yc, int a, int b) {
        this.xc = xc;
        this.yc = yc;
        this.a = a;
        this.b = b;
    }

    @Override
    public void paint(Graphics g) {
        drawEllipse(g, xc, yc, a, b);
    }

    void drawEllipse(Graphics g, int xc, int yc, int a, int b) {

        double x = 0;
        double y = b;

        // Region 1 decision parameter
        double p1 = (b * b) - (a * a * b) + (0.25 * a * a);

        // Region 1: slope < 1
        while ((2 * b * b * x) < (2 * a * a * y)) {

            plotPoints(g, xc, yc, (int)x, (int)y);

            if (p1 < 0) {
                x++;
                p1 = p1 + (2 * b * b * x) + (b * b);
            } else {
                x++;
                y--;
                p1 = p1 + (2 * b * b * x) - (2 * a * a * y) + (b * b);
            }
        }

        // Region 2 decision parameter
        double p2 = (b * b * (x + 0.5) * (x + 0.5))
                   + (a * a * (y - 1) * (y - 1))
                   - (a * a * b * b);

        // Region 2: slope >= 1
        while (y >= 0) {

            plotPoints(g, xc, yc, (int)x, (int)y);

            if (p2 > 0) {
                y--;
                p2 = p2 - (2 * a * a * y) + (a * a);
            } else {
                x++;
                y--;
                p2 = p2 + (2 * b * b * x) - (2 * a * a * y) + (a * a);
            }
        }
    }

    void plotPoints(Graphics g, int xc, int yc, int x, int y) {
        g.fillRect(xc + x, yc + y, 1, 1);
        g.fillRect(xc - x, yc + y, 1, 1);
        g.fillRect(xc + x, yc - y, 1, 1);
        g.fillRect(xc - x, yc - y, 1, 1);
    }

    public static void main(String[] args) {

        int xc = 250, yc = 250;
        int a = 150, b = 100;

        JFrame frame = new JFrame("Mid-Point Ellipse Drawing Algorithm");
        MidPointEllipse panel = new MidPointEllipse(xc, yc, a, b);

        frame.add(panel);
        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
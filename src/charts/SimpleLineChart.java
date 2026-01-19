package charts;

import javax.swing.*;
import java.awt.*;

public class SimpleLineChart extends JPanel {

    private int[] data;

    public SimpleLineChart(int[] data) {
        this.data = data;
        setPreferredSize(new Dimension(500, 300));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (data.length < 2) return;

        Graphics2D g2 = (Graphics2D) g;
        int w = getWidth();
        int h = getHeight();

        int max = 1;
        for (int v : data) max = Math.max(max, v);

        int xGap = w / (data.length - 1);

        for (int i = 0; i < data.length - 1; i++) {
            int x1 = i * xGap;
            int y1 = h - (data[i] * h / max);
            int x2 = (i + 1) * xGap;
            int y2 = h - (data[i + 1] * h / max);

            g2.setColor(Color.BLUE);
            g2.drawLine(x1, y1, x2, y2);
            g2.fillOval(x1 - 3, y1 - 3, 6, 6);
        }
    }
}


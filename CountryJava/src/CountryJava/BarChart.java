package CountryJava;

import javax.swing.*;
import java.awt.*;

public class BarChart extends JPanel {

    private Country c1, c2;
    private float progress = 0f;
    private Timer timer; // timer to run animation

    public BarChart() {
        setPreferredSize(new Dimension(700, 200)); //to set size of chart
        setBackground(Color.white);
    }

    public void setData(Country c1, Country c2) { //only calls when comparing
        this.c1 = c1;
        this.c2 = c2;
        progress = 0f;

        if (timer != null && timer.isRunning()) {
            timer.stop();
        }

        timer = new Timer(16, e -> { //runs approx. 60 times per second
            progress += 0.05f; //slowly increases the animation
            if (progress >= 1f) {
                progress = 1f;
                ((Timer) e.getSource()).stop();
            }
            repaint(); //redraws the chart
        });
        timer.start();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (c1 == null || c2 == null) return;

        Graphics2D g2 = (Graphics2D) g; // Graphics 2d - Unit 6

        long max = Math.max(c1.getpop(), c2.getpop());
        int height = getHeight() - 30;

        int h1 = (int) ((c1.getpop() / (double) max) * height * progress);
        int h2 = (int) ((c2.getpop() / (double) max) * height * progress);
        /* c1.getpop()/ (double) max = tells what fraction of the population is this
        * height = Converts fraction to pixel
        * progress = goes from 0 to 1 every 16 ms */

        g2.setColor(new Color(121,27,225));
        g2.fillRect(100, height - h1, 100, h1);
        g2.setColor(Color.BLACK);
        g2.drawString(c1.getName(), 100, height + 15); //draws country name
        int y1 = Math.max(15, height - h1 - 5);
        g2.drawString(format(c1.getpop()), 100, y1); //draws population number

        g2.setColor(new Color(200,20,20));
        g2.fillRect(400, height - h2, 100, h2);
        g2.setColor(Color.BLACK);
        g2.drawString(c2.getName(), 400, height + 15);
        int y2 = Math.max(15, height - h2 - 5);
        g2.drawString(format(c2.getpop()), 400, y2);
    }

    private String format(long pop) { //to print 1M and 1B
        if (pop >= 1_000_000_000) {
            return String.format("%.1fB", pop / 1_000_000_000.0);
        }
        if (pop >= 1_000_000) {
            return String.format("%.1fM", pop / 1_000_000.0);
        }
        return String.valueOf(pop);
    }
}
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalTime;
import java.util.Random;

// about the project
// MAKING ANALOG CLOCK ONLY USING JAVA GUI

public class clockPanel extends JPanel implements ActionListener{

    final int panelWidth = 1250;
    final int panelHeight = 750;

    int xCenter;
    int yCenter;

    int num = 1;

    Random rand = new Random();
    Timer timer = new Timer(1000, this);

    clockPanel() {

        this.setPreferredSize(new Dimension(panelWidth, panelHeight));
        this.setBackground(Color.gray);
        this.setLayout(null);

        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);

    }

    public void draw(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        xCenter = panelWidth / 2;
        yCenter = panelHeight / 2;

        int radius = Math.min(getWidth(), getHeight() / 2 - 20);

        //g2.drawOval(xCenter - radius, yCenter - radius, 2 * radius, 2 * radius); //FACE OF OUR CLOCK

        //OVAL THAT SURROUNDS BIG FILLED OVAL
        g2.setStroke(new BasicStroke(40));
        g2.drawOval(xCenter - radius, yCenter - radius, 2 * radius, 2 * radius);

        //BIG FILLED OVAL THAT COVERS ALMOST ALL SCREEN
        g2.setColor(Color.white);
        g2.fillOval(xCenter - radius, yCenter - radius, 2 * radius, 2 * radius);

        LocalTime now = LocalTime.now();
        int hour = now.getHour();
        int minute = now.getMinute();
        int second = now.getSecond();

        // Draw the numbers
        drawNumbers(g2, xCenter, yCenter, radius);

        // Draw the hands of the clock
        drawHand(g2, xCenter, yCenter, radius * 0.6, (hour % 12 + minute / 60.0) * 30, 8);  // Hour hand
        drawHand(g2, xCenter, yCenter, radius * 0.8, minute * 6, 5);                        // Minute hand
        drawHand(g2, xCenter, yCenter, radius * 0.9, second * 6, 2, Color.RED);             // Second hand


    }

    // Helper method to draw the hands
    private void drawHand(Graphics2D g2d, int centerX, int centerY, double length, double angleDegrees, int thickness) {
        drawHand(g2d, centerX, centerY, length, angleDegrees, thickness, Color.BLACK);
    }

    private void drawHand(Graphics2D g2d, int centerX, int centerY, double length, double angleDegrees, int thickness, Color color) {
        // Convert degrees to radians
        double angleRadians = Math.toRadians(angleDegrees - 90);  // Adjusting by 90 to start at 12 o'clock
        int x = centerX + (int) (length * Math.cos(angleRadians));
        int y = centerY + (int) (length * Math.sin(angleRadians));

        // Set the thickness of the hand
        g2d.setStroke(new BasicStroke(thickness));
        g2d.setColor(color);

        g2d.drawLine(x, y, centerX, centerY);
    }

    // Method to draw the numbers around the clock
    private void drawNumbers(Graphics2D g2d, int centerX, int centerY, int radius) {
        g2d.setFont(new Font("Arial", Font.BOLD, 40));  // Set the font for the numbers
        g2d.setColor(Color.black);  // Set numbers color
        int numberRadius = radius - 30;  // Position numbers a bit inside the clock's edge

        for (int i = 1; i <= 12; i++) {
            double angle = Math.toRadians((i * 30) - 90);  // Each hour is 30 degrees, adjusting to start at 12 o'clock
            int x = centerX + (int) (numberRadius * Math.cos(angle));
            int y = centerY + (int) (numberRadius * Math.sin(angle)) + 10;  // Offset to center text vertically
            int strWidth = g2d.getFontMetrics().stringWidth(String.valueOf(i));  // Center the text horizontally
            g2d.drawString(String.valueOf(i), x - strWidth / 2, y);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        repaint();
    }
}

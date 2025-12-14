import javax.swing.*;
import java.awt.*;

public class BouncingBallApp extends JFrame implements Runnable {

    Thread th;
    JLabel ballLabel;

    int x = 50;
    int y = 50;

    int dx = 5;
    int dy = 5;

    int ballSize = 50;

    public BouncingBallApp() {
        this.setTitle("Moving Ball Application");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.setLayout(null);
        this.getContentPane().setBackground(Color.WHITE);

        ballLabel = new JLabel("⚽");
        ballLabel.setFont(new Font("Dialog", Font.PLAIN, 40));

        ballLabel.setBounds(x, y, ballSize, ballSize);

        this.add(ballLabel);

        // تشغيل المحرك
        th = new Thread(this);
        th.start();
    }

    @Override
    public void run() {
        while (true) {
            try {
                int width = this.getContentPane().getWidth();
                int height = this.getContentPane().getHeight();

                x = x + dx;
                y = y + dy;

                if (x < 0 || x + ballSize > width) {
                    dx = -dx;
                }

                if (y < 0 || y + ballSize > height) {
                    dy = -dy; // اعكس الإشارة
                }

                ballLabel.setLocation(x, y);

                Thread.sleep(20);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }


}
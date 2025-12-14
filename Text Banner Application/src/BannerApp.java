import javax.swing.*;
import java.awt.*;

public class BannerApp extends JFrame implements Runnable {

    Thread th;
    JLabel label;
    int x = 0;
    int y = 150;

    public BannerApp() {
        this.setTitle("Banner Application :)");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.setLayout(null);

        label = new JLabel("Java World");
        label.setFont(new Font("Tahoma", Font.BOLD, 20));

        label.setBounds(x, y, 150, 50);

        this.add(label);

        // تشغيل الثريد
        th = new Thread(this);
        th.start();
    }

    @Override
    public void run() {
        while (true) {
            try {
                x = x + 10;

                if (x > this.getWidth()) {
                    x = -100;
                }

                label.setLocation(x, y);

                Thread.sleep(100);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

 }

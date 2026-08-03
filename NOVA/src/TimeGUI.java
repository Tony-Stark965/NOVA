import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TimeGUI extends JFrame implements ActionListener {

    JLabel greetLabel, timeLabel, dateLabel, weatherLabel, quoteLabel;
    JButton back;
    Timer timer;
    boolean glow = false;

    TimeGUI() {

        setTitle("NOVA Date & Time");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        Color bg = new Color(8, 12, 35);
        Color blue = new Color(58, 123, 213);

        getContentPane().setBackground(bg);

        // TOP PANEL
        JPanel top = new JPanel();
        top.setBackground(bg);

        JLabel title = new JLabel("NOVA Date & Time");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 34));

        top.add(title);
        add(top, BorderLayout.NORTH);

        // CENTER PANEL
        JPanel center = new JPanel();
        center.setBackground(bg);
        center.setLayout(new GridLayout(5, 1));

        greetLabel = makeLabel("", 28);
        timeLabel = makeLabel("", 72);
        dateLabel = makeLabel("", 24);
        weatherLabel = makeLabel("", 24);
        quoteLabel = makeLabel("", 22);

        greetLabel.setForeground(new Color(180, 200, 255));
        dateLabel.setForeground(new Color(180, 200, 255));
        weatherLabel.setForeground(new Color(180, 200, 255));
        quoteLabel.setForeground(new Color(255, 220, 160));

        center.add(greetLabel);
        center.add(timeLabel);
        center.add(dateLabel);
        center.add(weatherLabel);
        center.add(quoteLabel);

        add(center, BorderLayout.CENTER);

        // BOTTOM PANEL
        JPanel bottom = new JPanel();
        bottom.setBackground(bg);

        back = new JButton("← Back");
        back.setBackground(blue);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Segoe UI", Font.BOLD, 16));
        back.setFocusPainted(false);

        bottom.add(back);
        add(bottom, BorderLayout.SOUTH);

        back.addActionListener(this);

        timer = new Timer(1000, e -> updateClock());
        timer.start();

        updateClock();

        setVisible(true);
    }

    JLabel makeLabel(String text, int size) {

        JLabel l = new JLabel(text, JLabel.CENTER);
        l.setForeground(Color.WHITE);
        l.setFont(new Font("Segoe UI", Font.BOLD, size));

        return l;
    }

    void updateClock() {

        Date now = new Date();

        String time =
        new SimpleDateFormat("hh:mm:ss a").format(now);

        String day =
        new SimpleDateFormat("EEEE").format(now);

        String date =
        new SimpleDateFormat("dd MMMM yyyy").format(now);

        int hour =
        Integer.parseInt(new SimpleDateFormat("HH").format(now));

        String greet, quote;

        if (hour < 12) {
            greet = "Good Morning ";
            quote = "Win the morning, win the day.";
        }
        else if (hour < 17) {
            greet = "Good Afternoon ";
            quote = "Stay focused. Keep building.";
        }
        else if (hour < 21) {
            greet = "Good Evening ";
            quote = "Discipline creates freedom.";
        }
        else {
            greet = "Good Night ";
            quote = "Rest now. Rise stronger tomorrow.";
        }

        greetLabel.setText(greet);

        timeLabel.setText(time);

        // Animated glow effect
        if (glow)
            timeLabel.setForeground(Color.WHITE);
        else
            timeLabel.setForeground(new Color(170, 210, 255));

        glow = !glow;

        dateLabel.setText(day + " • " + date);
        weatherLabel.setText("Mumbai • 33°C • Mostly Clear");
        quoteLabel.setText("\"" + quote + "\"");
    }

    public void actionPerformed(ActionEvent e) {

        timer.stop();
        dispose();
    }
}
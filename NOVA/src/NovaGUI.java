import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalTime;

public class NovaGUI extends JFrame implements ActionListener {

    RoundedButton b1, b2, b3, b4, b5, b6;
    String userName;

    NovaGUI() {

        userName = JOptionPane.showInputDialog(
                null,
                "Enter your name:",
                "NOVA",
                JOptionPane.PLAIN_MESSAGE
        );

        if (userName == null || userName.trim().equals(""))
            userName = "User";

        setTitle("NOVA AI Assistant");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GradientPanel bg = new GradientPanel();
        bg.setLayout(new BorderLayout());
        add(bg);

        // TOP PANEL
        JPanel top = new JPanel();
        top.setOpaque(false);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("NOVA");
        title.setFont(new Font("Segoe UI", Font.BOLD, 52));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Dynamic Greeting
        String greetText;
        int hour = LocalTime.now().getHour();

        if (hour < 12)
            greetText = "Good Morning, " + userName + " ";
        else if (hour < 17)
            greetText = "Good Afternoon, " + userName + " ";
        else
            greetText = "Good Evening, " + userName + " ";

        JLabel greet = new JLabel(greetText);
        greet.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        greet.setForeground(new Color(230, 230, 230));
        greet.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sub = new JLabel("What would you like to explore today?");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        sub.setForeground(new Color(180, 180, 180));
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        top.add(Box.createVerticalStrut(30));
        top.add(title);
        top.add(Box.createVerticalStrut(10));
        top.add(greet);
        top.add(Box.createVerticalStrut(8));
        top.add(sub);
        top.add(Box.createVerticalStrut(35));

        bg.add(top, BorderLayout.NORTH);

        // BUTTON GRID
        JPanel grid = new JPanel(new GridLayout(3, 2, 35, 35));
        grid.setOpaque(false);
        grid.setBorder(BorderFactory.createEmptyBorder(20, 250, 80, 250));

        b1 = new RoundedButton("🔍 Smart Search");
        b2 = new RoundedButton("🧮 Calculator Pro");
        b3 = new RoundedButton("🕒 Date & Time");
        b4 = new RoundedButton("🎯 Quiz Arena");
        b5 = new RoundedButton("📜 Activity History");
        b6 = new RoundedButton("🚪 Exit NOVA");

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);

        grid.add(b1);
        grid.add(b2);
        grid.add(b3);
        grid.add(b4);
        grid.add(b5);
        grid.add(b6);

        bg.add(grid, BorderLayout.CENTER);

        setVisible(true);
    }

 public void actionPerformed(ActionEvent e) {

    if (e.getSource() == b1) {

        new SearchGUI();
    }

    else if (e.getSource() == b2) {

        new CalculatorGUI();
    }

else if (e.getSource() == b3) {

    if(Main.historyCount < Main.history.length) {

        Main.history[Main.historyCount] =
        "Opened Date & Time Panel";

        Main.historyCount++;
    }

    new TimeGUI();
}

    else if (e.getSource() == b4) {

        new QuizGUI();
    }

    else if (e.getSource() == b5) {

        new HistoryGUI(Main.history, Main.historyCount);
    }

    else if (e.getSource() == b6) {

    int choice = JOptionPane.showConfirmDialog(
        this,
        "Are you sure you want to exit NOVA?",
        "Exit Confirmation",
        JOptionPane.YES_NO_OPTION
    );

    if(choice == JOptionPane.YES_OPTION) {

        JOptionPane.showMessageDialog(
            this,
            "Thank you, " + userName +
            "\nNOVA signing off.\nSee you again.",
            "Goodbye",
            JOptionPane.INFORMATION_MESSAGE
        );

        System.exit(0);
    }
}
}

public static void main(String[] args) {
    new NovaGUI();
}
}

// PREMIUM BACKGROUND
class GradientPanel extends JPanel {
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        GradientPaint gp = new GradientPaint(
                0, 0, new Color(8, 10, 35),
                getWidth(), getHeight(),
                new Color(25, 55, 120)
        );

        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());
    }
}

// ROUNDED PREMIUM BUTTON
class RoundedButton extends JButton {

    Color normal = new Color(58, 123, 213);
    Color hover = new Color(90, 155, 255);
    boolean entered = false;

    RoundedButton(String text) {
        super(text);

        setFont(new Font("Segoe UI Emoji", Font.BOLD, 22));
        setForeground(Color.WHITE);
        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                entered = true;
                repaint();
            }

            public void mouseExited(MouseEvent e) {
                entered = false;
                repaint();
            }
        });
    }

    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Shadow
        g2.setColor(new Color(0, 0, 0, 70));
        g2.fillRoundRect(6, 8, getWidth() - 6, getHeight() - 6, 35, 35);

        // Main button
        if (entered)
            g2.setColor(hover);
        else
            g2.setColor(normal);

        g2.fillRoundRect(0, 0, getWidth() - 6, getHeight() - 8, 35, 35);

        // Border glow
        g2.setColor(new Color(255, 255, 255, 60));
        g2.drawRoundRect(0, 0, getWidth() - 7, getHeight() - 9, 35, 35);

        super.paintComponent(g);
    }
}
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HistoryGUI extends JFrame implements ActionListener {

    JTextArea area;
    JButton clearBtn, backBtn;

    String[] history;
    int count;

    public HistoryGUI(String[] history, int count) {

        this.history = history;
        this.count = count;

        setTitle("NOVA Activity History");
        setSize(1000, 650);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Color bg = new Color(8,12,35);
        Color blue = new Color(58,123,213);
        Color card = new Color(18,28,65);

        getContentPane().setBackground(bg);

        // TITLE
        JLabel title = new JLabel("NOVA Activity History", SwingConstants.CENTER);
        title.setBounds(220, 20, 560, 40);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        add(title);

        JLabel sub = new JLabel("Your recent actions inside NOVA", SwingConstants.CENTER);
        sub.setBounds(280, 60, 430, 25);
        sub.setForeground(new Color(180,200,255));
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        add(sub);

        // TEXT AREA
        area = new JTextArea();
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Consolas", Font.PLAIN, 20));
        area.setBackground(card);
        area.setForeground(Color.WHITE);
        area.setMargin(new Insets(20,20,20,20));

        JScrollPane pane = new JScrollPane(area);
        pane.setBounds(80, 110, 820, 430);
        pane.setBorder(BorderFactory.createLineBorder(blue, 2));
        add(pane);

        // BUTTONS
        clearBtn = new JButton("Clear");
        clearBtn.setBounds(650, 570, 110, 40);
        clearBtn.setBackground(blue);
        clearBtn.setForeground(Color.WHITE);
        clearBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        clearBtn.setFocusPainted(false);
        add(clearBtn);

        backBtn = new JButton("← Back");
        backBtn.setBounds(780, 570, 120, 40);
        backBtn.setBackground(blue);
        backBtn.setForeground(Color.WHITE);
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        backBtn.setFocusPainted(false);
        add(backBtn);

        clearBtn.addActionListener(this);
        backBtn.addActionListener(this);

        loadHistory();

        setVisible(true);
    }

    void loadHistory() {

        area.setText("");

        if(count == 0) {

            area.setText("\n   No activity yet...");
            return;
        }

        int num = 1;

        for(int i = count - 1; i >= 0; i--) {

            String icon = "";

            if(history[i].toLowerCase().contains("search"))
                icon = " ";

            else if(history[i].toLowerCase().contains("calculator"))
                icon = " ";

            else if(history[i].toLowerCase().contains("quiz"))
                icon = "";

            else if(history[i].toLowerCase().contains("time"))
                icon = "";

            area.append(num + ". " + icon + history[i] + "\n\n");
            num++;
        }
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == clearBtn) {

            for(int i = 0; i < history.length; i++)
                history[i] = "";

            count = 0;
            loadHistory();
        }

        else if(e.getSource() == backBtn) {

            dispose();
        }
    }
}
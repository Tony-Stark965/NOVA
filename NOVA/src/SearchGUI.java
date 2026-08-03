import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SearchGUI extends JFrame implements ActionListener {

    JTextField searchField;
    JButton searchBtn, backBtn;
    JList<String> matchList;
    DefaultListModel<String> listModel;

    JTextArea resultArea;
    JLabel imageLabel;

    int[] currentMatches = new int[20];

    SearchGUI() {

        setTitle("NOVA Smart Search");
        setSize(1350, 780);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        Color bg = new Color(8,12,35);
        Color blue = new Color(58,123,213);

        getContentPane().setBackground(bg);

        // ================= TOP =================
        JPanel top = new JPanel();
        top.setBackground(bg);
        top.setBorder(BorderFactory.createEmptyBorder(15,20,15,20));

        JLabel title = new JLabel(" NOVA Smart Search");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));

        searchField = new JTextField(24);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        searchField.setPreferredSize(new Dimension(420,42));

        searchBtn = new JButton("Search");
        searchBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        searchBtn.setBackground(blue);
        searchBtn.setForeground(Color.WHITE);
        searchBtn.setFocusPainted(false);

        top.add(title);
        top.add(Box.createHorizontalStrut(20));
        top.add(searchField);
        top.add(Box.createHorizontalStrut(10));
        top.add(searchBtn);

        add(top, BorderLayout.NORTH);

        // ================= LEFT SIDEBAR =================
        JPanel left = new JPanel(new BorderLayout());
        left.setPreferredSize(new Dimension(260,0));
        left.setBackground(new Color(18,25,55));
        left.setBorder(BorderFactory.createEmptyBorder(15,15,15,10));

        JLabel m = new JLabel("Matches");
        m.setForeground(Color.WHITE);
        m.setFont(new Font("Segoe UI", Font.BOLD, 22));

        listModel = new DefaultListModel<>();
        matchList = new JList<>(listModel);
        matchList.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        matchList.setBackground(new Color(30,40,75));
        matchList.setForeground(Color.WHITE);
        matchList.setSelectionBackground(blue);
        matchList.setFixedCellHeight(40);

        JScrollPane listScroll = new JScrollPane(matchList);
        listScroll.setBorder(null);

        left.add(m, BorderLayout.NORTH);
        left.add(listScroll, BorderLayout.CENTER);

        add(left, BorderLayout.WEST);

        // ================= CENTER MAIN =================
        JPanel center = new JPanel(new GridLayout(1,2,15,0));
        center.setBackground(bg);
        center.setBorder(BorderFactory.createEmptyBorder(15,10,15,20));

        // Result Card
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setFont(new Font("Segoe UI", Font.PLAIN, 22));
        resultArea.setMargin(new Insets(25,25,25,25));
        resultArea.setText("Search any topic to begin.");

        JScrollPane resultScroll = new JScrollPane(resultArea);
        resultScroll.setBorder(BorderFactory.createLineBorder(new Color(220,220,220),2));

        // Image Card
        JPanel imagePanel = new JPanel(new BorderLayout());
        imagePanel.setBackground(Color.WHITE);
        imagePanel.setBorder(BorderFactory.createLineBorder(new Color(220,220,220),2));

        JLabel imgTitle = new JLabel(" Topic Visual", JLabel.CENTER);
        imgTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));

        imageLabel = new JLabel("No Image", JLabel.CENTER);
        imageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 20));

        imagePanel.add(imgTitle, BorderLayout.NORTH);
        imagePanel.add(imageLabel, BorderLayout.CENTER);

        center.add(resultScroll);
        center.add(imagePanel);

        add(center, BorderLayout.CENTER);

        // ================= BOTTOM =================
        JPanel bottom = new JPanel();
        bottom.setBackground(bg);
        bottom.setBorder(BorderFactory.createEmptyBorder(10,10,15,10));

        backBtn = new JButton("Back");
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        backBtn.setBackground(blue);
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);

        bottom.add(backBtn);

        add(bottom, BorderLayout.SOUTH);

        // EVENTS
        searchBtn.addActionListener(this);
        searchField.addActionListener(this);
        backBtn.addActionListener(this);

        matchList.addListSelectionListener(e -> {

            if(!e.getValueIsAdjusting()) {

                int index = matchList.getSelectedIndex();

                if(index >= 0) {

                    int realIndex = currentMatches[index];

                    resultArea.setText(Main.outputs[realIndex]);

                    showImage(Main.topics[realIndex]);
                }
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == backBtn) {
            dispose();
            return;
        }

        String input = searchField.getText().trim().toLowerCase();

        if(Main.historyCount < Main.history.length) {
            Main.history[Main.historyCount] =
            "Searched: " + input;
            Main.historyCount++;
        }

        listModel.clear();
        resultArea.setText("");
        imageLabel.setIcon(null);
        imageLabel.setText("No Image");

        int count = 0;

        for(int i=0; i<Main.topics.length; i++) {

            if(Main.topics[i].contains(input)) {

                currentMatches[count] = i;
                listModel.addElement(Main.topics[i]);
                count++;
            }
        }

        if(count == 0) {
            resultArea.setText("No topic found.");
        }

        else if(count == 1) {
            matchList.setSelectedIndex(0);
        }

        else {
            resultArea.setText("Select a topic from Matches panel.");
        }
    }

void showImage(String topic) {

    try {

        String path = "images/" + topic + ".png";

        ImageIcon icon = new ImageIcon(path);

        if(icon.getIconWidth() == -1) {
            imageLabel.setIcon(null);
            imageLabel.setText("No Image Found");
            return;
        }

        Image img = icon.getImage().getScaledInstance(
            420, 420, Image.SCALE_SMOOTH
        );

        imageLabel.setText("");
        imageLabel.setIcon(new ImageIcon(img));

    }

    catch(Exception e) {

        imageLabel.setIcon(null);
        imageLabel.setText("No Image Found");
    }
}
}
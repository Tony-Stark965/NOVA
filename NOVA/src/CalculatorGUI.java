import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorGUI extends JFrame implements ActionListener {

    JComboBox<String> box;
    JTextField t1, t2, t3, t4;
    JLabel l1, l2, l3, l4;
    JTextArea result;
    JButton calc, back;

    CalculatorGUI() {

        setTitle("NOVA Calculator Pro");
        setSize(1280, 760);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        Color bg = new Color(8,12,35);
        Color blue = new Color(58,123,213);

        getContentPane().setBackground(bg);

        // TOP
        JPanel top = new JPanel();
        top.setBackground(bg);

        JLabel title = new JLabel("NOVA Calculator Pro");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));

        top.add(title);
        add(top, BorderLayout.NORTH);

        // CENTER
        JPanel center = new JPanel(null);
        center.setBackground(bg);

        JLabel op = new JLabel("Choose Operation:");
        op.setBounds(70,50,220,30);
        op.setForeground(Color.WHITE);
        op.setFont(new Font("Segoe UI", Font.BOLD, 18));

        box = new JComboBox<>(Main.calcNames);
        box.setBounds(260,50,300,38);
        box.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        l1 = label("Input 1:",70,140);
        l2 = label("Input 2:",70,210);
        l3 = label("Input 3:",70,280);
        l4 = label("Input 4:",70,350);

        t1 = field(260,140);
        t2 = field(260,210);
        t3 = field(260,280);
        t4 = field(260,350);

        calc = new JButton("Calculate");
        calc.setBounds(250,450,180,45);
        calc.setBackground(blue);
        calc.setForeground(Color.WHITE);
        calc.setFont(new Font("Segoe UI", Font.BOLD, 18));

        result = new JTextArea();
        result.setEditable(false);
        result.setFont(new Font("Segoe UI", Font.PLAIN, 22));
        result.setMargin(new Insets(20,20,20,20));
        result.setText("Choose an operation.");

        JScrollPane sp = new JScrollPane(result);
        sp.setBounds(650,100,470,420);

        center.add(op);
        center.add(box);

        center.add(l1); center.add(l2); center.add(l3); center.add(l4);
        center.add(t1); center.add(t2); center.add(t3); center.add(t4);
        center.add(calc);
        center.add(sp);

        add(center, BorderLayout.CENTER);

        // BOTTOM
        JPanel bottom = new JPanel();
        bottom.setBackground(bg);

        back = new JButton("← Back");
        back.setBackground(blue);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Segoe UI", Font.BOLD, 16));

        bottom.add(back);
        add(bottom, BorderLayout.SOUTH);

        // EVENTS
        calc.addActionListener(this);
        back.addActionListener(this);
        box.addActionListener(this);

        updateFields();

        setVisible(true);
    }

    JLabel label(String text,int x,int y) {
        JLabel a = new JLabel(text);
        a.setBounds(x,y,120,30);
        a.setForeground(Color.WHITE);
        a.setFont(new Font("Segoe UI", Font.BOLD, 18));
        return a;
    }

    JTextField field(int x,int y) {
        JTextField t = new JTextField();
        t.setBounds(x,y,220,36);
        t.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        return t;
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==back) {
            dispose();
            return;
        }

        if(e.getSource()==box) {
            updateFields();
            return;
        }

        try {

            int op = box.getSelectedIndex() + 1;

            double a = val(t1);
            double b = val(t2);
            double c = val(t3);
            double d = val(t4);

            String ans = Main.calculate(op,a,b,c,d);

result.setText(ans);

if(Main.historyCount < Main.history.length) {

    String name = Main.calcNames[op - 1];

    Main.history[Main.historyCount] =
    "" + name + ": " + ans;

    Main.historyCount++;
}
        } catch(Exception ex) {
            result.setText("Invalid Input.");
        }
    }

void updateFields() {

    int op = box.getSelectedIndex() + 1;

    showAll(false);

    // Reset labels
    l1.setText("Input 1:");
    l2.setText("Input 2:");
    l3.setText("Input 3:");
    l4.setText("Input 4:");

    // Addition
    if(op == 1) {
        l1.setText("Number 1:");
        l2.setText("Number 2:");
        show12(2);
    }

    // Subtraction
    else if(op == 2) {
        l1.setText("First Number:");
        l2.setText("Second Number:");
        show12(2);
    }

    // Multiplication
    else if(op == 3) {
        l1.setText("Number 1:");
        l2.setText("Number 2:");
        show12(2);
    }

    // Division
    else if(op == 4) {
        l1.setText("Dividend:");
        l2.setText("Divisor:");
        show12(2);
    }

    // Square
    else if(op == 5) {
        l1.setText("Enter Number:");
        show12(1);
    }

    // Square Root
    else if(op == 6) {
        l1.setText("Enter Number:");
        show12(1);
    }

    // Power
    else if(op == 7) {
        l1.setText("Base:");
        l2.setText("Exponent:");
        show12(2);
    }

    // Percentage
    else if(op == 8) {
        l1.setText("Total Value:");
        l2.setText("Percentage:");
        show12(2);
    }

    // Differentiate
    else if(op == 9) {
        l1.setText("Power n:");
        show12(1);
    }

    // Integrate
    else if(op == 10) {
        l1.setText("Power n:");
        show12(1);
    }

    // Factorial
    else if(op == 11) {
        l1.setText("Integer:");
        show12(1);
    }

    // Trigonometry
    else if(op == 12) {
        l1.setText("Angle (deg):");
        show12(1);
    }

    // Logarithm
    else if(op == 13) {
        l1.setText("Enter Number:");
        show12(1);
    }

    // Quadratic
    else if(op == 14) {
        l1.setText("Coefficient a:");
        l2.setText("Coefficient b:");
        l3.setText("Coefficient c:");
        show12(3);
    }

    // BMI
    else if(op == 15) {
        l1.setText("Weight (kg):");
        l2.setText("Height (m):");
        show12(2);
    }

    // CGPA
    else if(op == 16) {
        l1.setText("Subject 1:");
        l2.setText("Subject 2:");
        l3.setText("Subject 3:");
        l4.setText("Subject 4:");
        show12(4);
    }

    // Unit Converter
    else if(op == 17) {
        l1.setText("Kilometers:");
        show12(1);
    }
}
    void showAll(boolean x) {
        l1.setVisible(x); l2.setVisible(x); l3.setVisible(x); l4.setVisible(x);
        t1.setVisible(x); t2.setVisible(x); t3.setVisible(x); t4.setVisible(x);
    }

    void show12(int n) {

        if(n>=1){ l1.setVisible(true); t1.setVisible(true); }
        if(n>=2){ l2.setVisible(true); t2.setVisible(true); }
        if(n>=3){ l3.setVisible(true); t3.setVisible(true); }
        if(n>=4){ l4.setVisible(true); t4.setVisible(true); }
    }

    double val(JTextField t) {

        if(t.getText().trim().equals(""))
            return 0;

        return Double.parseDouble(t.getText());
    }
}
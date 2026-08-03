import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizGUI extends JFrame implements ActionListener {

    JLabel title, subTitle, questionLabel, scoreLabel, progressLabel, resultLabel;
    JButton easyBtn, mediumBtn, hardBtn;
    JButton aBtn, bBtn, cBtn, dBtn, nextBtn, backBtn;
    JProgressBar bar;

    String[][] quiz;
    int index = 0;
    int score = 0;
    String correct = "";
    String levelName = "";

    Color bg = new Color(8,12,35);
    Color blue = new Color(58,123,213);
    Color darkCard = new Color(18,28,65);
    Color green = new Color(46,204,113);
    Color orange = new Color(241,196,15);
    Color red = new Color(231,76,60);

    public QuizGUI() {

        setTitle("NOVA Quiz Arena");
        setSize(1200,750);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(bg);

        title = label(" NOVA QUIZ ARENA", 34, 350, 20, 500, 40, Color.WHITE);
        add(title);

        subTitle = label("Challenge Your Brain", 18, 470, 65, 250, 25, new Color(180,200,255));
        add(subTitle);

        // Difficulty Cards
        easyBtn = button(" EASY", 180, 150, 220, 90, green);
        mediumBtn = button("MEDIUM", 480, 150, 220, 90, orange);
        hardBtn = button("HARD", 780, 150, 220, 90, red);

        add(easyBtn);
        add(mediumBtn);
        add(hardBtn);

        easyBtn.addActionListener(this);
        mediumBtn.addActionListener(this);
        hardBtn.addActionListener(this);

        // Quiz Components
        progressLabel = label("", 18, 510, 130, 180, 25, Color.WHITE);
        add(progressLabel);

        bar = new JProgressBar();
        bar.setBounds(350,160,500,20);
        bar.setStringPainted(false);
        bar.setForeground(blue);
        add(bar);

        questionLabel = label("", 26, 120, 230, 950, 40, Color.WHITE);
        add(questionLabel);

        aBtn = button("", 180, 340, 360, 60, blue);
        bBtn = button("", 650, 340, 360, 60, blue);
        cBtn = button("", 180, 440, 360, 60, blue);
        dBtn = button("", 650, 440, 360, 60, blue);

        add(aBtn); add(bBtn); add(cBtn); add(dBtn);

        aBtn.addActionListener(this);
        bBtn.addActionListener(this);
        cBtn.addActionListener(this);
        dBtn.addActionListener(this);

        scoreLabel = label("Score: 0", 20, 80, 640, 150, 30, Color.WHITE);
        add(scoreLabel);

        nextBtn = button("Next", 850, 635, 140, 40, blue);
        backBtn = button("← Back", 1000, 635, 130, 40, blue);

        add(nextBtn);
        add(backBtn);

        nextBtn.addActionListener(this);
        backBtn.addActionListener(this);

        resultLabel = label("", 28, 300, 560, 600, 40, new Color(255,220,160));
        add(resultLabel);

        hideQuiz();

        setVisible(true);
    }

    JLabel label(String txt,int size,int x,int y,int w,int h,Color c){
        JLabel l = new JLabel(txt,SwingConstants.CENTER);
        l.setBounds(x,y,w,h);
        l.setForeground(c);
        l.setFont(new Font("Segoe UI",Font.BOLD,size));
        return l;
    }

    JButton button(String txt,int x,int y,int w,int h,Color c){
        JButton b = new JButton(txt);
        b.setBounds(x,y,w,h);
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI",Font.BOLD,20));
        b.setFocusPainted(false);
        return b;
    }

    void hideQuiz(){
        progressLabel.setVisible(false);
        bar.setVisible(false);
        questionLabel.setVisible(false);
        aBtn.setVisible(false);
        bBtn.setVisible(false);
        cBtn.setVisible(false);
        dBtn.setVisible(false);
        nextBtn.setVisible(false);
        scoreLabel.setVisible(false);
        resultLabel.setVisible(false);
    }

    void showQuiz(){
        progressLabel.setVisible(true);
        bar.setVisible(true);
        questionLabel.setVisible(true);
        aBtn.setVisible(true);
        bBtn.setVisible(true);
        cBtn.setVisible(true);
        dBtn.setVisible(true);
        nextBtn.setVisible(true);
        scoreLabel.setVisible(true);
    }

    void startQuiz(String level){
        levelName = level;
        index = 0;
        score = 0;
        resultLabel.setVisible(false);

        if(level.equals("easy")){

            quiz = new String[][]{
                {"2 + 2 = ?", "3","4","5","6","4"},
                {"Capital of India?", "Delhi","Mumbai","Goa","Pune","Delhi"},
                {"5 x 3 = ?", "15","10","8","20","15"},
                {"Sun rises in?", "East","West","North","South","East"},
                {"Java is?", "Language","Food","Animal","Game","Language"}
            };
        }

        else if(level.equals("medium")){

            quiz = new String[][]{
                {"Derivative of x² ?", "x","2x","x²","4x","2x"},
                {"10² = ?", "100","10","20","1000","100"},
                {"CPU means?", "Central Processing Unit","Computer Unit","Core Power Unit","None","Central Processing Unit"},
                {"Pi value?", "3.14","2.14","4.13","1.11","3.14"},
                {"HTML is?", "Markup Language","Game","OS","Chip","Markup Language"}
            };
        }

        else{

            quiz = new String[][]{
                {"Integral of x dx ?", "x²/2 + C","x+C","2x","x³","x²/2 + C"},
                {"sqrt(144)?", "10","11","12","13","12"},
                {"Binary of 10?", "1010","1001","1111","1100","1010"},
                {"OOP pillar?", "Inheritance","Voltage","Gravity","HTML","Inheritance"},
                {"Java creator?", "James Gosling","Tesla","Newton","Elon","James Gosling"}
            };
        }

        easyBtn.setVisible(false);
        mediumBtn.setVisible(false);
        hardBtn.setVisible(false);

        showQuiz();
        loadQuestion();
    }

    void loadQuestion(){

        if(index == quiz.length){

            questionLabel.setText("QUIZ COMPLETED");
            aBtn.setVisible(false);
            bBtn.setVisible(false);
            cBtn.setVisible(false);
            dBtn.setVisible(false);
            nextBtn.setVisible(false);

            String rank;

            if(score == 5) rank = "GENIUS ";
            else if(score >= 4) rank = "SHARP MIND ";
            else if(score >= 3) rank = "GOOD TRY ";
            else rank = "KEEP PRACTICING ";

            resultLabel.setText("Score: " + score + "/5   •   " + rank);
            resultLabel.setVisible(true);
            
if(Main.historyCount < Main.history.length) {

    String showLevel =
    levelName.substring(0,1).toUpperCase()
    + levelName.substring(1);

    Main.history[Main.historyCount] =
    "Quiz " + showLevel +
    ": Score " + score + "/5 • " + rank;

    Main.historyCount++;
}
            return;
        }

        progressLabel.setText("Question " + (index+1) + " / 5");
        bar.setValue((index+1)*20);

        questionLabel.setText(quiz[index][0]);

        aBtn.setText("A. " + quiz[index][1]);
        bBtn.setText("B. " + quiz[index][2]);
        cBtn.setText("C. " + quiz[index][3]);
        dBtn.setText("D. " + quiz[index][4]);

        correct = quiz[index][5];

        scoreLabel.setText("Score: " + score);
    }

    void check(String ans){

        if(ans.equals(correct))
            score++;

        aBtn.setEnabled(false);
        bBtn.setEnabled(false);
        cBtn.setEnabled(false);
        dBtn.setEnabled(false);

        scoreLabel.setText("Score: " + score);
    }

    void enableButtons(){
        aBtn.setEnabled(true);
        bBtn.setEnabled(true);
        cBtn.setEnabled(true);
        dBtn.setEnabled(true);
    }

    public void actionPerformed(ActionEvent e){

        Object x = e.getSource();

        if(x == easyBtn) startQuiz("easy");
        else if(x == mediumBtn) startQuiz("medium");
        else if(x == hardBtn) startQuiz("hard");

        else if(x == aBtn) check(quiz[index][1]);
        else if(x == bBtn) check(quiz[index][2]);
        else if(x == cBtn) check(quiz[index][3]);
        else if(x == dBtn) check(quiz[index][4]);

        else if(x == nextBtn){
            index++;
            enableButtons();
            loadQuestion();
        }

        else if(x == backBtn){
            dispose();
        }
    }
}
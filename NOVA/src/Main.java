import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    static String[] history = new String[50];
    static int historyCount = 0;
    static String[] topics = {
        "derivative",
        "integration",
        "matrix",
        "transformer",
        "ohms law",
        "atom",
        "velocity",
        "force",
        "inheritance",
        "polymorphism"
    };

    static String[] outputs = {

        "TOPIC   : DERIVATIVE\n" +
        "SUBJECT : MATHS\n" +
        "Definition: Rate of change of a function.\n" +
        "Formula   : d/dx(x^2) = 2x\n" +
        "Use       : Slope, motion, optimization.",

        "TOPIC   : INTEGRATION\n" +
        "SUBJECT : MATHS\n" +
        "Definition: Reverse of differentiation.\n" +
        "Formula   : ∫x dx = x^2/2 + C\n" +
        "Use       : Area, volume, motion.",

        "TOPIC   : MATRIX\n" +
        "SUBJECT : MATHS\n" +
        "Definition: Rectangular arrangement of numbers.\n" +
        "Example   : [1 2]\n" +
        "            [3 4]\n" +
        "Use       : Solving equations.",

        "TOPIC   : TRANSFORMER\n" +
        "SUBJECT : BEE\n" +
        "Definition: Device that changes AC voltage.\n" +
        "Principle : Mutual induction.\n" +
        "Use       : Power transmission.",

        "TOPIC   : OHMS LAW\n" +
        "SUBJECT : BEE\n" +
        "Definition: Relation of V, I and R.\n" +
        "Formula   : V = I x R\n" +
        "Use       : Circuit calculations.",

        "TOPIC   : ATOM\n" +
        "SUBJECT : CHEMISTRY\n" +
        "Definition: Smallest unit of element.\n" +
        "Parts     : Proton, neutron, electron.\n" +
        "Use       : Basic unit of matter.",

        "TOPIC   : VELOCITY\n" +
        "SUBJECT : PHYSICS\n" +
        "Definition: Speed with direction.\n" +
        "Formula   : Velocity = Distance / Time\n" +
        "Use       : Motion analysis.",

        "TOPIC   : FORCE\n" +
        "SUBJECT : PHYSICS\n" +
        "Definition: Push or pull on object.\n" +
        "Formula   : F = m x a\n" +
        "Use       : Mechanics.",

        "TOPIC   : INHERITANCE\n" +
        "SUBJECT : JAVA\n" +
        "Definition: One class acquires another.\n" +
        "Keyword   : extends\n" +
        "Use       : Code reusability.",

        "TOPIC   : POLYMORPHISM\n" +
        "SUBJECT : JAVA\n" +
        "Definition: One interface, many forms.\n" +
        "Types     : Overloading, Overriding.\n" +
        "Use       : Flexibility in coding."
    };
static String[] calcNames = {
    "Addition",
    "Subtraction",
    "Multiplication",
    "Division",
    "Square",
    "Square Root",
    "Power",
    "Percentage",
    "Differentiate x^n",
    "Integrate x^n",
    "Factorial",
    "Trigonometry",
    "Logarithm",
    "Quadratic Equation",
    "BMI Calculator",
    "CGPA Calculator",
    "Unit Converter"
};
static String calculate(int op, double a, double b, double c, double d) {

    if(op == 1) return "Result = " + (a+b);
    if(op == 2) return "Result = " + (a-b);
    if(op == 3) return "Result = " + (a*b);
    if(op == 4) return (b!=0) ? "Result = " + (a/b) : "Cannot divide by zero.";
    if(op == 5) return "Square = " + (a*a);
    if(op == 6) return "Square Root = " + Math.sqrt(a);
    if(op == 7) return "Answer = " + Math.pow(a,b);
    if(op == 8) return b + "% of " + a + " = " + ((a*b)/100);

    if(op == 9)
        return "d/dx(x^" + (int)a + ") = " + (int)a + "x^" + (int)(a-1);

    if(op == 10)
        return "∫x^" + (int)a + " dx = x^" + (int)(a+1) + "/" + (int)(a+1) + " + C";

    if(op == 11) {

        int n = (int)a, fact = 1;

        for(int i=1;i<=n;i++)
            fact *= i;

        return "Factorial = " + fact;
    }

    if(op == 12) {

        double rad = Math.toRadians(a);

        return "sin = " + String.format("%.4f", Math.sin(rad))
        + "\ncos = " + String.format("%.4f", Math.cos(rad))
        + "\ntan = " + String.format("%.4f", Math.tan(rad));
    }

    if(op == 13)
        return "log = " + Math.log10(a);


    if(op == 14) {

        double disc = (b*b) - (4*a*c);

        if(disc >= 0) {

            double r1 = (-b + Math.sqrt(disc)) / (2*a);
            double r2 = (-b - Math.sqrt(disc)) / (2*a);

            return "x1 = " + r1 + "\nx2 = " + r2;
        }

        return "Imaginary roots.";
    }

    if(op == 15)
        return "BMI = " + String.format("%.2f", a/(b*b));

    if(op == 16)
        return "CGPA = " + String.format("%.2f", (a+b+c+d)/4);

    if(op == 17)
        return a + " km = " + (a*1000) + " meters";

    return "Invalid Operation.";
}    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

System.out.println("=================================");
System.out.println("        WELCOME TO NOVA");
System.out.println("=================================");
System.out.println("Hello, I am NOVA.");
System.out.println("Your Academic AI Assistant.");
System.out.print("Enter your name: ");

String userName = sc.nextLine();

System.out.println();
System.out.println("Welcome, " + userName + "!");
System.out.println("How may I assist you today?");
System.out.println("=================================");

        String[] history = new String[10];
        int historyCount = 0;
        int choice;

        do {
            System.out.println();
            System.out.println("=================================");
            System.out.println("NOVA MAIN MENU");
            System.out.println("=================================");
            System.out.println("Hey " + userName + ", what's on your mind?");
            System.out.println("---------------------------------");
            System.out.println("0. Launch NOVA GUI");
            System.out.println("1. Smart Search");
            System.out.println("2. Calculator Pro");
            System.out.println("3. Date & Time Panel");
            System.out.println("4. Quiz Arena");
            System.out.println("5. Activity History");
            System.out.println("6. Exit NOVA");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
case 0:
    new NovaGUI();
    history[historyCount] = "Opened NOVA GUI";
    historyCount++;
    break;
    
case 1:

    System.out.print("Enter topic: ");
    String topic = sc.nextLine().trim().toLowerCase();

    if (historyCount < 10) {
        history[historyCount] = "Searched: " + topic;;
        historyCount++;
    }

    int[] matches = new int[10];
    int count = 0;

    // Find matches
    for (int i = 0; i < topics.length; i++) {
        if (topics[i].contains(topic)) {
            matches[count] = i;
            count++;
        }
    }

    if (count == 0) {
        System.out.println("Topic not found.");
    }

    else if (count == 1) {
        System.out.println("=================================");
        System.out.println(outputs[matches[0]]);
        System.out.println("=================================");
    }

    else {
        System.out.println("Possible matches:");

        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + topics[matches[i]]);
        }

        System.out.print("Enter match number: ");
        int choice2 = sc.nextInt();
        sc.nextLine();

        if (choice2 >= 1 && choice2 <= count) {
            System.out.println("=================================");
            System.out.println(outputs[matches[choice2 - 1]]);
            System.out.println("=================================");
        } else {
            System.out.println("Invalid choice.");
        }
    }

break;
case 2:

if(historyCount < history.length) {
    history[historyCount] = "Opened Calculator Pro";
    historyCount++;
}

System.out.println("=================================");
System.out.println("       NOVA CALCULATOR PRO");
System.out.println("=================================");

for(int i = 0; i < calcNames.length; i++) {
    System.out.println((i + 1) + ". " + calcNames[i]);
}

System.out.print("Choose Operation: ");
int op = sc.nextInt();

double a = 0, b = 0, c = 0, d = 0;

// ADDITION
if(op == 1) {

    System.out.print("How many numbers to add (2-4): ");
    int n = sc.nextInt();

    double sum = 0;

    for(int i = 1; i <= n; i++) {
        System.out.print("Enter Number " + i + ": ");
        sum += sc.nextDouble();
    }

    System.out.println("Result = " + sum);
}

// SUBTRACTION
else if(op == 2) {

    System.out.print("Enter First Number: ");
    a = sc.nextDouble();

    System.out.print("Enter Second Number: ");
    b = sc.nextDouble();

    System.out.println("Result = " + (a - b));
}

// MULTIPLICATION
else if(op == 3) {

    System.out.print("How many numbers to multiply (2-4): ");
    int n = sc.nextInt();

    double mul = 1;

    for(int i = 1; i <= n; i++) {
        System.out.print("Enter Number " + i + ": ");
        mul *= sc.nextDouble();
    }

    System.out.println("Result = " + mul);
}

// DIVISION
else if(op == 4) {

    System.out.print("Enter Dividend: ");
    a = sc.nextDouble();

    System.out.print("Enter Divisor: ");
    b = sc.nextDouble();

    if(b != 0)
        System.out.println("Result = " + (a / b));
    else
        System.out.println("Cannot divide by zero.");
}

// SQUARE / ROOT / LOG / FACTORIAL
else if(op == 5 || op == 6 || op == 11 || op == 13) {

    System.out.print("Enter Number: ");
    a = sc.nextDouble();

    System.out.println(calculate(op,a,b,c,d));
}

// POWER
else if(op == 7) {

    System.out.print("Enter Base: ");
    a = sc.nextDouble();

    System.out.print("Enter Exponent: ");
    b = sc.nextDouble();

    System.out.println(calculate(op,a,b,c,d));
}

// PERCENTAGE
else if(op == 8) {

    System.out.print("Enter Total Value: ");
    a = sc.nextDouble();

    System.out.print("Enter Percentage: ");
    b = sc.nextDouble();

    System.out.println(calculate(op,a,b,c,d));
}

// DIFFERENTIATE / INTEGRATE
else if(op == 9 || op == 10) {

    System.out.print("Enter Power n for x^n: ");
    a = sc.nextDouble();

    System.out.println(calculate(op,a,b,c,d));
}

// TRIGONOMETRY
else if(op == 12) {

    System.out.print("Enter Angle in Degrees: ");
    a = sc.nextDouble();

    System.out.println(calculate(op,a,b,c,d));
}

// QUADRATIC
else if(op == 14) {

    System.out.print("Enter coefficient a: ");
    a = sc.nextDouble();

    System.out.print("Enter coefficient b: ");
    b = sc.nextDouble();

    System.out.print("Enter coefficient c: ");
    c = sc.nextDouble();

    System.out.println(calculate(15,a,b,c,d));
}

// BMI
else if(op == 15) {

    System.out.print("Enter Weight (kg): ");
    a = sc.nextDouble();

    System.out.print("Enter Height (m): ");
    b = sc.nextDouble();

    System.out.println(calculate(16,a,b,c,d));
}

// CGPA
else if(op == 16) {

    System.out.print("Enter Subject 1 GPA: ");
    a = sc.nextDouble();

    System.out.print("Enter Subject 2 GPA: ");
    b = sc.nextDouble();

    System.out.print("Enter Subject 3 GPA: ");
    c = sc.nextDouble();

    System.out.print("Enter Subject 4 GPA: ");
    d = sc.nextDouble();

    System.out.println(calculate(17,a,b,c,d));
}

// UNIT CONVERTER
else if(op == 17) {

    System.out.print("Enter Kilometers: ");
    a = sc.nextDouble();

    System.out.println(calculate(18,a,b,c,d));
}

System.out.println("=================================");

break;
case 3:
if (historyCount < 10) {
    history[historyCount] = "Checked Date & Time";
    historyCount++;
}
    java.time.LocalDateTime now = java.time.LocalDateTime.now();

    java.time.format.DateTimeFormatter dateFormat =
        java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy");

    java.time.format.DateTimeFormatter timeFormat =
        java.time.format.DateTimeFormatter.ofPattern("hh:mm:ss a");

    java.time.format.DateTimeFormatter dayFormat =
        java.time.format.DateTimeFormatter.ofPattern("EEEE");

    System.out.println("=================================");
    System.out.println("         DATE & TIME PANEL");
    System.out.println("=================================");
    System.out.println("Date : " + now.format(dateFormat));
    System.out.println("Day  : " + now.format(dayFormat));
    System.out.println("Time : " + now.format(timeFormat));
    System.out.println("Zone : IST");
    System.out.println("=================================");
history[historyCount] = "Opened Date & Time";
historyCount++;
break;
case 4:
if (historyCount < 10) {
    history[historyCount] = "Played Quiz";
    historyCount++;
}
    int score = 0;
    int subject, level, ans;

    System.out.println("=================================");
    System.out.println("         QUIZ PRO MODULE");
    System.out.println("=================================");
    System.out.println("Choose Subject:");
    System.out.println("1. Java");
    System.out.println("2. Maths");
    System.out.println("3. Physics");
    System.out.println("4. Chemistry");
    System.out.println("5. BEE");
    System.out.println("6. Mixed");
    System.out.print("Enter choice: ");
    subject = sc.nextInt();

    System.out.println("---------------------------------");
    System.out.println("Choose Difficulty:");
    System.out.println("1. Easy");
    System.out.println("2. Medium");
    System.out.println("3. Hard");
    System.out.print("Enter level: ");
    level = sc.nextInt();

    System.out.println("=================================");

    // JAVA QUIZ
    if (subject == 1) {

        System.out.println("1. Which keyword is used for inheritance?");
        System.out.println("1. import  2. extends  3. package  4. super");
        ans = sc.nextInt();
        if (ans == 2) score++;

        System.out.println("2. Java supports polymorphism?");
        System.out.println("1. Yes  2. No");
        ans = sc.nextInt();
        if (ans == 1) score++;
    }

    // MATHS QUIZ
    else if (subject == 2) {

        System.out.println("1. Derivative of x^2 ?");
        System.out.println("1. x  2. 2x  3. x^2  4. 2");
        ans = sc.nextInt();
        if (ans == 2) score++;

        System.out.println("2. ∫x dx = ?");
        System.out.println("1. x^2/2 + C  2. x+C  3. 2x  4. 1");
        ans = sc.nextInt();
        if (ans == 1) score++;
    }

    // PHYSICS QUIZ
    else if (subject == 3) {

        System.out.println("1. Unit of force?");
        System.out.println("1. Joule  2. Newton  3. Volt  4. Watt");
        ans = sc.nextInt();
        if (ans == 2) score++;

        System.out.println("2. Formula of velocity?");
        System.out.println("1. d/t  2. m*a  3. V/I  4. P/t");
        ans = sc.nextInt();
        if (ans == 1) score++;
    }

    // CHEMISTRY QUIZ
    else if (subject == 4) {

        System.out.println("1. Smallest unit of element?");
        System.out.println("1. Atom  2. Cell  3. Molecule  4. Ion");
        ans = sc.nextInt();
        if (ans == 1) score++;

        System.out.println("2. pH less than 7 means?");
        System.out.println("1. Acidic  2. Basic  3. Neutral  4. Salt");
        ans = sc.nextInt();
        if (ans == 1) score++;
    }

    // BEE QUIZ
    else if (subject == 5) {

        System.out.println("1. Formula of Ohms Law?");
        System.out.println("1. F=ma  2. V=IR  3. P=W/t  4. E=mc2");
        ans = sc.nextInt();
        if (ans == 2) score++;

        System.out.println("2. Transformer works on?");
        System.out.println("1. Friction  2. Mutual Induction  3. Gravity  4. Heat");
        ans = sc.nextInt();
        if (ans == 2) score++;
    }

    // MIXED QUIZ
    else if (subject == 6) {

        System.out.println("1. Derivative of x^2 ?");
        System.out.println("1. 2x  2. x  3. x^2");
        ans = sc.nextInt();
        if (ans == 1) score++;

        System.out.println("2. Unit of force?");
        System.out.println("1. Volt  2. Newton  3. Watt");
        ans = sc.nextInt();
        if (ans == 2) score++;

        System.out.println("3. Inheritance keyword?");
        System.out.println("1. super  2. extends  3. import");
        ans = sc.nextInt();
        if (ans == 2) score++;
    }

    // RESULT
    System.out.println("=================================");
    System.out.println("           QUIZ RESULT");
    System.out.println("=================================");
    System.out.println("Score = " + score);

    if (score >= 3)
        System.out.println("Excellent!");
    else if (score >= 2)
        System.out.println("Good Job!");
    else
        System.out.println("Keep Practicing!");

    System.out.println("=================================");

    sc.nextLine();
history[historyCount] = "Played Quiz Arena";
historyCount++;
break;
case 5:

    new HistoryGUI(history, historyCount);

break;
case 6:
    System.out.println("=================================");
    System.out.println("        SESSION CLOSED");
    System.out.println("=================================");
    System.out.println("Thank you, " + userName + "");
    System.out.println(" \n NOVA signing off. \n See you again.");
    System.out.println(" Goodbye");
    System.out.println("=================================");
            }

        } while (choice != 6);

        sc.close();
    }
}
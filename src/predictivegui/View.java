package predictivegui;

import javax.swing.*;
import java.awt.*;

public class View extends JFrame {

    public JTextArea textArea = new JTextArea(3, 20);
    public JButton btn1 = new JButton("1");
    public JButton btn2 = new JButton("<html>2 abc</html>");
    public JButton btn3 = new JButton("<html>3 def</html>");
    public JButton btn4 = new JButton("<html>4 ghi</html>");
    public JButton btn5 = new JButton("<html>5 jkl</html>");
    public JButton btn6 = new JButton("<html>6 mno</html>");
    public JButton btn7 = new JButton("<html>7 pqrs</html>");
    public JButton btn8 = new JButton("<html>8 tuv</html>");
    public JButton btn9 = new JButton("<html>9 wxyz</html>");
    public JButton btnStar = new JButton("*");
    public JButton btn0 = new JButton("0");
    public JButton btnHash = new JButton("#");

    public View() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 700);

        JPanel pad = new JPanel(new GridLayout(4, 3, 5, 5));
        pad.add(btn1); pad.add(btn2); pad.add(btn3);
        pad.add(btn4); pad.add(btn5); pad.add(btn6);
        pad.add(btn7); pad.add(btn8); pad.add(btn9);
        pad.add(btnStar); pad.add(btn0); pad.add(btnHash);

        add(new JScrollPane(textArea), BorderLayout.NORTH);
        add(pad, BorderLayout.CENTER);
    }
}

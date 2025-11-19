package predictivegui;


public class Controller {

    public static void main(String[] args) {

        if (args.length < 1) {
            System.out.println("Usage: java predictivegui.Controller <dictPath>");
            return;
        }

        String dictPath = args[0];

        Model model = new Model(dictPath);
        View view = new View();

        view.btn2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.pressDigit(2);
                update(view, model);
            }
        });

        view.btn3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.pressDigit(3);
                update(view, model);
            }
        });

        view.btn4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.pressDigit(4);
                update(view, model);
            }
        });

        view.btn5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.pressDigit(5);
                update(view, model);
            }
        });

        view.btn6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.pressDigit(6);
                update(view, model);
            }
        });

        view.btn7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.pressDigit(7);
                update(view, model);
            }
        });

        view.btn8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.pressDigit(8);
                update(view, model);
            }
        });

        view.btn9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.pressDigit(9);
                update(view, model);
            }
        });

        view.btnStar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.pressStar();
                update(view, model);
            }
        });

        view.btn0.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.pressZero();
                update(view, model);
            }
        });

        view.btnHash.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.pressHash();
                update(view, model);
            }
        });

        view.setVisible(true);
    }

    private static void update(View view, Model model) {
        view.textArea.setText(model.getDisplayedText() + model.getCurrentWord());
    }
}

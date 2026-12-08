import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        // The window that keeps popping up
        JFrame window = new JFrame("Popup");
        window.pack();
        window.setSize(600, 400);
        window.setLocationRelativeTo(null);
        window.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        quizPanel panel = new quizPanel();
        window.add(panel);
        window.setVisible(true);
        window.toFront();

        //Every 5 seconds show the window again
        Timer timer = new Timer(5000, e -> {
            //Makes sure there is not already an existing panel
            if(!window.isVisible())
            {
                panel.newQuestion();
                window.setVisible(true);
                window.toFront();
            }


        });

        timer.start();
    }
}
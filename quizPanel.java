import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import java.util.Scanner;
import java.io.File;
import java.util.ArrayList;
import java.awt.Image;

public class quizPanel extends JPanel{

    private File vietFile;
    private File engFile;
    private ArrayList<String> englishWords = new ArrayList<>();
    private ArrayList<String> vietWords = new ArrayList<>();
    private String question, answer;
    private String[] words = new String[4]; //every time I call a new question i reset this array with 4 options
    private JLabel vietWord = new JLabel();
    private JButton button1 = new JButton();
    private JButton button2 = new JButton();
    private JButton button3 = new JButton();
    private JButton button4 = new JButton();
    //Generate the image for the buttons
    private ImageIcon option1 = new ImageIcon("correctWindow.png");
    private Image scaled = option1.getImage().getScaledInstance(240, 150, Image.SCALE_SMOOTH);
    private ImageIcon scaledImg = new ImageIcon(scaled);
    private ImageIcon background = new ImageIcon("bg.png");

//////////////////////////////////////////////////////////////////////////
/// My Constuctor
/// //////////////////////////////////////////////////////////////////////
    public quizPanel() {
        setPreferredSize(new Dimension(600, 400));
        setBackground(new Color(201, 190, 255));
        vietFile = new File("vietWords.txt");
        engFile = new File("englishWords.txt");
        //Java did not allow this without the try/catch because it was worried about a FileNotFoundException
        try {
            Scanner vietRead = new Scanner(vietFile);
            Scanner engRead = new Scanner(engFile);

            //Puts all the vietnamese words into an ArrayList
            while (vietRead.hasNextLine()) {
                vietWords.add(vietRead.nextLine());
            }

            //Puts all the english words into an ArrayList
            while (engRead.hasNextLine()) {
                englishWords.add(engRead.nextLine());
            }

            vietRead.close();
            engRead.close();

        } catch (java.io.FileNotFoundException e) {
            System.out.println("Couldn't find file");
        }

        //Actions listener for when any button is pressed
        ActionListener listener = e -> {
            JButton clicked = (JButton) e.getSource();   // which button was pressed

            if (clicked.getText().equals(answer)) {
                SwingUtilities.getWindowAncestor(this).setVisible(false);
            } else {

            }
        };

        //Assigning each button with the action listener
        button1.addActionListener(listener);
        button2.addActionListener(listener);
        button3.addActionListener(listener);
        button4.addActionListener(listener);

        //Basically, this formats the words in each frame
        JButton[] answerButtons = { button1, button2, button3, button4 };
        for (JButton b : answerButtons) {
            b.setIcon(scaledImg);                        // the window.png image
            b.setHorizontalTextPosition(JButton.CENTER); // text centered horizontally on the image
            b.setVerticalTextPosition(JButton.CENTER);   // text centered vertically on the image
            b.setForeground(Color.BLACK);                // text color
            b.setFont(new Font("Arial", Font.BOLD, 30));

            b.setBorderPainted(false);
            b.setContentAreaFilled(false);
            b.setFocusPainted(false);
            b.setOpaque(false);
        }

        //Shoutout AJ
        this.setLayout(new BorderLayout()); //ig sizes to fit the window
        //Stuff for the vocab word at top
        vietWord.setHorizontalAlignment(SwingConstants.CENTER); //puts the word in the middle
        vietWord.setFont(new Font("Arial", Font.BOLD, 32));
        vietWord.setPreferredSize(new Dimension(600, 70));  // width, height
        this.add(vietWord, BorderLayout.NORTH);
        //Sets the side margins
        JPanel margin1 = new JPanel();
        margin1.setOpaque(false);
        margin1.setPreferredSize(new Dimension(20, 400));
        this.add(margin1, BorderLayout.WEST);
        JPanel margin2 = new JPanel();
        margin2.setOpaque(false);
        margin2.setPreferredSize(new Dimension(20, 400));
        this.add(margin2, BorderLayout.EAST);
        //Multiple choice selections
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        buttonPanel.setOpaque(false);
        buttonPanel.add(button1);
        buttonPanel.add(button2);
        buttonPanel.add(button3);
        buttonPanel.add(button4);
        this.add(buttonPanel);

        this.newQuestion();


    }



    public void newWords()
    {
        Random random = new Random();
        int lineInFile = random.nextInt(englishWords.size());
        question = vietWords.get(lineInFile);
        answer = englishWords.get(lineInFile);
        int answerDex = random.nextInt(4);
        words[answerDex] = answer;
        ArrayList<Integer> numsChosen = new ArrayList<>(); //to make sure none of the options are repeats I keep track
        for(int i = 0; i <= 3; i++)
        {
            if(i != answerDex) {
                int ranDex = random.nextInt(englishWords.size());
                while (ranDex == lineInFile || numsChosen.contains(ranDex)){
                    ranDex = random.nextInt(englishWords.size());
                }
                numsChosen.add(ranDex);
                words[i] = englishWords.get(ranDex);
            }
        }
    }

    public void newQuestion()
    {
        this.newWords();
        button1.setText(words[0]);
        button2.setText(words[1]);
        button3.setText(words[2]);
        button4.setText(words[3]);
        vietWord.setText(question);

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(background.getImage(), 0, 0, getWidth(), getHeight(), this);
    }
}

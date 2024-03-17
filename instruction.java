import javax.swing.JLabel;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.IOException;
import javax.swing.JPanel;
import javax.swing.JTextArea;



public class instruction extends JPanel{

    private JTextArea instruct;
    
    public instruction(){
    instruct= new JTextArea(15, 20);
    this.add(instruct);
    instruct.setBackground(Color.decode("#19171c"));
    instruct.setForeground(Color.decode("#7d7f88"));
    instruct.setFont(new Font("Consolas", Font.PLAIN, 20));
    instruct.setLineWrap(true);
    instruct.setWrapStyleWord(true);//
    }
}
    
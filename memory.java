import javax.swing.JPanel;
import javax.swing.JTextArea;

import java.awt.TextArea;

import javax.swing.JLabel;

public class memory extends JPanel {
    private JLabel memoire1;
    private JLabel memoire2;
    private JTextArea zoneMemoire1;
    private JTextArea zoneMemoire2;
    public memory(){
        memoire1=new JLabel("zone memoire 1");
        memoire2=new JLabel("zone memoire 2");
        
        zoneMemoire1 = new JTextArea(20,12);
        zoneMemoire2 = new JTextArea(20,12);
        this.add(memoire1);
        this.add(memoire2);
        this.add(zoneMemoire1);
        this.add(zoneMemoire2);

 }

}

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JFrame;
import javax.swing.JTextArea;

public class interfaceG extends JFrame {

    private JTextArea zoneMemoire1;
    private JTextArea zoneMemoire2;

    public interfaceG() {
        this.setSize(1200, 700);
        this.setResizable(true);
        bouton button=new bouton();
        this.add(button,BorderLayout.SOUTH);
        button.setBounds(20,100,200,40);
       // button.setLocation(900,500);//
        memory memoire=new memory();
        this.add(memoire,BorderLayout.EAST);
        instructionJ in=new instructionJ();
        this.add(in,BorderLayout.WEST);
        /*image image=new image();
        this.add(image);*/

        /*zoneJeu arena= new zoneJeu();
        this.add(arena);*/
        this.setVisible(true);


        
        
    
    }

    public static void main(String[] args) {
        interfaceG mm = new interfaceG();
    }
}
 


    
import javax.swing.JButton;
import javax.swing.JPanel;
public class bouton extends JPanel{

    private JButton boutonPas;
    private JButton boutonStop;
    private JButton boutonAutomatique;
    private JButton boutonPause;
    private JButton boutonPlus;
    private JButton boutonMoins;

   
   
    public bouton(){
        boutonPas=new JButton("pas");
         boutonStop=new JButton("stop");
         boutonAutomatique=new JButton("automatique");
        boutonPause=new JButton("Pause");//activable que si automatique est activéé//
        boutonPlus=new JButton("+");//accelere la vitesse d'execution automatique //
        boutonMoins=new JButton("-");//diminue la vitesse d'execution de automatique//
        boutonPas.setBounds(90,100,125,25);
        this.add(boutonPas);
        
        this.add(boutonStop);
         
        this.add(boutonAutomatique);
        
        this.add(boutonPause);
       
        this.add(boutonPlus);
        this.add(boutonMoins);
    }
    
}

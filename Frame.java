import javax.swing.JFrame



public class frame extends Windows{
    private static final long serialVersionUID = 1L;
    {

    public frame (string Title){
    setTitle("Ma fenêtre")
    setsize(1200,700);
    setresizable(true)
    setLocalisationrelativeto(null);
    // myWindows.setBounds(100,50,100,200);//
    setDefaultCloseOperationmy(JFrame.EXIT_ON_CLOSE);
    setVisible(true); 

    JTextArea zoneText = new JTextArea (10,40);


    JPanel instructionPanel=new Jpanel();
    JTextArea zoneText = new JTextArea (10,40);
    instructionPanel.add(new JScrollPane(zoneText));

    JPanel memoryPanel =new JPanel();
    JLabel memoire=new JLabel("zone memoire 1",JLabel.RIGHT);
    memoryPanel.add(memoire);
    memoryPanel.add(new JTextField);
    JLabel memoire2=new JLabel("zone memoire 2",JLabel.RIGHT);
    memoryPanel.add(memoire2);
    memoryPanel.add(new JTextField);


    JPanel buttonPanel=new JPanel();
    JButton boutonPas=new(JButton("pas"));
    JButton boutonStop=new(JButton("stop"));
    JButton boutonAutomatique=new(JButton("automatique"));
    JButton boutonPause=new(JButton("Pause"));//activable que si automatique est activéé//
    JButton boutonPlus=new(JButton("+"));//accelere la vitesse d'execution automatique //
    JButton boutonMoins=new(JButton("-"));//diminue la vitesse d'execution de automatique//
        buttonPannel.add(boutonPas);
        buttonPannel.add(boutonStop);
        buttonPannel.add(boutonAutomatique);
        buttonPannel.add(boutonPause);
        buttonPannel.add(boutonPlus);
      buttonPannel.add(boutonMoins);
    
    
      JPanel arenaPanel =new JPanel();
      arenaPanel.setBackGrounds(Color.GRAY);//couleur de l'arene en Gris//
      
      
      
          boutonPas.addActionListener(e->executeCode());
       boutonStop.addActionListener(e->resetRobot(codeTextArea));
       boutonAutomatique.addActionListener(e->executeAutomaticCode());
       boutonPause.addActionListener(e->pauseAutomaticCode());
       boutonPlus.addActionListener(e->increaseSpeed());
       boutonMoins.addActionListener(e->decreaseSpeed());

    
        JPanel menuPanel =new Jpanel();
        JMenuBar menu=new JMenuBar();
        JMenu file =new JMenu("fichier");

        JMenuItem newf=new JMenuItem("niveau1");
        JMenuItem save=new JMenuItem("niveau2");
        JMenuItem quit=new JMenuItem("niveau3");
      

        file.add(newf);
        file.add(save);
        file.add(quit);
        
          GroupLayout layout =new GroupLayout(frame.getContentPane());
       frame.getContentPane().setLayout(Layout);
       frame.getContentPane().add(ScrollPane, BorderLayout.NORTH.LEFT);
       layout.setAutoCreateGaps(true);
       layout.setAutoCreateContainerGaps(true);
       layout.setHorizontalGroup(layout.createSequentialGroup()

        addComponent(buttonPanel);
        addComponent(memoryPanel);
        addComponent(arenaPanel);
        addComponent(menuPanel);
        addComponent(instructionPanel);
        

        );
        layout.setVerticalGroup(layout.createSequentialGroup()
            addComponent(buttonPanel);
            addComponent(memoryPanel);
            addComponent(arenaPanel);
            addComponent(menuPanel),
            addComponent(instructionPanel);
      );
      pack();
        }
    }
}

      private void executeAutomaticCode() {
       
    }

    private void pauseAutomaticCode() {
       
    }

    private void increaseSpeed() {
        
    }

    private void decreaseSpeed() {

    }











































}
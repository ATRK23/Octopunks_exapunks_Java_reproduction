import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.util.ArrayList;


import java.awt.*;
public class zoneJeu extends Canvas {
    private cellule[][] grille=new cellule[7][6];

    private  Dimension dim=new Dimension();
    private int i,j;
    public zoneJeu(){
        addMouseListener(null);
        for(i=0;i<grille.length; i++){
            for(j=0;j<grille[i].length;j++){
                grille[i][j]=new cellule();
            }

        }

    }
   public void calculeEchelle(){
        dim.width=getWidth()/grille.length;
        dim.height=getHeight()/grille[0].length;
   }
   public void paint(Graphics g){
        calculeEchelle();
        g.drawOval(15,15,300,15);
        for(int i=0;i<grille.length;i++){
            for(int j=0;j<grille.length;j++){
                grille[i][j].dessineToi(g,i,j,dim);
            }

        }
   }
   public void mouseClicked(MouseEvent e) {
    System.out.println("mouse clicked");
    afficherPopup(e);
  }
        
  public void mousePressed(MouseEvent e) {
    System.out.println("mouse pressed");
    afficherPopup(e);
  }

  public void mouseReleased(MouseEvent e) {
    System.out.println("mouse released");
    afficherPopup(e);
  }

  private void afficherPopup(MouseEvent e) {
    if (e.isPopupTrigger()) {
      tms.popup.show(texte, e.getX(), e.getY());
    } 
  }
})
    
    
     class cellule{
        boolean clique;
        public void dessineToi(Graphics g,int i,int j,Dimension dim){
            g.setColor(Color.black);
            g.drawRect(i*dim.width,j*dim.height,dim.width,dim.height);
            if (clique)
                g.setColor(Color.red);
                g.fillOval(i*dim.width+4, j*dim.height+4,dim.width-8,dim.height-8);
    
    
        }
    
     public void click(){
            clique=!clique;
            }
        }
    }
    

 /*    private int largeur;
    private int hauteur;
    private Plateforme[] plateformes;

    public ZoneDeJeu(int largeur, int hauteur, Plateforme[] plateformes) {
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.plateformes = plateformes;
        setPreferredSize(new Dimension(largeur, hauteur));

@Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
// Dessine les plateformes
        for (Plateforme plateforme : plateformes) {
            g.setColor(plateforme.getCouleur());
            g.fillRect(plateforme.getX(), plateforme.getY(), plateforme.getLargeur(), plateforme.getHauteur());
        }
    }
    SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Zone de Jeu");
            ZoneDeJeu zoneDeJeu = new ZoneDeJeu(600, 600, plateformes);
            frame.getContentPane().add(zoneDeJeu);
            frame.pack();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

    class Plateforme {
        private int x;
        private int y;
        private int largeur;
        private int hauteur;
        private Color couleur;

    public Plateforme(int x, int y, int largeur, int hauteur) {
        this.x = x;
        this.y = y;
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.couleur = couleur;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getLargeur() {
        return largeur;
    }

    public int getHauteur() {
        return hauteur;
    }

     public Color getCouleur() {
        return couleur;
    }
    

}

    private Arraylist <point> points=new Arraylist();
    
    public zoneJeu(){
      
        setTitle("Zone de Jeu");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel zoneJeu = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                for (Point point : points) {
                    g.setColor(Color.BLUE);
                    g.fillOval(point.x - 10, point.y - 10, 20, 20); // Dessine un cercle autour du point
                }
            }
        };

        zoneJeu.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                points.add(e.getPoint());
                zoneJeu.repaint(); // Redessine la zone de jeu
            }
        });

        getContentPane().add(zoneJeu);
        setVisible(true);
    }

  /*  public static void main(String[] args) {
       // SwingUtilities.invokeLater(() -> new ZoneDeJeu());//
    }*/
    public class MonApp  extends JFrame {
        private JLabel zz;
  
        
        public MonApp() {
          zz=new JLabel(new ImageIcon("Duke.gif") );
          this.add(zz);
          }
        
        


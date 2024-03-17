
import java.net.URL;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.MediaTracker;
import java.awt.Dimension;
import java.awt.Graphics;
import java.io.IOException;
import java.awt.Toolkit;
import java.awt.*;



    
public class image extends JPanel {

  
  private image image;

  public image(String filename) {
    image = Toolkit.getDefaultToolkit().getImage("resources/bg.png");
    try {
      MediaTracker mt = new MediaTracker(this);
      mt.addImage(image, 0);
      mt.waitForAll();
    } catch (Exception e) {
      e.printStackTrace();
    }
    this.setPreferredSize(new Dimension(image.getWidth(this), image
        .getHeight(this)));
  }

  public void paint(Graphics g) {
    g.drawImage(image, 0, 0, null);
  }
}

        
  
     
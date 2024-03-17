
import java.net.URL;
import javax.swing.*;
import javax.swing.event.*;

public class image extends JPanel{

    private image imagerie;
    

    try {
      imagerie= new image(new URL("http://google.fr"));
      imagerie.setEditable(false);
      imagerie.addHyperlinkListener(new HyperlinkListener() {
        public void hyperlinkUpdate(HyperlinkEvent e) {
          if (e.getEventType() == HyperlinkEvent.EventType.ACTIVATED) {
            URL url = e.getURL();
            if (url == null)
              return;
            try {
              imagerie.setPage(e.getURL());
            } catch (Exception ex) {
              ex.printStackTrace();
            }
          }
        }
      });
      public image(){
      this.add(imagerie);
    } catch (Exception e1) {
      e1.printStackTrace();
    }
    JFrame f = new JFrame("ma fenetre");
    f.setSize(500, 300);

    f.getContentPane().add(pannel);
    f.setVisible(true);

  }
}

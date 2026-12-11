import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class util_GUIFrame extends JFrame{

    util_GUIFrame(){
        this.setTitle("User Song Dashboard");

        // JLabel label = new JLabel();
        // label.setText("Welcome user!");
        // label.setFont(new Font("Dinamo"), Font.PLAIN, 30); //set font of text
        //label.setVerticalAlignment(JLabel.CENTER)
        //label.setHorizontalAlignment(JLabel.CENTER)
        //label.setBound(100,10,250,250) //set x,y position within frame as well as dimension

        //'x' button hides this, doesn't stop running application. Fix:
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.setResizable(false); //no longer resize this
        this.setSize(420, 420); //sets x and y dimension of this
        //this.setLayout(null)
        this.setVisible(true); //make this visible
        // this.add(label);

        ImageIcon image = new ImageIcon("logo.png"); //create image logo
        this.setIconImage(image.getImage()); //change icon of this
    }
}
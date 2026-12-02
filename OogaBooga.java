import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

import javax.net.ssl.TrustManager;
import javax.swing.*;
import javax.swing.plaf.TreeUI;

public class OogaBooga extends JPanel implements ActionListener{
    private int xClick = -9999;
	private int yClick = -9999;
    private int counter = 0;
    private int score = 0;
    public String Userthing = "";
    private ArrayList<String> stats;
    private ArrayList<String> athletes;
    
    public OogaBooga() {
        JFrame myFrame = new JFrame();      
        myFrame.setSize (400, 1000);
        myFrame.add (this);
        myFrame.setVisible (true);
        //athletes = athletesArrayList();
        stats = statsArrayList();
        Athlete a = new Athlete(stats);
        System.out.println(a.getName());
        score = (a.getHeight() * a.getKnowlege())/(a.getRank());
      

    }


                
    
	
    
        

    
    
       
        public ArrayList<String> statsArrayList(){
            ArrayList<String> list = new ArrayList<String>();
            list.add(this.askForInput("What is their name"));
            list.add(this.askForInput("What is their height"));
            list.add(this.askForInput("What is their rank"));
            list.add(this.askForInput("What is their knowlege"));
            return list;

            
        }
    

        

        public String askForInput(String q){
            String s = (String)JOptionPane.showInputDialog(
                        new JFrame(),
                        q,
                        "Input Dialog",
                        JOptionPane.PLAIN_MESSAGE
            );
            return s;
    }

}
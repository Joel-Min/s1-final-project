import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

import javax.net.ssl.TrustManager;
import javax.swing.*;
import javax.swing.plaf.TreeUI;
import java.util.Random;

    
public class OogaBooga extends JPanel implements ActionListener{
    private int xClick = -9999;
	private int yClick = -9999;
    private int counter = 0;
    private int score = 0;
    public String Userthing = "";
    private ArrayList<String> stats;
    private ArrayList<Athlete> athletes;
    Random rand = new Random();
    
    public OogaBooga() {
        JFrame myFrame = new JFrame();      
        myFrame.setSize (400, 1000);
        myFrame.add (this);
        myFrame.setVisible (true);
        //athletes = athletesArrayList();
        int z = Integer.parseInt(this.askForInput("Add up to 4 athletes"));
        int p = z;
        athletes = athletesArrayList();
        while (z!= 0){
            stats = statsArrayList();
            Athlete a = new Athlete(stats);
            System.out.println(a.getName());
            score = (a.getHeight() * a.getKnowlege())/(a.getRank());
        
            System.out.println(a.getName()+":"+score+"as;dlfkj"+z);
            athletes.add(a);
            z--;
        }
        System.out.println(athletes);

        
        

        System.out.println(athletes.get(0).getHeight());
        if (p==1){
            System.out.println("the winner is: "+ athletes.get(0).getName());
        }
        if (p==2){
            System.out.println("the winner is: "+ Comparison(athletes.get(0), athletes.get(1)).getName());
        }
        if (p==3){
            Athlete m = Comparison(athletes.get(0), athletes.get(1));
            System.out.println("The winner is: " + Comparison(m, athletes.get(3)).getName());
        }
        if (p==4){
            Athlete m = Comparison(athletes.get(0), athletes.get(1));
            Athlete k = Comparison(athletes.get(2), athletes.get(3));
            System.out.println("The winner is: " + Comparison(m,k).getName());
        }
        
       

    }   

        public Athlete Comparison(Athlete a1, Athlete a2){
            Athlete e = a1;
            Athlete r = a2;
            int a = (e.getHeight() * e.getKnowlege())/(e.getRank());
            int b = (r.getHeight() * r.getKnowlege())/(r.getRank());
            int z = a+b;
            System.out.println(a+"+"+b+"+"+z);
            int s = (rand.nextInt(z)+1);
            System.out.println(s);
            if (a <= s){
                return r;
            }else {
                return e;
            }

            

        }

        
                
    
        public ArrayList<Athlete> athletesArrayList(){
            ArrayList<Athlete> list = new ArrayList<Athlete>();

            return list;


        }
    
        

    
    
       
        public ArrayList<String> statsArrayList(){
            ArrayList<String> list = new ArrayList<String>();
            list.add(this.askForInput("What is their name"));
            list.add(this.askForInput("What is their height"));
            list.add(this.askForInput("What is their rank"));
            list.add(this.askForInput("What is their knowlege"));
            return list;

            
        }
    
        // public void paintComponent(Graphics g){
        //     super.repaint();
        //     g.setColor(Color.white);
        //     g.fillRect(0, 0, windowWidth, windowHeight); // draw a nice white background
        //     g.setColor(Color.black);
        //     g.drawLine(startLine, 0, startLine, windowHeight); // draw a starting line
        //     g.drawLine(startLine + trackLength, 0, startLine + trackLength, windowHeight); // finish
        // }
        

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
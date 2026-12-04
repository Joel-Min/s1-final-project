import java.nio.channels.InterruptedByTimeoutException;
import java.util.ArrayList;

public class Athlete {
    public int height;
    public int rank;
    
    public String name;
    public int knowledge;
    public int score;

    public Athlete (ArrayList<String> st){
        this(st.get(0), Integer.parseInt(st.get(1)), Integer.parseInt(st.get(2)), Integer.parseInt(st.get(3)));
    }

    public Athlete (String name, int height, int rank, int knowledge){
        this.name = name;
        this.height = height;
        this.rank = rank;

        this.knowledge = knowledge;
    }


    public String getName() {
        return(name);
    }

    public int getHeight() {
        return(height);
    }
    public int getRank() {
        return(rank);
    }
    public int getKnowlege() {
        return(knowledge);
    }
    public int score(){
        return(score);
    }
}

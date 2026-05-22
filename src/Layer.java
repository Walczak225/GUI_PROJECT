import java.util.List;

public class Layer {
    int ID;
    int points;
    String name;
    String surname;
    List<String> leaderboard;
    public Layer(int ID, int points, String name, String surname){
        this.ID = ID;
        this.points = points;
        this.name = name;
        this.surname = surname;

    }


    public String getName(){
        return name;
    }
    public String getSurname(){
        return surname;
    }


}

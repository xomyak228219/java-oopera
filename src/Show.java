import java.util.ArrayList;

public class Show {
    private final String title;
    private final int duration;
    private final Director director;
    private final ArrayList<Actor> listOfActors;

    public Show(String title, int duration, Director director) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public int getDuration() {
        return duration;
    }

    public void printDirectorInfo(){
        System.out.println("Режиссёр спектакля: " + "("+title +")"+ director );
    }

    public void printActors(){
        System.out.println("Актеры спектакля: "+"("+title+")");
        for (Actor actor : listOfActors) {
            System.out.println(actor);
        }
    }
    public void addActor(Actor actor){
        if(listOfActors.contains(actor)){
            System.out.println("Этот актёр уже учавствует в спектакле");
        }else {
            listOfActors.add(actor);
            System.out.println("Этот актер добавлен в спекталкь");
        }
    }
    public void replaceActor(Actor newActor, String surname){
        for(Actor actor : listOfActors){
            if(actor.getSurname().equals(surname)){
                listOfActors.remove(actor);
                listOfActors.add(newActor);
                System.out.println("Актёр добавлен");
                return;
            }else {
                System.out.println("Такого актёра не существует");
            }
        }
    }
}

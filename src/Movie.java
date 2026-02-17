import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class Movie extends Material{

    private ArrayList<Person> actors;
    private Person director;

    public Movie(int id, String name, List<Integer> scores, int release_year, Category category, int price, String type, ArrayList<Person> actors, Person director) {
        super(id, name, scores, release_year, category, price, type);

        if (actors == null) {
            this.actors = new ArrayList<>();
        } else {
            this.actors = new ArrayList<>(actors);
        }

        this.director = director;
    }

    @Override
    public void showDetail() {

        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Category: " + getCategory());
        System.out.println("Release Year: " + getRelease_year());
        System.out.println("Price: " + getPrice());
        System.out.println("Average Score: " + getAvgScore());

        if (director != null) {
            System.out.println("Director: " + director.getFirstName() + " " + director.getLastName());
        }

        System.out.println("Actors: ");
        if (actors.isEmpty()) {
            System.out.println("No actors");
        } else {
            for (Person p : actors) {
                System.out.println("- " + p.getFirstName() + " " + p.getLastName());
            }
        }

    }

    public void addActor(Person actor) {

        if (actor == null) return;

        if (!actors.contains(actor)) {
            actors.add(actor);
        }

    }

    public ArrayList<Person> getActors() {
        return actors;
    }


}

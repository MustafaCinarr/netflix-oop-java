import java.util.List;

public class Book extends Material{

    private Person writer;
    private int numberOfpages;

    public Book(int id, String name, List<Integer> scores, int release_year, Category category, int price, String type, Person writer, int numberOfpages) {
        super(id, name, scores, release_year, category, price, type);
        this.writer = writer;
        this.numberOfpages = numberOfpages;
    }

    @Override
    public void showDetail() {
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Category: " + getCategory());
        System.out.println("Release Year: " + getRelease_year());
        System.out.println("Price: " + getPrice());
        System.out.println("Average Score: " + getAvgScore());
        System.out.println("Writer: " + writer.getFirstName() + " " + writer.getLastName());
        System.out.println("Pages: " + numberOfpages);
    }

    public void setWriter(Person newWriter) {
        this.writer = newWriter;
    }

    public Person getWriter() {
        return writer;
    }
}

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public abstract class Material {

    int id;
    String name;
    List<Integer> scores;
    int release_year;
    Category category;
    int price;
    String type;

    public Material(int id, String name, List<Integer> scores, int release_year, Category category, int price, String type) {
        this.id = id;
        this.name = name;
        this.scores = new ArrayList<>();

        if (scores != null) {
            for (Integer score : scores) {
                if (score < 0 || score  > 10) {
                    throw new IllegalArgumentException("Score must be between 0 and 10");
                }

                this.scores.add(score);
            }
        }


        this.release_year = release_year;
        this.price = price;
        this.category = category;
        this.type = type;
    }

    public void addScore(int score) {

        scores.add(score);

    }

    public double getAvgScore() {

        if (scores.isEmpty()) {
            return 0;
        }

        int sum = 0;

        for (int score : scores) {
            sum += score;
        }

        return (double) sum / scores.size();

    }

    public abstract void showDetail();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Integer> getScores() {
        return scores;
    }

    public void setScores(List<Integer> scores) {
        this.scores = scores;
    }

    public int getRelease_year() {
        return release_year;
    }

    public void setRelease_year(int release_year) {
        this.release_year = release_year;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}

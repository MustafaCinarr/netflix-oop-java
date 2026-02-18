import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Netflix {

    private List<User> users;
    private List<Material> materials;
    private User credential;
    private boolean isLogin;


    public Netflix(List<Material> materials, User credential, List<User> users) {

        if (materials == null) {
            this.materials = new ArrayList<Material>();
        } else
        {
            this.materials = new ArrayList<>(materials);
        }

        if (users == null) {
            this.users = new ArrayList<User>();
        } else
        {
            this.users = new ArrayList<>(users);
        }

        this.credential = credential;
        this.isLogin = false;
    }

    public void addUser(User user) {
        if (user == null) return;
        users.add(user);
    }


    public void login(User user) {

        if (user == null) return;

        for (User u : users) {
            if (u.getUserName().equals(user.getUserName())
                    && u.getPassword().equals(user.getPassword())) {

                this.isLogin = true;
                this.credential = u;
                System.out.println("Login successful");
                return;
            }
        }

        System.out.println("Login failed !");
    }

    private boolean checkLogin() {
        if (!isLogin) {
            System.out.println("Please login first");
            return false;
        }

        return true;
    }

    public void addMovie(Movie m1) {

        if (!checkLogin()) return;

        if (m1 == null) return;

        materials.add(m1);
        System.out.println("Movie added successfully.");
    }

    public void addBook(Book b1) {

        if (!checkLogin()) return;

        if (b1 == null) return;

        materials.add(b1);
        System.out.println("Book added successfully");
    }

    public void addMaterial(Material m1) {

        if (!checkLogin()) return;

        if (m1 == null) return;

        materials.add(m1);
        System.out.println("Material added successfully");
    }

    public void showHighestRatedMaterial() {

        if (materials.isEmpty()) {
            System.out.println("No materials found.");
            return;
        }

        Material best = null;
        double maxScore =-1;

        for (Material m : materials) {
            double avg = m.getAvgScore();

            if (avg > maxScore) {
                maxScore = avg;
                best = m;
            }
        }

        if (best != null) {
            System.out.println("Highest Rated material found.");
            best.showDetail();
        }

    }

    public void showLowestRatedMaterial() {

        Movie worstMovie = null;
        double minScore = Double.MAX_VALUE;

        for (Material m : materials) {

            if (m instanceof Movie) {

                double avg = m.getAvgScore();

                if (avg < minScore) {
                    minScore = avg;
                    worstMovie = (Movie)m;
                }
            }
        }

        if (worstMovie != null) {
            System.out.println("Lowest Rated Movie:");
            worstMovie.showDetail();
        } else {
            System.out.println("No movies found");
        }
    }

    public void showMostExpensiveByCategory(int categoryId) {

        Material expensive = null;
        int maxPrice = -1;

        for (Material m : materials) {

            if (m.getCategory() != null &&
                m.getCategory().getId() == categoryId) {

                if (m.getPrice() > maxPrice) {
                    maxPrice = m.getPrice();
                    expensive = m;
                }
            }
        }

        if (expensive != null) {
            System.out.println("Most Expensive in Category:");
            expensive.showDetail();
        } else {
            System.out.println("No material found in this category");
        }
    }

    public void showMoviesByActor(int personId) {

        boolean found = false;

        for (Material m : materials) {

            if (m instanceof Movie) {

                Movie movie = (Movie) m;

                for (Person p : movie.getActors()) {

                    if (p.getId() == personId) {

                        if (p.getId() == personId) {

                            movie.showDetail();
                            System.out.println("------------------");
                            found = true;
                        }
                    }
                }
            }
        }

        if (!found) {
            System.out.println("No movies found for this actor");
        }
    }

    //1) Stream Api / Kullanıcıdan alınan fiyattan daha ucuz kitapları listele.

    public void showBooksCheaperThanUserInput() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Maksimum fiyat gir (bu fiyattan daha ucuz kitaplar listelenecek):");
        int maxPrice = sc.nextInt();

        this.materials.stream()
                .filter(m -> m instanceof Book)
                .map(m -> (Book) m)
                .filter(b -> b.getPrice() < maxPrice)
                .sorted(java.util.Comparator.comparingInt(Book::getPrice))
                .forEach(Book::showDetail );
    }

    //2) Stream Api / Kullanıcıdan alınan minimum kitap sayısında göre
    // en az o kadar kitabı olan yazırları listele.

    public void showAuthorsWithAtLeastNBooks() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Minimum kitap sayısı gir: ");
        int minCount = sc.nextInt();

        //1) Yazar göre kitap say

        Map<Person, Long> authorCounts = this.materials.stream()
                .filter(m -> m instanceof Book)
                .map(m-> (Book) m)
                .collect(Collectors.groupingBy(Book::getWriter,Collectors.counting()));

        //2) Eşiğe göre filtrele + çok yazandan aza sırala
        List<Map.Entry<Person, Long>> result = authorCounts.entrySet().stream()
                .filter(e-> e.getValue() >= minCount)
                .sorted((a,b)-> Long.compare(b.getValue(), a.getValue()))
                .toList();

        if (result.isEmpty()) {
            System.out.println("En az " + minCount + " kitabı olan yazar bulunamadı.");
            return;
        }

        System.out.println("En az " + minCount + " kitabı olan yazarlar:");
        for (Map.Entry<Person, Long> e : result) {
            Person writer = e.getKey();
            long count = e.getValue();

            System.out.println(writer.getFirstName() + " " + writer.getLastName() + " -> " + count + " kitap");
        }
    }

}

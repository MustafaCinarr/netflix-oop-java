import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // 1) Birden çok Person nesnesi oluştur

        Person robertDeNiro = new Person(1,"Robert", "De Niro", 80);
        Person leonardo     = new Person(2,"Leonardo","Dicaprio",49);
        Person nolan        = new Person(3, "Christopher", "Nolan", 53);
        Person orwell       = new Person(4, "George", "Orwell", 46);
        Person scorsese     = new Person(5,"Martin","Scorsese",81);
        Person ellenPage    = new Person(6,"Elliot","Page",36);

        // 2) Birden çok Category nesnesi oluştur

        Category drama = new Category(1,"DR","Drama");
        Category scifi = new Category(2, "SF", "Science Fiction");
        Category novel = new Category(3, "NOV", "Roman");

        // 3) Movie nesneleri oluştur + score ekle

        ArrayList<Person> taxiActors = new ArrayList<>();
        taxiActors.add(robertDeNiro);

        Movie taxiDriver = new Movie(
                1,
                "Taxi Driver",
                new ArrayList<>(Arrays.asList(9,10,8)),
                1976,
                drama,
                80,
                "Movie",
                taxiActors,
                scorsese
        );
        taxiDriver.addScore(9);

        ArrayList<Person> inceptionActors = new ArrayList<>();
        inceptionActors.add(leonardo);
        inceptionActors.add(ellenPage);


        Movie inception = new Movie(2,
                "Inception",
                new ArrayList<>(Arrays.asList(10, 9, 9)),
                2010,
                scifi,
                120,
                "Movie",
                inceptionActors,
                nolan
        );

        // Birden çok Book nesnesi oluştur ve score ekle


        Book animalFarm = new Book(
                201,
                "Animal Farm",
                new ArrayList<>(Arrays.asList(8,9,9)),
                1945,
                novel,
                60,
                "book",
                orwell,
                152
        );
        animalFarm.addScore(10);

        Book nineteenEightyFour = new Book(
                202,
                "1984",
                new ArrayList<>(Arrays.asList(9,9,10)),
                1949,
                novel,
                110,
                "book",
                orwell,
                328
        );
        nineteenEightyFour.addScore(9);

        //5) Bir User nesnesi tanımla

        User u1 = new User(1,"Test","User",22,"testUser","123456");

        User u2 = new User(2,"Mustafa","Cinar",25,"musti","0000");

        List<Material> materials = new ArrayList<>();
        List<User> users = new ArrayList<>();
        users.add(u1);
        users.add(u2);

        Netflix netflix = new Netflix(materials,null,users);

        netflix.login(new User(999,"X","Y",0,"testUser","123456"));

        netflix.addMovie(taxiDriver);
        netflix.addMovie(inception);

        netflix.addBook(animalFarm);
        netflix.addBook(nineteenEightyFour);

        System.out.println("N1: Higjest Rated Material");
        netflix.showHighestRatedMaterial();

        System.out.println("N2: Lowest Rated Movie");
        netflix.showLowestRatedMaterial();

        System.out.println("N3: Most Expensive in Category");
        netflix.showMostExpensiveByCategory(3);

        System.out.println("N4: Movies By Actor (Leonardo id=2");
        netflix.showMoviesByActor(2);

        System.out.println("N5: Cheaper Books Than Price");
        netflix.showBooksCheaperThanUserInput();

        System.out.println("N6 : Authors With Minimum Book Count");
        netflix.showAuthorsWithAtLeastNBooks();
    }
}
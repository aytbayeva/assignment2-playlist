public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    public static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }
    public static void main(String[] args) {
        Artist a = new Artist("Justin", "pop", 2018);
        check("Artist name", a.getName().equals("Justin"));

        Song s = new Song("Hello", a, 185);
        check("Duration", s.duration().equals("3:05"));

        check("Active in 2020", a.isActiveIn(2020));




        check("Year minimum", new Artist("A", "pop", 1900).getDebutYear() == 1900);

        check("Seconds maximum", new Song("A", a, 3600).getSeconds() == 3600);

        check("Capacity maximum", new Playlist("Mix", 100).getCapacity() == 100);



        check("Unknown artist", new Artist(null, null, 0).getName().equals("Unknown artist"));

        check("Invalid seconds", new Song("A", a, -1).getSeconds() == 0);

        check("Invalid index", new Playlist("Mix", 3).get(-1) == null);


        Playlist p = new Playlist("Mix", 3);
        p.add(s);

        Song[] copy = p.getSongs();
        copy[0] = null;

        check("Array copy", p.get(0) == s);


        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}

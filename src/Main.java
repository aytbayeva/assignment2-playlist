public class Main {
    public static void main(String[] args) {
        Artist a = new Artist("Kairat Nurtas","pop",2008);
        Artist b = new Artist("Toregali Toreali","jazz",2006);

        Song s1= new Song("Almatynyn tundery",a,185);
        Song s2= new Song("Tolkynym",b,200);
        Song s3= new Song("Altynay",a,170);
        Song s4= new Song("Aruym",b,167);

        Playlist p1 = new Playlist("Kazakh mix", 5);
        Playlist p2 = new Playlist("Evening mix", 5);

        p1.add(s3);
        p2.add(s3);
        System.out.println("Initial plays: " + s1.getPlays());

        p1.playAll();
        p2.playAll();
        p1.playAll();
        s3.like();
        s3.like();
        System.out.println("Shared song plays: " + s3.getPlays());
        System.out.println("Shared song likes: " + s3.getLikes());


        p1.add(s1);
        p1.add(s2);
        p2.add(s4);


        p1.printReport();
        p2.printReport();
        p1.moveUp(1);
        p1.remove(0);
        System.out.println("Shared song plays in p1: " + p1.get(0).getPlays());
        System.out.println("Shared song plays in p2: " + p2.get(0).getPlays());
        p1.printReport();

        System.out.println("Shared song total plays: " + s3.getPlays());
        System.out.println(p1.mostPlayed());

        Song[] copy = p1.getSongs();
        copy[0] = null;

        System.out.println("Original playlist after changing copy: " + p1.get(0));

        Artist invalidArtist = new Artist(null, null, -1);
        Song invalidSong = new Song(null, null, -5);

        System.out.println(invalidArtist);
        System.out.println(invalidSong);
    }
}
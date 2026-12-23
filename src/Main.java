public class Main {
    public static void main(String[] args) {
        Artist magzhan = new Artist("Magzhan Zhumabayev", "poetry", 1912);
        Artist mukagali = new Artist("Mukagali Makatayev", "poetry", 1964);

        Song qaraSoz = new Song("Мен жастарға сенемін", magzhan, 185);
        Song kozimninKarasy = new Song("Үш бақытым", mukagali, 210);
        Song akqularUyqtaganda = new Song("Аққулар ұйықтағанда", mukagali, 240);
        Song namePoem = new Song("Nurasyl's selection", mukagali, 195);
        Song invalidArtist = new Song("Unknown author example", null, 0);
        Song invalidSong = new Song("  ", null, -4);

        System.out.println("Invalid data examples: " + invalidArtist);
        System.out.println("Invalid data examples: " + invalidSong);

        Playlist favorites = new Playlist("Kazakh Poetry Favorites", 6);
        Playlist readingList = new Playlist("For Reading", 4);
        favorites.add(qaraSoz);
        favorites.add(kozimninKarasy);
        favorites.add(akqularUyqtaganda);
        favorites.add(namePoem);
        readingList.add(akqularUyqtaganda);
        readingList.add(qaraSoz);

        favorites.playAll();
        favorites.playAll();
        readingList.playAll();
        qaraSoz.like();
        qaraSoz.like();
        akqularUyqtaganda.like();

        favorites.moveUp(3);
        favorites.remove(1);
        System.out.println("Most played: " + favorites.mostPlayed());
        favorites.printReport();
        readingList.printReport();
        System.out.println("Shared poem plays in both playlists: " + qaraSoz.getPlays() + " and " + readingList.get(1).getPlays());

        Song[] copy = favorites.getSongs();
        copy[0] = null;
        System.out.println("getSongs() is a copy: " + (favorites.get(0) != null));
    }
}

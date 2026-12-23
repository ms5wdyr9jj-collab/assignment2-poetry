public class LabTests {
    private static int passed;
    private static int failed;

    private static void check(String name, boolean ok) {
        if (ok) passed++;
        else failed++;
        System.out.println((ok ? "PASS " : "FAIL ") + name);
    }

    public static void main(String[] args) {
        Artist abai = new Artist("Abai", "poetry", 1904);
        check("artist fields", abai.getName().equals("Abai") && abai.getGenre().equals("poetry"));
        check("active year", abai.isActiveIn(2020));
        check("not active before debut", !abai.isActiveIn(1900));
        check("invalid artist values", new Artist(" ", null, 1899).toString().equals("Unknown artist (other)"));

        Song poem = new Song("Poem", abai, 185);
        check("duration format", poem.duration().equals("3:05"));
        check("like needs a play", !poem.like());
        poem.play();
        check("like after play", poem.like() && poem.getLikes() == 1);
        check("like rate", poem.likeRate() == 1.0);
        check("invalid song values", new Song(" ", null, 0).duration().equals("-:--"));

        Playlist list = new Playlist("List", 2);
        Song second = new Song("Second", abai, 60);
        check("add song", list.add(poem));
        check("same object duplicate rejected", !list.add(poem));
        check("add second song", list.add(second));
        check("full playlist rejected", !list.add(new Song("Third", abai, 60)));
        check("invalid index returns null", list.get(-1) == null && list.remove(2) == null);
        check("move up", list.moveUp(1) && list.get(0) == second);
        check("remove shifts entries", list.remove(0) == second && list.get(0) == poem && list.getCount() == 1);
        Song[] copy = list.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", list.get(0) == poem);
        check("capacity lower bound", new Playlist("Small", 0).getCapacity() == 1);
        check("capacity upper bound", new Playlist("Large", 101).getCapacity() == 100);

        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        ArrayList<Artist> artists = new ArrayList<>();
        DBConnector db = new DBConnector();
        String url = "jdbc:sqlite:/Users/emilmarinovic/IdeaProjects/DatabaserJDBC/spotify_sample.db";

        db.connect(url);
        /*int count = 1;
        for (String s : db.selectArtistAlbums("Burna Boy")) {
            System.out.println(count + ". " + s);
            count++;
        }*/


        /*db.insertInto("Britney Spears", "USA");
        db.insertInto("BUNT.", "Tyskland");
        db.insertInto("Taylor Swift", "USA");
        db.insertInto("Billie Eilish", "USA");
        db.insertInto("Rihanna", "Barbados");
        db.insertInto("Beach House", "USA");
        db.insertInto("Alok", "Brasilien");
        db.insertInto("Ed Sheeran", "Storbritannien");*/ // Tilføjede lande til artister

        for (String s : db.artistsData()) {
            String[] data = s.split(",");
            artists.add(new Artist(data[0], data[1]));
        }
        int count = 1;
        for (Artist a : artists) {
            System.out.println(count + ". " + a.getName() + " - " + a.getCountry());
            count++;
        }

    }
}

import java.sql.*;
import java.util.ArrayList;

public class DBConnector {
    Connection conn;
    public void connect(String url) {
        try {
            conn = DriverManager.getConnection(url);
            System.out.println("Connection succesfull");
        } catch (SQLException e) {
            System.out.println("Not possible to connect to database");
        }
    }

    public ArrayList<String> selectArtist() {
        ArrayList<String> data = new ArrayList<>();
        String sql = "SELECT a.name FROM artists a LIMIT 10";
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                data.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }

        return data;
    }

    public ArrayList<String> selectArtistAlbums(String artist) {
        ArrayList<String> data = new ArrayList<>();
        String sql = "SELECT a.title AS album_title FROM albums a " +
                "JOIN artists ar ON a.artist_id = ar.artist_id " +
                "WHERE ar.name = '" + artist + "'";
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                data.add(rs.getString("album_title"));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }

        return data;
    }

    public ArrayList<String> artistsData() {
        ArrayList<String> data = new ArrayList<>();
        String sql = "SELECT a.name, a.country FROM artists a;";
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                data.add(rs.getString("name") + "," + rs.getString("country"));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }

        return data;
    }



    public void insertInto(String artist, String country) {
        String sql = "UPDATE artists " +
                "SET country = '" + country + "' " +
                "WHERE name = '" + artist + "'";
        try {
            Statement stmt = conn.createStatement();
            int rs = stmt.executeUpdate(sql);
        } catch (SQLException e) {
            System.out.println(e);
        }
    }





}

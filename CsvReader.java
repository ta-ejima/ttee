import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/*
History
 2026-06-23
*/

class Song {
    String title;
    String releaseDate;
    String intro;

    public Song(String title, String releaseDate, String intro) {
        this.title = title;
        this.releaseDate = releaseDate;
        this.intro = intro;
    }

    @Override
    public String toString() {
        return title + " / " + releaseDate + " / " + intro;
    }
}

public class CsvReader {
    private static final String G_FILE_PATH =
         "songs.csv";

    public static void main(String[] args) {
        String filePath = G_FILE_PATH;
        ArrayList<Song> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {

                // ヘッダーをスキップ
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                String[] values = line.split(",", -1); // 空欄も保持

                if (values.length >= 3) {
                    Song song = new Song(
                            values[0],
                            values[1],
                            values[2]
                    );
                    list.add(song);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        // 確認出力
        for (Song s : list) {
            System.out.println(s);
        }
    }

}

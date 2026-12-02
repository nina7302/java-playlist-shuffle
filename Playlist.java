import java.util.Random;

public class Playlist {
    public static void main(String[] args) {
        String[] songs = {
            "Song One",
            "Song Two",
            "Song Three",
            "Song Four",
            "Song Five"
        };

        Random random = new Random();

        for (int i = songs.length - 1; i > 0; i--) {
            int randomIndex = random.nextInt(i + 1);

            String temp = songs[i];
            songs[i] = songs[randomIndex];
            songs[randomIndex] = temp;
        }

        System.out.println("Playlist has been shuffled");

        for (int i = 0; i < songs.length; i++) {
            System.out.println((i + 1) + ". " + songs[i]);
        }
    }
}

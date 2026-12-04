import java.util.ArrayList;

/**
 * MusicOrganizer — дуунуудын жагсаалт.
 * Дуунуудыг ArrayList-д хадгална; дугаар (index) 0-ээс эхэлнэ.
 */
public class MusicOrganizer {
    private ArrayList<Song> songs;

    /** Хоосон жагсаалт. */
    public MusicOrganizer() {
        songs = new ArrayList<>();
    }

    /** Жагсаалтын төгсгөлд дуу нэмнэ. */
    public void addSong(Song song) {
        songs.add(song);
    }

    /** Дууны тоо. */
    public int getNumberOfSongs() {
        return songs.size();
    }

    /**
     * index дугаартай дуу.
     * TODO: index буруу (0-ээс бага, эсвэл дууны тоотой тэнцүү ба их) бол null буцаа.
     */
    public Song getSong(int index) {
        if (index >= 0 && index < songs.size()) {
            return songs.get(index);
        }
        return null;
    }

    /** Бүх дууг дугаартай нь хэвлэнэ. */
    public void listAllSongs() {
        int number = 1;
        for (Song song : songs) {
            System.out.println(number + ". " + song.getDetails());
            number = number + 1;
        }
    }

    /**
     * Бүх дууны нийт секунд.
     * TODO: давталтаар дуу бүрийн секундийг нэм.
     */
    public int getTotalSeconds() {
        int total = 0;
        for (int i = 0; i < songs.size(); i++) {
            total = total + (getSong(i).getSeconds());
        }
        return total;
    }

    /**
     * artist-ийн дууны тоо.
     * TODO: давталтаар тоол; текстийг equals-ээр харьцуул.
     */
    public int countByArtist(String artist) {
        int count = 0;
        for (int i = 0; i < songs.size(); i++) {
            if (getSong(i).getArtist().equals(artist)){
               count++; 
            }
        }
        return count;
    }
}

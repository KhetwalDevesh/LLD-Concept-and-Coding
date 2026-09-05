package DesignPatterns.Behavioral.iterator;

public class Main {
    public static void main(String[] args){
        Playlist playlist = new Playlist("My Favourites");
        playlist.addSong(new Song("Blinding Lights", "The Weeknd", 200));
        playlist.addSong(new Song("Shape of you", "Ed Sheeran", 234));
        playlist.addSong(new Song("Starboy", "The Weeknd", 230));
        playlist.addSong(new Song("Perfect", "Ed Sheeran", 263));
        playlist.addSong(new Song("Save Your Tears", "The Weeknd", 215));
        playlist.addSong(new Song("Bad Habits", "Ed Sheeran", 231));

        Iterator<Song> forward = playlist.createIterator();
        while(forward.hasNext()){
            System.out.println(" Playing: " + forward.next());
        }
    }
}

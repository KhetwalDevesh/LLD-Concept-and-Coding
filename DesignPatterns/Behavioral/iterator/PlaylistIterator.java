package DesignPatterns.Behavioral.iterator;
import java.util.List;
import java.util.NoSuchElementException;

    // Concrete Iterator
    class PlaylistIterator implements Iterator<Song>{
        private List<Song> songs;
        private int index = 0;

        public PlaylistIterator(List<Song>songs){
            this.songs = songs;
        }

        @Override
        public boolean hasNext(){
            return index < songs.size();
        }

        @Override
        public Song next(){
            if(!hasNext()){
                throw new NoSuchElementException("No more songs");
            }
            return songs.get(index++);
        }
    }

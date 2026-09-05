package DesignPatterns.Behavioral.iterator;

import java.util.ArrayList;
import java.util.List;

// Concrete Collection
    class Playlist implements IterableCollection<Song> {
        private List<Song> songs = new ArrayList<>();
        private String name;

        public Playlist(String name){
            this.name = name;
        }

        public void addSong(Song song){
            songs.add(song);
        }

        public void removeSong(Song song){
            songs.remove(song);
        }

        public int size(){
            return songs.size();
        }

        public String getName(){
            return name;
        }

        // returns forward iterator
        @Override
        public Iterator<Song> createIterator(){
            return new PlaylistIterator(songs);
        }
    }

package DesignPatterns.Behavioral.iterator;

// Collection Interface
    interface IterableCollection<T> {
        Iterator<T> createIterator();
    }

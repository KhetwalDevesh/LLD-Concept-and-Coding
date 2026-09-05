package DesignPatterns.Behavioral.mediator;

public class Main {
    public static void main(String[] args){
        ChatMediator chatRoom = new ChatRoom();

        User alice = new User("Alice", chatRoom);
        User bob = new User("Bob", chatRoom);
        User charlie = new User("Charlie", chatRoom);

        chatRoom.addUser(alice);
        chatRoom.addUser(bob);
        chatRoom.addUser(charlie);

        alice.send("Hello everyone!");
        System.out.println();
        bob.send("Hey Alice!");
    }
}

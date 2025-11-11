package com.behavioral.mediator_memento;

import java.util.List;

public class BehavioralDemo {
    public static void run() {
        System.out.println("\n=== Behavioral Design Patterns Demo ===");

        ChatServer server = new ChatServer();
        User alice = new User("Alice", server);
        User bob = new User("Bob", server);
        User charlie = new User("Charlie", server);

        alice.sendMessage(List.of(bob, charlie), "Hi everyone!");
        bob.sendMessage(List.of(alice), "Hello Alice!");
        charlie.sendMessage(List.of(alice, bob), "Hey folks!");

        alice.undoLastMessage();
        bob.blockUser(alice);

        alice.sendMessage(List.of(bob), "You can’t see this!");
        alice.sendMessage(List.of(charlie), "But Charlie can see this!");

        System.out.println("\n--- Iterating Alice's Messages with Bob ---");
        for (var it = alice.iterator(bob); it.hasNext(); ) {
            System.out.println(it.next());
        }
    }
}

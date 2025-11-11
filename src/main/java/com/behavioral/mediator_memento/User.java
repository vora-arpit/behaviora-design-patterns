package com.behavioral.mediator_memento;

import java.util.List;

public class User implements IterableByUser {
    private final String name;
    private final ChatServer server;
    private final ChatHistory history = new ChatHistory();
    private MessageMemento lastMessageSnapshot;

    public User(String name, ChatServer server) {
        this.name = name;
        this.server = server;
        server.registerUser(this);
    }

    public String getName() { return name; }
    public ChatHistory getHistory() { return history; }

    public void sendMessage(List<User> recipients, String content) {
        lastMessageSnapshot = new MessageMemento(content, java.time.LocalDateTime.now());
        server.sendMessage(this, recipients, content);
    }

    public void receiveMessage(Message msg) {
        history.addMessage(msg);
        System.out.println(name + " received: " + msg);
    }

    public void undoLastMessage() {
        if (lastMessageSnapshot != null) {
            System.out.println(name + " undone last message: \"" + lastMessageSnapshot.getContent() + "\"");
            lastMessageSnapshot = null;
        } else {
            System.out.println(name + " has no message to undo.");
        }
    }

    public void blockUser(User user) {
        server.blockUser(this, user);
        System.out.println(name + " blocked " + user.getName());
    }

    @Override
    public java.util.Iterator<Message> iterator(User userToSearchWith) {
        return history.iterator(userToSearchWith);
    }
}

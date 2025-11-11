package com.behavioral.mediator_memento;

import java.util.*;

public class ChatServer {
    private final Map<String, User> users = new HashMap<>();
    private final Map<User, Set<User>> blockedUsers = new HashMap<>();

    public void registerUser(User user) {
        users.put(user.getName(), user);
        blockedUsers.put(user, new HashSet<>());
    }

    public void unregisterUser(User user) {
        users.remove(user.getName());
        blockedUsers.remove(user);
    }

    public void blockUser(User blocker, User blocked) {
        blockedUsers.get(blocker).add(blocked);
    }

    public void sendMessage(User sender, List<User> recipients, String content) {
        Message msg = new Message(sender, recipients, content);
        sender.getHistory().addMessage(msg);

        for (User recipient : recipients) {
            if (!blockedUsers.get(recipient).contains(sender)) {
                recipient.receiveMessage(msg);
            }
        }
    }
}

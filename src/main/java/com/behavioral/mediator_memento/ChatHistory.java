package com.behavioral.mediator_memento;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ChatHistory implements IterableByUser {
    private final List<Message> messages = new ArrayList<>();

    public void addMessage(Message msg) {
        messages.add(msg);
    }

    public Message getLastMessageBy(User sender) {
        for (int i = messages.size() - 1; i >= 0; i--) {
            if (messages.get(i).getSender().equals(sender)) {
                return messages.get(i);
            }
        }
        return null;
    }

    @Override
    public Iterator<Message> iterator(User user) {
        return new SearchMessagesByUser(messages, user);
    }

    public List<Message> getMessages() {
        return messages;
    }
}

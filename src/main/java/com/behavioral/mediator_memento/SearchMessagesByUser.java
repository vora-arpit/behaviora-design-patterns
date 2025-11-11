package com.behavioral.mediator_memento;

import java.util.Iterator;
import java.util.List;

public class SearchMessagesByUser implements Iterator<Message> {
    private final List<Message> messages;
    private final User userToSearch;
    private int index = 0;

    public SearchMessagesByUser(List<Message> messages, User userToSearch) {
        this.messages = messages;
        this.userToSearch = userToSearch;
    }

    @Override
    public boolean hasNext() {
        while (index < messages.size()) {
            Message msg = messages.get(index);
            if (msg.getSender().equals(userToSearch) || msg.getRecipients().contains(userToSearch)) {
                return true;
            }
            index++;
        }
        return false;
    }

    @Override
    public Message next() {
        return messages.get(index++);
    }
}

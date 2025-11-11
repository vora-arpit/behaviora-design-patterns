package com.behavioral;

import com.behavioral.mediator_memento.*;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class ChatAppTest {

    @Test
    void testSendAndUndo() {
        ChatServer server = new ChatServer();
        User a = new User("A", server);
        User b = new User("B", server);

        a.sendMessage(List.of(b), "Hello B!");
        assertFalse(a.getHistory().getMessages().isEmpty());
        a.undoLastMessage();
    }

    @Test
    void testBlocking() {
        ChatServer server = new ChatServer();
        User a = new User("A", server);
        User b = new User("B", server);
        b.blockUser(a);
        a.sendMessage(List.of(b), "Blocked message");
        assertTrue(b.getHistory().getMessages().isEmpty());
    }
}

package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class apptest {
    @Test
    void addsTwoNumbers() {
        assertEquals(5, app.add(2, 3));
    }
}
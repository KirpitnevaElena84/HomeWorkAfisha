package com.smart.home;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MovieManagerTest {

    @Test
    void addAndFindAll() {
        MovieManager manager = new MovieManager();
        manager.add(new Movie("Бладшот"));
        manager.add(new Movie("Вперед"));

        Movie[] all = manager.findAll();
        assertEquals(2, all.length);
        assertEquals("Бладшот", all[0].getTitle());
        assertEquals("Вперед", all[1].getTitle());
    }

    @Test
    void findLast_defaultLimit_5() {
        MovieManager manager = new MovieManager(); // лимит 5
        for (int i = 1; i <= 7; i++) {
            manager.add(new Movie("Фильм " + i));
        }

        Movie[] last = manager.findLast();
        assertEquals(5, last.length);
        assertEquals("Фильм 7", last[0].getTitle());
        assertEquals("Фильм 3", last[4].getTitle());
    }

    @Test
    void findLast_customLimit_3() {
        MovieManager manager = new MovieManager(3);
        for (int i = 1; i <= 5; i++) {
            manager.add(new Movie("Фильм " + i));
        }

        Movie[] last = manager.findLast();
        assertEquals(3, last.length);
        assertEquals("Фильм 5", last[0].getTitle());
        assertEquals("Фильм 3", last[2].getTitle());
    }

    @Test
    void findLast_lessThanLimit() {
        MovieManager manager = new MovieManager(10);
        manager.add(new Movie("Отель \"Белград\""));
        manager.add(new Movie("Джентельмены"));

        Movie[] last = manager.findLast();
        assertEquals(2, last.length);
        assertEquals("Джентельмены", last[0].getTitle());
        assertEquals("Отель \"Белград\"", last[1].getTitle());
    }

    @Test
    void constructorThrowsOnInvalidLimit() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            new MovieManager(0);
        });
        assertTrue(e.getMessage().contains("limit"));
    }
}

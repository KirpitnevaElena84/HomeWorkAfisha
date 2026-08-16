package com.smart.home;

public class MovieManager {
    private final Movie[] movies = new Movie[100]; // простой массив, лимит по количеству хранимых
    private int count = 0;                        // сколько фильмов реально добавлено
    private final int limit;                      // сколько последних возвращать

    // Конструктор по умолчанию: лимит = 5
    public MovieManager() {
        this(5);
    }

    // Конструктор с заданным лимитом
    public MovieManager(int limit) {
        if (limit <= 0) {
            throw new IllegalArgumentException("limit must be > 0");
        }
        this.limit = limit;
    }

    public void add(Movie movie) {
        if (count >= movies.length) {
            // опционально: расширить массив. Для учебной задачи можно просто не добавлять или выбросить ошибку.
            // Здесь просто игнорируем добавление, если массив заполнен.
            return;
        }
        movies[count] = movie;
        count++;
    }

    public Movie[] findAll() {
        Movie[] result = new Movie[count];
        System.arraycopy(movies, 0, result, 0, count);
        return result;
    }

    public Movie[] findLast() {
        int resultLength;
        if (count < limit) {
            resultLength = count;
        } else {
            resultLength = limit;
        }

        Movie[] result = new Movie[resultLength];
        for (int i = 0; i < resultLength; i++) {
            result[i] = movies[count - 1 - i];
        }
        return result;
    }
}

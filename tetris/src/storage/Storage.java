package storage;

import java.io.IOException;

// T задаёт тип данных, которые хранилище читает и записывает.
public interface Storage<T> {
    T load() throws IOException;

    void save(T value) throws IOException;
}

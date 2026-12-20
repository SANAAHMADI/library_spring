
package com.sana.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicLong;

public class LibraryIdGenerator {

    private final AtomicLong counter;
    private final Path sequenceFile;

    public LibraryIdGenerator(long initialValue) {
        validateInitialValue(initialValue);
        this.counter = new AtomicLong(initialValue);
        this.sequenceFile = null;
    }

    public LibraryIdGenerator(long initialValue, Path sequenceFile) {
        validateInitialValue(initialValue);

        this.sequenceFile = sequenceFile;

        long nextId = loadNextId(initialValue);
        this.counter = new AtomicLong(nextId);

        saveNextId(nextId);
    }

    public synchronized long nextId() {
        long id = counter.getAndIncrement();

        if (sequenceFile != null) {
            saveNextId(counter.get());
        }

        return id;
    }

    private long loadNextId(long initialValue) {
        try {
            if (Files.exists(sequenceFile)) {
                String value = Files.readString(sequenceFile).trim();

                if (!value.isEmpty()) {
                    return Math.max(initialValue, Long.parseLong(value));
                }
            }

            return initialValue;

        } catch (IOException | NumberFormatException e) {
            throw new IllegalStateException(
                    "Could not load ID sequence.", e
            );
        }
    }

    private void saveNextId(long nextId) {
        try {
            Path parent = sequenceFile.getParent();

            if (parent != null) {
                Files.createDirectories(parent);
            }

            Files.writeString(sequenceFile, String.valueOf(nextId));

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Could not save ID sequence.", e
            );
        }
    }

    private void validateInitialValue(long initialValue) {
        if (initialValue < 1) {
            throw new IllegalArgumentException(
                    "Initial ID must be greater than or equal to 1."
            );
        }
    }
}

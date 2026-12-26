package net.knarcraft.stargate.utility;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

/** One legacy world file. Accessed on the server thread. */
final class PortalDatabase {
    enum Result { LOADED, CHANGED, SKIPPED }

    interface Loader {
        Result load(String[] fields, int line);
    }

    interface Writer {
        void write(BufferedWriter output) throws IOException;
    }

    private final Path path;
    private final List<String> retained = new ArrayList<>();
    private boolean writable;

    PortalDatabase(Path path) {
        this.path = path;
    }

    boolean load(Loader loader) throws IOException {
        writable = false;
        retained.clear();
        boolean changed = false;
        int number = 0;
        try (var reader = Files.newBufferedReader(path)) {
            String raw;
            while ((raw = reader.readLine()) != null) {
                number++;
                String line = raw.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    retained.add(raw);
                    continue;
                }
                String[] fields = line.split(":", -1);
                Result result;
                try {
                    result = loader.load(fields, number);
                } catch (RuntimeException failure) {
                    throw new IOException("Cannot load line " + number, failure);
                }
                if (result == Result.SKIPPED) {
                    retained.add(raw);
                }
                changed |= result == Result.CHANGED;
            }
        }
        writable = true;
        return changed;
    }

    void save(Writer writer) throws IOException {
        if (!writable && !Files.notExists(path)) {
            throw new IOException("Refusing to overwrite a database that did not load completely");
        }
        Path temp = Files.createTempFile(path.getParent(), "stargate-", ".tmp");
        try {
            try (BufferedWriter output = Files.newBufferedWriter(temp)) {
                writer.write(output);
                for (String line : retained) {
                    output.write(line);
                    output.newLine();
                }
            }
            if (Files.exists(path)) {
                Path backup = path.resolveSibling(path.getFileName() + ".pre-revived");
                if (Files.notExists(backup)) {
                    Files.copy(path, backup);
                }
            }
            Files.move(temp, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            writable = true;
        } finally {
            Files.deleteIfExists(temp);
        }
    }
}

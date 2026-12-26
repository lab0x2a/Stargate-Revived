package net.knarcraft.stargate.utility;

import net.knarcraft.stargate.portal.PortalHandler;
import net.knarcraft.stargate.portal.property.PortalOption;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PortalDatabaseTest {
    private static final String GATE = "H\u00f4tel:-3,68,7::0:0:90.0:-4,70,6:nethergate.gate:Home:Main:"
            + "abcdef12-3456-7890-abcd-1234567890ab:true:true:true:world:false:false:true:false:false:false:true:false";
    private static final String CUSTOM = "Home:1,64,3:2,64,3:0:0:0.0:0,66,3:custom.gate::Main:Alex";

    @TempDir Path folder;

    @Test
    void legacyFieldsAndSkippedDesignSurviveTwoSaves() throws IOException {
        Path path = folder.resolve("world.db");
        Files.write(path, List.of(GATE, CUSTOM));
        byte[] before = Files.readAllBytes(path);
        PortalDatabase db = new PortalDatabase(path);
        assertFalse(db.load((fields, number) -> {
            if (number == 2) {
                assertEquals("Alex", fields[10]);
                assertFalse(PortalHandler.getPortalOptions(fields).get(PortalOption.PRIVATE));
                return PortalDatabase.Result.SKIPPED;
            }
            assertEquals("H\u00f4tel", fields[0]);
            assertEquals("-3,68,7", fields[1]);
            assertEquals("", fields[2]);
            assertEquals("Home", fields[8]);
            assertEquals("Main", fields[9]);
            assertEquals("abcdef12-3456-7890-abcd-1234567890ab", fields[10]);
            var options = PortalHandler.getPortalOptions(fields);
            assertTrue(options.get(PortalOption.PRIVATE));
            assertTrue(options.get(PortalOption.ALWAYS_ON));
            assertTrue(options.get(PortalOption.SILENT));
            assertFalse(options.get(PortalOption.FREE));
            return PortalDatabase.Result.LOADED;
        }));
        db.save(out -> { out.write(GATE); out.newLine(); });
        assertEquals(List.of(GATE, CUSTOM), Files.readAllLines(path));
        db.save(out -> {});
        assertEquals(List.of(CUSTOM), Files.readAllLines(path));
        assertArrayEquals(before, Files.readAllBytes(folder.resolve("world.db.pre-revived")));
    }

    @Test
    void partialLoadCannotOverwriteOriginal() throws IOException {
        Path path = folder.resolve("world.db");
        Files.write(path, List.of(GATE, CUSTOM));
        PortalDatabase db = new PortalDatabase(path);
        assertThrows(IOException.class, () -> db.load((fields, number) -> {
            if (number == 2) throw new IllegalArgumentException();
            return PortalDatabase.Result.LOADED;
        }));
        assertThrows(IOException.class, () -> db.save(out -> out.write(GATE)));
        assertEquals(List.of(GATE, CUSTOM), Files.readAllLines(path));
    }

    @Test
    void failedWriteDoesNotTruncateOriginal() throws IOException {
        Path path = folder.resolve("world.db");
        PortalDatabase db = new PortalDatabase(path);
        db.save(out -> out.write(GATE));
        assertThrows(IOException.class, () -> db.save(out -> {
            out.write("partial");
            throw new IOException("disk full");
        }));
        assertEquals(GATE, Files.readString(path));
    }
}

# Upgrading legacy Stargate to Paper 26.4

Stargate Revived 0.12.1-beta.1 targets experimental Paper 26.4 build 71 (alpha) with Java 25. The legacy plugin name remains `Stargate`.
The 0.9.4.1 writer in upstream commit `b5e25656` and the 0.11.5.11 baseline use the same
23 fields. No conversion or gate recreation is required for intact legacy installations.

## Before starting

1. Stop the server. Back up the worlds, server settings, previous JAR and entire Stargate folder together.
   Include any custom folders specified in `folders.portalFolder` and `folders.gateFolder`.
2. Use a separate copy for the first run. Check that the per-world `.db` files are colon-separated text
   and the corresponding `.gate` files are present. Stop here for 1.x SQL installations.
3. Preserve world names and the spelling and capitalization of layout filenames. The lookup key is
   `<world name>.db`. A renamed world can appear empty. Restore the matching name before testing.
4. Remove the old plugin JAR from the test server's plugins directory and install only the new
   Stargate JAR. Keep config.yml, gates, portals, languages and permission assignments in place.
   Check any custom folder paths point to copies. Keep the test server isolated from production services.
5. Start Paper normally. Compare each world's registered count with the expected records.
   Investigate disabled gates, missing designs, read failures or count mismatches before allowing edits.
   Check signs, buttons, private access, network selection, fixed destinations and cross-world travel.
   Restart and repeat. Recheck optional integrations separately before deploying.

The server still needs its original world blocks. Portal records alone do not reconstruct frames.
This branch reads UTF-8. For an older non-UTF-8 file, convert a copy using the original system encoding.
A partial read blocks saving that file. Stop and correct the problem before editing gates.
Skipped layout records are retained on subsequent saves. The first replacement of each existing database
creates a sibling `.db.pre-revived` copy. Saves use a temporary file and atomic replacement on the same
filesystem. Check the logs for write errors, particularly on filesystems without atomic moves.
The plugin may update configuration, language and gate files, so retain the full backup.

## Rollback

Stop the server, preserve the failed test for diagnosis and restore the full matching backup.
If the Minecraft version also changed, restore the original server version and its pre-upgrade worlds.
Never open upgraded worlds in an older server. A database backup alone cannot revert world edits.

## Implementation and verification

- Paper API 26.4 build 71, JDK 25 and Maven 3.9.11. The old KnarLib repository returned HTTP 403.
  Local helpers and Bukkit utilities replace its file, formatting and tab-completion calls.
  The fork skips the previous project's update polling and metrics initialization.
- Eight unit tests passed, including legacy field parsing, retaining a missing design, failed reads
  and interrupted writes. Run with `mvn test`.
- The previous 26.3 branch on a disposable loopback Paper 26.3 build 277 server loaded two synthetic linked gates using the
  0.9.4.1 config and layout. Both signs and open portal blocks were checked. An ordinary test player
  crossed after restart.
- A separate private test reconstructed frames from legacy layouts and coordinates in three disposable
  worlds. All 60 records registered, survived explicit saves and registered again after restart.
  All 23 fields matched per record, ignoring line order and line endings. A non-operator test player
  crossed one fixed route. Private input files and world data are excluded from this repository.
- Original world chunks, every individual route, Vault, Dynmap, Geyser, Floodgate, proxy networks
  and third-party permission configurations were not tested. This is a staging build.

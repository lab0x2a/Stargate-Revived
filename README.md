# Stargate Revived

[![Download Stargate Revived on SpigotMC](https://img.shields.io/badge/SpigotMC-Download-F16436?style=for-the-badge)](https://www.spigotmc.org/resources/stargate-revived.141986/)

Build portals with signs and buttons, choose a destination on your network, and travel within a world or across dimensions. Stargate Revived continues the [legacy Stargate-Bukkit project](https://github.com/stargate-rewritten/Stargate-Bukkit/tree/0.11.5.11) for modern Paper servers.

## Downloads

| Server | Plugin | Java | Status |
| --- | --- | --- | --- |
| Paper 26.3 | [Stargate Revived 0.12.0](https://github.com/lab0x2a/Stargate-Revived/releases/download/v0.12.0/Stargate-Revived-0.12.0.jar) | 25 | Stable |
| Paper 26.4 and 26.4.1 | [Stargate Revived 0.12.1-beta.1](https://github.com/lab0x2a/Stargate-Revived/releases/download/v0.12.1-beta.1/Stargate-Revived-0.12.1-beta.1.jar) | 25 | Beta |

## Paper 26.4.1 beta test results

Stargate Revived `0.12.1-beta.1` remains a **beta**. It targets Paper 26.4 build 71 (alpha) and was also tested on Paper 26.4.1 build 90 (beta). Use a separate test server.

On Paper 26.4.1, all 60 legacy gates registered after a restart. Simulated player interactions exercised each gate once as an entrance and once as a destination. All 60 routes led to the expected exit, including 18 trips between worlds. The test used signs and buttons on 54 gates and checked six always-on gates. All 23 fields in every saved record matched the original data.

The test used reconstructed frames in disposable worlds and a simulated player with access to all gates. Live client travel, restricted permissions and third-party integrations on 26.4.1 remain unverified.

## Upgrading from Stargate 0.9.4.1

A server owner upgraded from Paper 1.21 with Stargate 0.9.4.1 to Paper 26.3 with Revived 0.12.0-beta.1. The startup log confirmed all nine layouts and all 60 gates registered, including 49 in the Overworld, nine in the Nether and two in the End. The owner reported successful use after the upgrade. No gate rebuilding or manual database conversion was needed.

Separate tests on disposable Paper worlds used reconstructed frames, including custom elevators. All 23 fields of every gate record survived saving and restarting. A test player traveled through a fixed gate. The stable 0.12.0 build keeps the tested beta's plugin code.

Revived uses the legacy per-world text files in `plugins/Stargate/portals/`, custom `.gate` layouts, configuration and permission names. The internal plugin name stays `Stargate`. The experimental 1.x SQL format is unsupported. Vault is optional for economy features. Verify third-party integrations separately.

## Installation

1. Stop the server. Back up the worlds, previous JAR, server settings and complete Stargate data folder, including any custom storage paths.
2. Download the JAR for your Paper version. For an upgrade, test on a separate copy first. Remove the previous Stargate JAR and place just one Revived JAR in `plugins/`.
3. Keep `plugins/Stargate/`, world names and layout filenames intact. New installations generate default files on first start.
4. Start Paper and run `/sg version`. Check each world's registered count before making changes. Test sign selection, buttons, private access, elevators and travel across worlds, then restart and check again.

Read the [backup and rollback guide](https://github.com/lab0x2a/Stargate-Revived/blob/paper-26.3/UPGRADE.md) before upgrading. A portal database alone cannot restore missing world blocks.

## Source and builds

Choose the source branch for your server before building. This repository's default `nightly` branch contains the historical upstream 1.x rewrite. Its code and storage format differ from the Revived releases.

| Branch | Maven output |
| --- | --- |
| [paper-26.3](https://github.com/lab0x2a/Stargate-Revived/tree/paper-26.3) | `target/Stargate-Revived-0.12.0.jar` |
| [paper-26.4](https://github.com/lab0x2a/Stargate-Revived/tree/paper-26.4) | `target/Stargate-Revived-0.12.1-beta.1.jar` |

Run `mvn clean package` with JDK 25 and Maven 3.9.11 on the selected branch. See the [legacy command, permission and layout reference](https://github.com/lab0x2a/Stargate-Revived/blob/paper-26.3/README.md#upstream-legacy-documentation) and [release history](https://github.com/lab0x2a/Stargate-Revived/releases).

## Historical upstream README

The following notes apply to the upstream nightly code in this branch. Use the downloads above for Stargate Revived.

> ### **Support Discord** __**[Link](https://sgrewritten.org/discord)**__

# Stargate-Bukkit

`Supporting MC 1.20.6+ in the Bukkit Ecosystem`

> [!WARNING]
>
> **THIS IS AN DEVELOPMENT BUILD FROM THE NIGHTLY CHANNEL**!
> 
> **FOR**: Stargate developers and contributors.<br>
> **ENJOY**: Access to cutting edge features still under active development.<br>
> **EXPECT**: Crashes, unstable test builds, bugs, incomplete integrations, possible data corruption.<br>
> 
> **THIS BUILD IS NOT SUITABLE FOR USE ON PRODUCTION SERVERS OF ANY SORT**<Br>
> Use at your own risk, and remember to make backups!

![Stargate Banner](https://i.imgur.com/7Ji4jrr.png)

## Description

**The original, and still the best, transportation solution for the [Bukkit](https://docs.papermc.io/paper) ecosystem!**<br>A Minecraft [Spigot](https://www.spigotmc.org/wiki/spigot/)/[Paper](https://github.com/PaperMC/Paper) plugin facilitating player interactions through interconnection.

> **🖥️[Website](https://sgrewritten.org)**<br>**⬇[Downloads](https://sgrewritten.org/download)**<br>**📑[Documentation](https://sgrewritten.org/wiki)**<br>**🗣[Support](https://sgrewritten.org/discord)**

## Features

|                                                     **Immersive**                                                      |                                                                    **User-Oriented**                                                                    |                                                           **Capable**                                                           |
|:----------------------------------------------------------------------------------------------------------------------:|:-------------------------------------------------------------------------------------------------------------------------------------------------------:|:-------------------------------------------------------------------------------------------------------------------------------:|
| Stargate's interface is integrated within gameplay; players can create, use, and destroy portals without any commands! | All of Stargate's features are designed to allow for non-admin users to create and manage their own portal networks in a balanced and risk free manner. | By default, Stargate boasts a comprehensive network system, dozens of portal types (flags), and highly configurable behaviours. |

|                                              **Configurable**                                               |                                                                                   **Expandable**                                                                                   |                                                     **Customizable**                                                      |
|:-----------------------------------------------------------------------------------------------------------:|:----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------:|:-------------------------------------------------------------------------------------------------------------------------:|
| Stargate has a comprehensive and intuitive config, highly granular permissions, and multi-language support! | The Stargate community has developed an ecosystem of [add-ons](https://sgrewritten.org/addons), which collectively add integration and design-philosophy expansions to the plugin. | Stargate supports numerous customizations; from sign formatting to gate designs, all user-facing details can be modified! |

------

## Context and Credits

*The continuation of Minecraft's first portal plugin, Stargate, by [Sturmeh](https://github.com/sturmeh) and [Dinnerbone](https://github.com/dinnerbone).*<br>*Guided by [the original philosophy](https://sgrewritten.org/philosophy) and [rewritten](https://sgrewritten.org/rewrite) from the ground up for modern versions of MC.*<br>*With inspiration from [Drakia](https://github.com/drakiaxyz)'s [port](https://bukkit.org/threads/stargate-the-original-portal-plugin.3274/) and it's subsequent revivals (notably [SGRevived](https://github.com/epicknarvik97) and [SG10](https://github.com/thorinwasher))*.

*♥️ [Credits](https://sgrewritten.org/credits)*

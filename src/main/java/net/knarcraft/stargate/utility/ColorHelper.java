package net.knarcraft.stargate.utility;

import net.md_5.bungee.api.ChatColor;
import org.bukkit.Color;

import java.util.regex.Pattern;

public final class ColorHelper {
    private static final Pattern HEX = Pattern.compile("&(#[a-fA-F0-9]{6})");

    private ColorHelper() {}

    public static ChatColor fromColor(Color color) {
        return ChatColor.of(new java.awt.Color(color.asRGB()));
    }

    public static Color invert(Color color) {
        return Color.fromRGB(0xFFFFFF ^ color.asRGB());
    }

    public static String translateColorCodes(String input) {
        String rgb = HEX.matcher(input).replaceAll(match -> ChatColor.of(match.group(1)).toString());
        return ChatColor.translateAlternateColorCodes('&', rgb);
    }
}

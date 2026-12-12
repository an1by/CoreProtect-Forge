package net.coreprotect.utility;

import net.minecraft.ChatFormatting;

public final class Color {

    // we define our own constants here to eliminate string concatenation
    // javadoc taken from org.bukkit.ChatFormatting

    /**
     * Represents black.
     */
    public static final String BLACK = ChatFormatting.BLACK.toString();

    /**
     * Represents dark blue.
     */
    public static final String DARK_BLUE = ChatFormatting.DARK_BLUE.toString();

    /**
     * Represents dark green.
     */
    public static final String DARK_GREEN = ChatFormatting.DARK_GREEN.toString();

    /**
     * Represents dark blue (aqua).
     */
    public static String DARK_AQUA = ChatFormatting.DARK_AQUA.toString();

    /**
     * Represents dark red.
     */
    public static final String DARK_RED = ChatFormatting.DARK_RED.toString();

    /**
     * Represents dark purple.
     */
    public static final String DARK_PURPLE = ChatFormatting.DARK_PURPLE.toString();

    /**
     * Represents gold.
     */
    public static final String GOLD = ChatFormatting.GOLD.toString();

    /**
     * Represents grey.
     */
    public static final String GREY = ChatFormatting.GRAY.toString();

    /**
     * Represents dark grey.
     */
    public static final String DARK_GREY = ChatFormatting.DARK_GRAY.toString();

    /**
     * Represents blue.
     */
    public static final String BLUE = ChatFormatting.BLUE.toString();

    /**
     * Represents green.
     */
    public static final String GREEN = ChatFormatting.GREEN.toString();

    /**
     * Represents aqua.
     */
    public static final String AQUA = ChatFormatting.AQUA.toString();

    /**
     * Represents red.
     */
    public static final String RED = ChatFormatting.RED.toString();

    /**
     * Represents light purple.
     */
    public static final String LIGHT_PURPLE = ChatFormatting.LIGHT_PURPLE.toString();

    /**
     * Represents yellow.
     */
    public static final String YELLOW = ChatFormatting.YELLOW.toString();

    /**
     * Represents white.
     */
    public static final String WHITE = ChatFormatting.WHITE.toString();

    /**
     * Represents magical characters that change around randomly.
     */
    public static final String MAGIC = ChatFormatting.OBFUSCATED.toString();

    /**
     * Makes the text bold.
     */
    public static final String BOLD = ChatFormatting.BOLD.toString();

    /**
     * Makes a line appear through the text.
     */
    public static final String STRIKETHROUGH = ChatFormatting.STRIKETHROUGH.toString();

    /**
     * Makes the text appear underlined.
     */
    public static final String UNDERLINE = ChatFormatting.UNDERLINE.toString();

    /**
     * Makes the text italic.
     */
    public static final String ITALIC = ChatFormatting.ITALIC.toString();

    /**
     * Resets all previous chat colors or formats.
     */
    public static final String RESET = ChatFormatting.RESET.toString();

    public static final char COLOR_CHAR = '\u00a7';

    private Color() {
        throw new IllegalStateException("Utility class");
    }

}

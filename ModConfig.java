package com.exwater.config;

public final class ModConfig {
    private ModConfig() {}

    public static boolean ENABLE_MOD = true;
    public static boolean ENABLE_HIT_PARTICLES = true;
    public static boolean ENABLE_TARGET_HUD = true;
    public static boolean ENABLE_DAMAGE_NUMBERS = true;
    public static boolean ENABLE_TRAJECTORY_PREDICTION = true;
    public static boolean ENABLE_WATERMARK = true;
    public static boolean ENABLE_ARRAY_LIST = true;
    public static boolean ENABLE_BACKDROP_BLUR = true;

    public static String THEME = "Glass";
    public static float UI_SCALE = 1.0f;
    public static float GLASS_OPACITY = 0.72f;
    public static float BORDER_OPACITY = 0.82f;

    public static float HIT_PARTICLE_SCALE = 1.0f;
    public static int HIT_PARTICLE_LIFETIME = 25;
    public static int HIT_PARTICLE_CRITICAL_LIFETIME = 30;
    public static boolean SHOW_TARGET_HEALTH = true;
    public static boolean SHOW_TARGET_ARMOR = true;
    public static boolean SHOW_TARGET_NAME = true;
    public static int TARGET_HUD_X = 10;
    public static int TARGET_HUD_Y = 10;
    public static float DAMAGE_NUMBER_SCALE = 1.0f;
    public static int DAMAGE_NUMBER_LIFETIME = 40;
    public static int TRAJECTORY_PREDICTION_STEPS = 30;
    public static float TRAJECTORY_LINE_WIDTH = 1.5f;

    public static final int GLASS_BASE = 0xB8142036;
    public static final int GLASS_SURFACE = 0xC92C4160;
    public static final int GLASS_HIGHLIGHT = 0xD6EAFBFF;
    public static final int WATER_BLUE = 0xFF72D7FF;
    public static final int AXO_PINK = 0xFFFF9BCF;
    public static final int AXO_MAGENTA = 0xFFFF4DB8;

    public static void reload() { }
}

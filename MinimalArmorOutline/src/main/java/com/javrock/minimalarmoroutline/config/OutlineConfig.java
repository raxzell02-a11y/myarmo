package com.javrock.minimalarmoroutline.config;

public class OutlineConfig {
    public static boolean enabled = true;
    public static int outlineColor = 0x00D2FF; // Default Cyan (#00D2FF)
    public static boolean fullbrightTrim = true;
    public static boolean outlineEnabled = true;

    public static void toggle() {
        enabled = !enabled;
    }

    public static int getArgbColor(int alpha) {
        return ((alpha & 0xFF) << 24) | (outlineColor & 0xFFFFFF);
    }

    public static float getRed() {
        return ((outlineColor >> 16) & 0xFF) / 255.0F;
    }

    public static float getGreen() {
        return ((outlineColor >> 8) & 0xFF) / 255.0F;
    }

    public static float getBlue() {
        return (outlineColor & 0xFF) / 255.0F;
    }
}

package io.shuurei.examplemod.managers;

public class RenderManager {
    private static float sunScale = 1f;
    private static float moonScale = 1f;

    public static float getSunScale() {
        return sunScale;
    }

    public static void setSunScale(float scale) {
        sunScale = scale;
    }

    public static float getMoonScale() {
        return moonScale;
    }

    public static void setMoonScale(float scale) {
        moonScale = scale;
    }

    public static int computeSkyDarken(int value) {
        if (sunScale <= 0f) {
            return 11;
        }

        return (int) (value * sunScale + 11 * (1 - sunScale));
    }
}

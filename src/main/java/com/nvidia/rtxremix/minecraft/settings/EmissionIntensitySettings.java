package com.nvidia.rtxremix.minecraft.settings;

/** Live multipliers for authored emissive material intensity. */
public final class EmissionIntensitySettings {
    private static volatile float blocks = 1.0f;
    private static volatile float particles = 1.0f;
    private static volatile float entities = 1.0f;

    private EmissionIntensitySettings() {}
    public static float blocks() { return blocks; }
    public static void blocks(float value) { blocks = value; }
    public static float particles() { return particles; }
    public static void particles(float value) { particles = value; }
    public static float entities() { return entities; }
    public static void entities(float value) { entities = value; }
}

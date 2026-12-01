package com.physicsmod;

public final class WavePhysics {
    public static double phase = 0;
    private static long last = 0;

    /** Вызывать один раз за кадр. */
    public static void update() {
        long now = System.nanoTime();
        double dt = last == 0 ? 0.016 : (now - last) / 1e9;
        last = now;
        if (dt > 0.25) dt = 0.016;
        phase += dt * PhysicsConfig.I.waveSpeed * 1.4;
        double wrap = Math.PI * 2 * 1000;
        if (phase > wrap) phase -= wrap;
    }

    public static double mod1024(double v) {
        return v - Math.floor(v / 1024.0) * 1024.0;
    }
}

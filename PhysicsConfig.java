package com.physicsmod;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

public final class PhysicsConfig {
    public boolean waves = true;
    public float waveHeight = 1.0f; // 0..2
    public float waveSpeed = 1.0f;  // 0..3
    public boolean sand = true;
    public int sandAmount = 5;      // 1..15

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("physicsmod.json");
    public static PhysicsConfig I = new PhysicsConfig();

    public static void load() {
        try {
            if (Files.exists(FILE)) {
                PhysicsConfig c = GSON.fromJson(Files.readString(FILE), PhysicsConfig.class);
                if (c != null) I = c;
            }
        } catch (Exception ignored) {
        }
    }

    public static void save() {
        try {
            Files.writeString(FILE, GSON.toJson(I));
        } catch (Exception ignored) {
        }
    }
}

package com.allcrit;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Config simple en config/allcritsounds.json */
public class CritConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("allcritsounds.json");

    /** Interruptor general (también con la tecla K). */
    public boolean enabled = true;
    /** Tu golpe también lanza partículas de crítico aunque no sea crítico. */
    public boolean critParticles = true;
    /** Muestra mensaje en la action bar al alternar con la tecla. */
    public boolean toggleMessage = true;

    private static CritConfig instance = new CritConfig();

    public static CritConfig get() { return instance; }

    public static void load() {
        try {
            if (Files.exists(FILE)) {
                CritConfig c = GSON.fromJson(Files.readString(FILE), CritConfig.class);
                if (c != null) instance = c;
            }
        } catch (Exception e) {
            System.err.println("[AllCritSounds] No se pudo leer la config, usando valores por defecto: " + e);
        }
        save();
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(instance));
        } catch (IOException e) {
            System.err.println("[AllCritSounds] No se pudo guardar la config: " + e);
        }
    }
}

package com.example.videoagreement;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.Properties;

final class AgreementStore {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("video-agreement.properties");
    private static final Properties DATA = load();

    private AgreementStore() {}

    static String getWorldKey(Minecraft client) {
        if (client.getCurrentServer() != null && client.getCurrentServer().ip != null) {
            return "server:" + client.getCurrentServer().ip;
        }
        if (client.level != null && client.level.getLevelData() != null) {
            return "singleplayer:" + client.level.getLevelData().getLevelName();
        }
        return "unknown-world";
    }

    static synchronized boolean hasAccepted(String worldKey) {
        return Boolean.parseBoolean(DATA.getProperty(encode(worldKey), "false"));
    }

    static synchronized void accept(String worldKey) {
        DATA.setProperty(encode(worldKey), "true");
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream output = Files.newOutputStream(FILE)) {
                DATA.store(output, "Video Agreement - accepted worlds on this Minecraft client");
            }
        } catch (IOException exception) {
            System.err.println("[Video Agreement] Could not save agreement: " + exception.getMessage());
        }
    }

    private static Properties load() {
        Properties properties = new Properties();
        if (Files.exists(FILE)) {
            try (InputStream input = Files.newInputStream(FILE)) {
                properties.load(input);
            } catch (IOException exception) {
                System.err.println("[Video Agreement] Could not read saved agreements: " + exception.getMessage());
            }
        }
        return properties;
    }

    private static String encode(String value) {
        return "accepted." + Base64.getUrlEncoder().withoutPadding()
                .encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }
}

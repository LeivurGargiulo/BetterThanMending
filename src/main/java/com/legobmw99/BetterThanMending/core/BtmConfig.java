package com.legobmw99.BetterThanMending.core;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

/** Plain Gson config at config/betterthanmending.json. Read by the server (and client for the swing prediction). */
public class BtmConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("betterthanmending.json");
    public static final BtmConfig INSTANCE = load();

    /** Max XP points spent per right-click. Original mod: 2 (20 on the "fast track"). */
    public int xpPerClick = 40;
    /** Spend only as much XP as the item still needs, so one click can finish the repair. */
    public boolean capToNeeded = true;
    /** Stop to leave the player at least this many XP points. */
    public int minXpLeft = 0;
    /** Require sneaking (original behaviour). */
    public boolean requireSneak = true;

    public void clamp() {
        xpPerClick = Math.max(1, Math.min(xpPerClick, 1000));
        minXpLeft = Math.max(0, Math.min(minXpLeft, 10000));
    }

    private static BtmConfig load() {
        BtmConfig c = null;
        try {
            if (Files.exists(PATH)) {
                c = GSON.fromJson(Files.readString(PATH), BtmConfig.class);
            }
        } catch (Exception e) {
            System.err.println("[BetterThanMending] bad config, using defaults: " + e);
        }
        if (c == null) {
            c = new BtmConfig();
        }
        c.clamp();
        c.save();
        return c;
    }

    public void save() {
        clamp();
        try {
            Files.createDirectories(PATH.getParent());
            Files.writeString(PATH, GSON.toJson(this));
        } catch (Exception e) {
            System.err.println("[BetterThanMending] could not save config: " + e);
        }
    }
}

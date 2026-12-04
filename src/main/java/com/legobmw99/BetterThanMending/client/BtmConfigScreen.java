package com.legobmw99.BetterThanMending.client;

import com.legobmw99.BetterThanMending.core.BtmConfig;
import dev.leivur.ui.config.ConfigBuilder;
import dev.leivur.ui.logic.SliderMapping;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** The config screen, built with LeivurUI's ConfigBuilder. */
public final class BtmConfigScreen {
    private BtmConfigScreen() {
    }

    public static Screen create(Screen parent) {
        BtmConfig cfg = BtmConfig.INSTANCE;
        return ConfigBuilder.create(Component.translatable("betterthanmending.config.title"))
                .onSave(cfg::save)
                .slider(Component.translatable("betterthanmending.config.xp_per_click"),
                        SliderMapping.linear(1, 200, 1), () -> cfg.xpPerClick, v -> cfg.xpPerClick = (int) v, 40,
                        v -> Component.literal(Integer.toString((int) v)))
                .slider(Component.translatable("betterthanmending.config.min_xp_left"),
                        SliderMapping.linear(0, 500, 1), () -> cfg.minXpLeft, v -> cfg.minXpLeft = (int) v, 0,
                        v -> Component.literal(Integer.toString((int) v)))
                .toggle(Component.translatable("betterthanmending.config.cap_to_needed"), () -> cfg.capToNeeded,
                        v -> cfg.capToNeeded = v, true)
                .toggle(Component.translatable("betterthanmending.config.require_sneak"), () -> cfg.requireSneak,
                        v -> cfg.requireSneak = v, true)
                .build(parent);
    }
}

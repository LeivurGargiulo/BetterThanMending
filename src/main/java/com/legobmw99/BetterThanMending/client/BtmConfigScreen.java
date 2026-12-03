package com.legobmw99.BetterThanMending.client;

import com.legobmw99.BetterThanMending.core.BtmConfig;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

public class BtmConfigScreen extends Screen {
    private final Screen parent;
    private final BtmConfig cfg = BtmConfig.INSTANCE;

    public BtmConfigScreen(Screen parent) {
        super(Component.translatable("betterthanmending.config.title"));
        this.parent = parent;
    }

    private static class IntSlider extends AbstractSliderButton {
        private final String key;
        private final int min, max;
        private final java.util.function.IntConsumer setter;

        IntSlider(int x, int y, String key, int min, int max, int value, java.util.function.IntConsumer setter) {
            super(x, y, 200, 20, Component.empty(), (value - min) / (double) (max - min));
            this.key = key;
            this.min = min;
            this.max = max;
            this.setter = setter;
            updateMessage();
        }

        private int current() {
            return min + (int) Math.round(this.value * (max - min));
        }

        @Override
        protected void updateMessage() {
            setMessage(Component.translatable(key, current()));
        }

        @Override
        protected void applyValue() {
            setter.accept(current());
        }
    }

    private Component onOff(String key, boolean v) {
        return Component.translatable(key, v ? CommonComponents.OPTION_ON : CommonComponents.OPTION_OFF);
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 100;
        int y = this.height / 6;
        addRenderableWidget(new IntSlider(x, y, "betterthanmending.config.xp_per_click", 1, 200, cfg.xpPerClick, v -> cfg.xpPerClick = v));
        addRenderableWidget(new IntSlider(x, y + 24, "betterthanmending.config.min_xp_left", 0, 500, cfg.minXpLeft, v -> cfg.minXpLeft = v));
        addRenderableWidget(Button.builder(onOff("betterthanmending.config.cap_to_needed", cfg.capToNeeded), b -> {
            cfg.capToNeeded = !cfg.capToNeeded;
            b.setMessage(onOff("betterthanmending.config.cap_to_needed", cfg.capToNeeded));
        }).bounds(x, y + 48, 200, 20).build());
        addRenderableWidget(Button.builder(onOff("betterthanmending.config.require_sneak", cfg.requireSneak), b -> {
            cfg.requireSneak = !cfg.requireSneak;
            b.setMessage(onOff("betterthanmending.config.require_sneak", cfg.requireSneak));
        }).bounds(x, y + 72, 200, 20).build());
        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, b -> onClose()).bounds(x, y + 110, 200, 20).build());
    }

    @Override
    public void onClose() {
        cfg.save();
        this.minecraft.setScreenAndShow(parent);
    }
}

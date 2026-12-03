package com.legobmw99.BetterThanMending.core;

import com.legobmw99.BetterThanMending.core.util.Utilities;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;


public class Common {
    public static final String MODID = "betterthanmending";

    public static boolean willMend(Player player, ItemStack stack) {
        BtmConfig cfg = BtmConfig.INSTANCE;
        return (!cfg.requireSneak || player.isShiftKeyDown()) && stack.isDamaged()
               && EnchantmentHelper.has(stack, EnchantmentEffectComponents.REPAIR_WITH_XP)
               && Utilities.getPlayerXP(player) - cfg.minXpLeft > 0;
    }

    /** Durability restored per XP point for this stack (mending multipliers included). */
    private static float durabilityPerXp(ServerPlayer player, ItemStack stack) {
        return EnchantmentHelper.modifyDurabilityToRepairFromXp(player.level(), stack, 1000) / 1000f;
    }

    public static void doMend(ServerPlayer player, ItemStack stack, float ratio) {
        BtmConfig cfg = BtmConfig.INSTANCE;
        int available = Utilities.getPlayerXP(player) - cfg.minXpLeft;
        int xp = Math.min(cfg.xpPerClick, available);
        float perXp = durabilityPerXp(player, stack) * ratio;
        if (cfg.capToNeeded && perXp > 0) {
            xp = Math.min(xp, (int) Math.ceil(stack.getDamageValue() / perXp));
        }
        if (xp <= 0) {
            return;
        }
        int couldRepair = EnchantmentHelper.modifyDurabilityToRepairFromXp(player.level(), stack, (int) (xp * ratio));
        int toRepair = Math.min(couldRepair, stack.getDamageValue());
        stack.setDamageValue(stack.getDamageValue() - toRepair);
        Utilities.addPlayerXP(player, -xp);
    }
}

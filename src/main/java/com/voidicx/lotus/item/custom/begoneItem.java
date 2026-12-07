package com.voidicx.lotus.item.custom;

import com.sun.jna.platform.unix.X11;
import com.voidicx.lotus.lotus;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class begoneItem extends Item {
    public begoneItem(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        if(!Screen.hasShiftDown()) {
            pTooltipComponents.add(Component.empty());
            pTooltipComponents.add(Component.literal("§5Creative only Item,"));
            pTooltipComponents.add(Component.literal("§5press §6shift §5for details."));
        } else {
            pTooltipComponents.add(Component.empty());
            pTooltipComponents.add(Component.literal("§5Despawns hit entity after a delay,"));
            pTooltipComponents.add(Component.literal("§5instantly executes when crouching."));
        }
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
    }

    @Override
    public boolean hurtEnemy(ItemStack pStack, LivingEntity pTarget, LivingEntity pAttacker) {
        this.disappear(pTarget, pAttacker);
        return super.hurtEnemy(pStack, pTarget, pAttacker);
    }

    //if normal hit, despawns target with fancy animation. if shift hit, kills target instantly.
    private void disappear(LivingEntity target, LivingEntity Attacker) { if(!target.getPersistentData().getBoolean("scheduled_for_removal")) {
        if(!Attacker.isShiftKeyDown()) {
            target.getPersistentData().putBoolean("scheduled_for_removal", true);
            target.setCustomNameVisible(true);
            target.setCustomName(Component.literal("\u00A7e\u00A7k1234"));
            lotus.sleep(10, () -> {
                target.setCustomName(Component.literal("\u00A76\u00A7k123"));
                lotus.sleep(10, () -> {
                    target.setCustomName(Component.literal("\u00A7c\u00A7k12"));
                    lotus.sleep(10, () -> {
                        target.setCustomName(Component.literal("\u00A74\u00A7k1"));
                        lotus.sleep(10, () -> {
                            if (!target.level().isClientSide()) target.discard();
                        });
                    });
                });
            });
        } else {
            target.kill();
        }
    }}



}


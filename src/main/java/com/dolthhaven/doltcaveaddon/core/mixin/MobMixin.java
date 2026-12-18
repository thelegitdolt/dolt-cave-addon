package com.dolthhaven.doltcaveaddon.core.mixin;

import com.dolthhaven.doltcaveaddon.core.registry.Consts;
import net.minecraft.Util;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(Mob.class)
public abstract class MobMixin extends LivingEntity {
    protected MobMixin(EntityType<? extends LivingEntity> type, Level level) {
        super(type, level);
    }

    @Inject(method = "populateDefaultEquipmentSlots", at = @At("TAIL"))
    private void populateDefaultEquipmentSlots(RandomSource random, DifficultyInstance difficulty, CallbackInfo info) {
        if (!Consts.Mod.ETCETERA.loaded()) return;

        List<String> colors = List.of("white", "light_gray", "orange", "red", "brown", "green", "cyan", "light_blue", "pink", "magenta", "lime", "purple", "blue", "yellow", "gray", "black");

        if (random.nextFloat() < 0.05F) {
            if (this.getItemBySlot(EquipmentSlot.CHEST).isEmpty()) {
                String color = Util.getRandom(colors, this.random);
                ItemStack sweater = Consts.Mod.ETCETERA.item(color + "_sweater").getDefaultInstance();
                this.setItemSlot(EquipmentSlot.CHEST, sweater);
            }
        }
        if (random.nextFloat() < 0.05F) {
            if (this.getItemBySlot(EquipmentSlot.HEAD).isEmpty()) {
                String color = Util.getRandom(colors, this.random);
                ItemStack sweater = Consts.Mod.ETCETERA.item(color + "_hat").getDefaultInstance();
                this.setItemSlot(EquipmentSlot.CHEST, sweater);
            }
        }
    }
}
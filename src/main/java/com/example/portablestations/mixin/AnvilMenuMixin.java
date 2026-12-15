package com.example.portablestations.mixin;

import com.example.portablestations.config.StationConfig;
import net.minecraft.world.inventory.AnvilMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(AnvilMenu.class)
abstract class AnvilMenuMixin {
    @ModifyConstant(
            method = "lambda$onTake$0",
            constant = @Constant(floatValue = 0.12F)
    )
    private static float portablestations$applyAnvilDamageSetting(float damageChance) {
        return StationConfig.isPreventAnvilDamage() ? 0.0F : damageChance;
    }
}

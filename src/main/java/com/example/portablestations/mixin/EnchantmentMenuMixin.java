package com.example.portablestations.mixin;

import com.example.portablestations.config.StationConfig;
import com.example.portablestations.menu.VirtualStationMenus;
import net.minecraft.world.inventory.EnchantmentMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(EnchantmentMenu.class)
abstract class EnchantmentMenuMixin {
    @ModifyArg(
            method = "lambda$slotsChanged$0",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;getEnchantmentCost(Lnet/minecraft/util/RandomSource;IILnet/minecraft/world/item/ItemStack;)I"
            ),
            index = 2
    )
    private int portablestations$useConfiguredBookshelfPower(int bookshelfPower) {
        if ((Object) this instanceof VirtualStationMenus.VirtualEnchantmentMenu) {
            return StationConfig.getEnchantingBookshelfPower();
        }
        return bookshelfPower;
    }
}

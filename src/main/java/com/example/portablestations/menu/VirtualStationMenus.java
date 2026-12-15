package com.example.portablestations.menu;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.CartographyTableMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.EnchantmentMenu;
import net.minecraft.world.inventory.GrindstoneMenu;
import net.minecraft.world.inventory.LoomMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.SmithingMenu;
import net.minecraft.world.inventory.StonecutterMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;

public final class VirtualStationMenus {
    private VirtualStationMenus() {
    }

    public static MenuProvider provider(String name, ServerPlayer player) {
        return switch (name) {
            case "craft" -> create("container.crafting", (id, inventory, user) ->
                    new VirtualCraftingMenu(id, inventory, accessAt(user)));
            case "anvil" -> create("container.repair", (id, inventory, user) ->
                    new VirtualAnvilMenu(id, inventory, accessAt(user)));
            case "etable" -> create("container.enchant", (id, inventory, user) ->
                    new VirtualEnchantmentMenu(id, inventory, accessAt(user)));
            case "echest" -> create("container.enderchest", (id, inventory, user) ->
                    new VirtualEnderChestMenu(id, inventory, player.getEnderChestInventory()));
            case "grindstone" -> create("container.grindstone", (id, inventory, user) ->
                    new VirtualGrindstoneMenu(id, inventory, accessAt(user)));
            case "loom" -> create("container.loom", (id, inventory, user) ->
                    new VirtualLoomMenu(id, inventory, accessAt(user)));
            case "stonecutter" -> create("container.stonecutter", (id, inventory, user) ->
                    new VirtualStonecutterMenu(id, inventory, accessAt(user)));
            case "cartography" -> create("container.cartography_table", (id, inventory, user) ->
                    new VirtualCartographyMenu(id, inventory, accessAt(user)));
            case "smithing" -> create("container.upgrade", (id, inventory, user) ->
                    new VirtualSmithingMenu(id, inventory, accessAt(user)));
            default -> throw new IllegalArgumentException("Unknown station: " + name);
        };
    }

    private static ContainerLevelAccess accessAt(Player player) {
        return ContainerLevelAccess.create(player.level(), player.blockPosition());
    }

    private static MenuProvider create(String titleKey, MenuFactory factory) {
        return new SimpleMenuProvider(factory::create, Component.translatable(titleKey));
    }

    @FunctionalInterface
    private interface MenuFactory {
        net.minecraft.world.inventory.AbstractContainerMenu create(
                int containerId,
                Inventory inventory,
                Player player
        );
    }

    public static final class VirtualCraftingMenu extends CraftingMenu {
        public VirtualCraftingMenu(int id, Inventory inventory, ContainerLevelAccess access) {
            super(id, inventory, access);
        }

        @Override
        public boolean stillValid(Player player) {
            return true;
        }

        @Override
        public void removed(Player player) {
            super.removed(player);
            if (!player.level().isClientSide()) {
                clearContainer(player, getInputGridSlots().get(0).container);
            }
        }
    }

    public static final class VirtualAnvilMenu extends AnvilMenu {
        public VirtualAnvilMenu(int id, Inventory inventory, ContainerLevelAccess access) {
            super(id, inventory, access);
        }

        @Override
        public boolean stillValid(Player player) {
            return true;
        }

        @Override
        public void removed(Player player) {
            super.removed(player);
            if (!player.level().isClientSide()) {
                clearContainer(player, getSlot(0).container);
            }
        }
    }

    public static final class VirtualEnchantmentMenu extends EnchantmentMenu {
        public VirtualEnchantmentMenu(int id, Inventory inventory, ContainerLevelAccess access) {
            super(id, inventory, access);
        }

        @Override
        public boolean stillValid(Player player) {
            return true;
        }

        @Override
        public void removed(Player player) {
            super.removed(player);
            if (!player.level().isClientSide()) {
                clearContainer(player, getSlot(0).container);
            }
        }
    }

    public static final class VirtualEnderChestMenu extends ChestMenu {
        public VirtualEnderChestMenu(
                int id,
                Inventory inventory,
                Container enderChest
        ) {
            super(MenuType.GENERIC_9x3, id, inventory, enderChest, 3);
        }

        @Override
        public boolean stillValid(Player player) {
            return true;
        }
    }

    public static final class VirtualGrindstoneMenu extends GrindstoneMenu {
        public VirtualGrindstoneMenu(int id, Inventory inventory, ContainerLevelAccess access) {
            super(id, inventory, access);
        }

        @Override
        public boolean stillValid(Player player) {
            return true;
        }

        @Override
        public void removed(Player player) {
            super.removed(player);
            if (!player.level().isClientSide()) {
                clearContainer(player, getSlot(0).container);
            }
        }
    }

    public static final class VirtualLoomMenu extends LoomMenu {
        public VirtualLoomMenu(int id, Inventory inventory, ContainerLevelAccess access) {
            super(id, inventory, access);
        }

        @Override
        public boolean stillValid(Player player) {
            return true;
        }

        @Override
        public void removed(Player player) {
            super.removed(player);
            if (!player.level().isClientSide()) {
                clearContainer(player, getSlot(0).container);
            }
        }
    }

    public static final class VirtualStonecutterMenu extends StonecutterMenu {
        public VirtualStonecutterMenu(int id, Inventory inventory, ContainerLevelAccess access) {
            super(id, inventory, access);
        }

        @Override
        public boolean stillValid(Player player) {
            return true;
        }

        @Override
        public void removed(Player player) {
            super.removed(player);
            if (!player.level().isClientSide()) {
                clearContainer(player, getSlot(0).container);
            }
        }
    }

    public static final class VirtualCartographyMenu extends CartographyTableMenu {
        public VirtualCartographyMenu(int id, Inventory inventory, ContainerLevelAccess access) {
            super(id, inventory, access);
        }

        @Override
        public boolean stillValid(Player player) {
            return true;
        }

        @Override
        public void removed(Player player) {
            super.removed(player);
            if (!player.level().isClientSide()) {
                clearContainer(player, getSlot(0).container);
            }
        }
    }

    public static final class VirtualSmithingMenu extends SmithingMenu {
        public VirtualSmithingMenu(int id, Inventory inventory, ContainerLevelAccess access) {
            super(id, inventory, access);
        }

        @Override
        public boolean stillValid(Player player) {
            return true;
        }

        @Override
        public void removed(Player player) {
            super.removed(player);
            if (!player.level().isClientSide()) {
                clearContainer(player, getSlot(0).container);
            }
        }
    }
}

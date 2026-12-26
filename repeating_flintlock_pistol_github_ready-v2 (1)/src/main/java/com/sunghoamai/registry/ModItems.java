package com.sunghoamai.registry;

import com.sunghoamai.SungHoaMaiMod;
import com.sunghoamai.item.RepeatingFlintlockPistolItem;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModItems {
    public static final Item BLACKPOWDER_CARTRIDGE = registerItem(
            "blackpowder_cartridge",
            new Item(new FabricItemSettings().maxCount(64))
    );

    public static final Item REPEATING_FLINTLOCK_PISTOL = registerItem(
            "repeating_flintlock_pistol",
            new RepeatingFlintlockPistolItem(new FabricItemSettings().maxCount(1))
    );

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, SungHoaMaiMod.id(name), item);
    }

    public static void register() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(REPEATING_FLINTLOCK_PISTOL);
            entries.add(BLACKPOWDER_CARTRIDGE);
        });
    }
}

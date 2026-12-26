package com.sunghoamai.registry;

import com.sunghoamai.SungHoaMaiMod;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;

public class ModTags {
    /**
     * Tag đạn dùng chung cho cả Súng Hoả Mai và Súng Lục Đá Lửa Liên Thanh (1 tay & 2 tay).
     */
    public static final TagKey<Item> MUSKET_AMMO = TagKey.of(
            RegistryKeys.ITEM,
            SungHoaMaiMod.id("musket_ammo")
    );
}

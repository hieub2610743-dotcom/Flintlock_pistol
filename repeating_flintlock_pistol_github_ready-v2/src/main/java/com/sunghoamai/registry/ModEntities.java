package com.sunghoamai.registry;

import com.sunghoamai.SungHoaMaiMod;
import com.sunghoamai.entity.LeadBallEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModEntities {
    public static final EntityType<LeadBallEntity> LEAD_BALL = Registry.register(
            Registries.ENTITY_TYPE,
            SungHoaMaiMod.id("lead_ball"),
            FabricEntityTypeBuilder.<LeadBallEntity>create(SpawnGroup.MISC, LeadBallEntity::new)
                    .dimensions(EntityDimensions.fixed(0.2f, 0.2f))
                    .trackRangeBlocks(96)
                    .trackedUpdateRate(1)
                    .build()
    );

    public static void register() {
    }
}

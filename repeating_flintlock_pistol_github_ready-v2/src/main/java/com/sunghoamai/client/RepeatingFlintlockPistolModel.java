package com.sunghoamai.client;

import com.sunghoamai.SungHoaMaiMod;
import com.sunghoamai.item.RepeatingFlintlockPistolItem;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;

public class RepeatingFlintlockPistolModel extends GeoModel<RepeatingFlintlockPistolItem> {
    @Override
    public Identifier getModelResource(RepeatingFlintlockPistolItem animatable) {
        return SungHoaMaiMod.id("geo/repeating_flintlock_pistol.geo.json");
    }

    @Override
    public Identifier getTextureResource(RepeatingFlintlockPistolItem animatable) {
        return SungHoaMaiMod.id("textures/item/repeating_flintlock_pistol.png");
    }

    @Override
    public Identifier getAnimationResource(RepeatingFlintlockPistolItem animatable) {
        return SungHoaMaiMod.id("animations/repeating_flintlock_pistol.animation.json");
    }
}

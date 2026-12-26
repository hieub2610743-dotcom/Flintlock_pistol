package com.sunghoamai;

import com.sunghoamai.network.ModNetworking;
import com.sunghoamai.registry.ModEntities;
import com.sunghoamai.registry.ModItems;
import com.sunghoamai.registry.ModSounds;
import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import software.bernie.geckolib.GeckoLib;

public class SungHoaMaiMod implements ModInitializer {
    public static final String MOD_ID = "sung_hoa_mai";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return new Identifier(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        GeckoLib.initialize();
        ModSounds.register();
        ModEntities.register();
        ModItems.register();
        ModNetworking.registerC2SPackets();
        LOGGER.info("Initialized Sung Hoa Mai & Repeating Flintlock Pistol (Single & Dual Wield)!");
    }
}

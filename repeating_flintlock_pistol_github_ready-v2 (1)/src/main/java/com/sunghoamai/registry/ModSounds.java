package com.sunghoamai.registry;

import com.sunghoamai.SungHoaMaiMod;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class ModSounds {
    public static final SoundEvent FLINT_STRIKE  = registerSound("flint_strike");
    public static final SoundEvent PAN_IGNITE    = registerSound("pan_ignite");
    public static final SoundEvent FIRE_BOOM     = registerSound("fire_boom");
    public static final SoundEvent MISFIRE_TICK  = registerSound("misfire_tick");
    public static final SoundEvent LEVER_FORWARD = registerSound("lever_forward");
    public static final SoundEvent DRUM_LOAD     = registerSound("drum_load");
    public static final SoundEvent LEVER_BACK    = registerSound("lever_back");
    public static final SoundEvent FRIZZEN_CLOSE = registerSound("frizzen_close");
    public static final SoundEvent HAMMER_COCK   = registerSound("hammer_cock");
    public static final SoundEvent SPIN_WHOOSH   = registerSound("spin_whoosh");
    public static final SoundEvent GRIP_CATCH    = registerSound("grip_catch");

    private static SoundEvent registerSound(String name) {
        Identifier id = SungHoaMaiMod.id(name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    public static void register() {
    }
}

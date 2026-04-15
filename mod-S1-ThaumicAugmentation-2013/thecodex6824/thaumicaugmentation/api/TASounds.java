// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;

public final class TASounds
{
    public static final SoundEvent EMPTINESS_AMBIENCE;
    public static final SoundEvent EMPTINESS_MUSIC;
    public static final SoundEvent RIFT_ENERGY_ZAP;
    public static final SoundEvent FOCUS_WATER_IMPACT;
    public static final SoundEvent RIFT_MOVER_INPUT_LOOP;
    public static final SoundEvent RIFT_MOVER_OUTPUT_LOOP;
    public static final SoundEvent ALTAR_SUMMON_START;
    public static final SoundEvent ALTAR_SUMMON;
    public static final SoundEvent ELYTRA_BOOST_START;
    public static final SoundEvent ELYTRA_BOOST_END;
    public static final SoundEvent ELYTRA_BOOST_LOOP;
    public static final SoundEvent IMPULSE_CANNON_BEAM_START;
    public static final SoundEvent IMPULSE_CANNON_BEAM_END;
    public static final SoundEvent IMPULSE_CANNON_BEAM_LOOP;
    public static final SoundEvent IMPULSE_CANNON_BURST;
    public static final SoundEvent IMPULSE_CANNON_RAILGUN;
    
    private TASounds() {
    }
    
    private static SoundEvent create(final String sound) {
        final ResourceLocation path = new ResourceLocation("thaumicaugmentation", sound);
        return (SoundEvent)new SoundEvent(path).setRegistryName(path);
    }
    
    public static SoundEvent[] getAllSounds() {
        return new SoundEvent[] { TASounds.EMPTINESS_AMBIENCE, TASounds.EMPTINESS_MUSIC, TASounds.RIFT_ENERGY_ZAP, TASounds.FOCUS_WATER_IMPACT, TASounds.RIFT_MOVER_INPUT_LOOP, TASounds.RIFT_MOVER_OUTPUT_LOOP, TASounds.ALTAR_SUMMON_START, TASounds.ALTAR_SUMMON, TASounds.ELYTRA_BOOST_START, TASounds.ELYTRA_BOOST_END, TASounds.ELYTRA_BOOST_LOOP, TASounds.IMPULSE_CANNON_BEAM_START, TASounds.IMPULSE_CANNON_BEAM_END, TASounds.IMPULSE_CANNON_BEAM_LOOP, TASounds.IMPULSE_CANNON_BURST, TASounds.IMPULSE_CANNON_RAILGUN };
    }
    
    static {
        EMPTINESS_AMBIENCE = create("e_ambience");
        EMPTINESS_MUSIC = create("e_music");
        RIFT_ENERGY_ZAP = create("rift_energy_zap");
        FOCUS_WATER_IMPACT = create("focus_water_impact");
        RIFT_MOVER_INPUT_LOOP = create("rift_mover_input_loop");
        RIFT_MOVER_OUTPUT_LOOP = create("rift_mover_output_loop");
        ALTAR_SUMMON_START = create("altar_summon_start");
        ALTAR_SUMMON = create("altar_summon");
        ELYTRA_BOOST_START = create("booster_start");
        ELYTRA_BOOST_END = create("booster_end");
        ELYTRA_BOOST_LOOP = create("booster_loop");
        IMPULSE_CANNON_BEAM_START = create("impulse_cannon_beam_start");
        IMPULSE_CANNON_BEAM_END = create("impulse_cannon_beam_end");
        IMPULSE_CANNON_BEAM_LOOP = create("impulse_cannon_beam_loop");
        IMPULSE_CANNON_BURST = create("impulse_cannon_burst");
        IMPULSE_CANNON_RAILGUN = create("impulse_cannon_railgun");
    }
}

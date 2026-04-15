// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.init;

import java.lang.reflect.Field;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;
import java.lang.reflect.Modifier;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.potion.Potion;
import com.zeitheron.hammercore.utils.OnetimeCaller;
import com.zeitheron.thaumicadditions.effect.PotionSanityChecker;
import com.zeitheron.thaumicadditions.effect.PotionSoundSensivity;

public class PotionsTAR
{
    public static final PotionSoundSensivity SOUND_SENSIVITY;
    public static final PotionSanityChecker SANITY_CHECKER;
    public static final OnetimeCaller register;
    
    private static void $register() {
        final IForgeRegistry<Potion> reg = (IForgeRegistry<Potion>)GameRegistry.findRegistry((Class)Potion.class);
        for (final Field f : PotionsTAR.class.getDeclaredFields()) {
            f.setAccessible(true);
            if (Potion.class.isAssignableFrom(f.getType()) && Modifier.isStatic(f.getModifiers())) {
                try {
                    reg.register((IForgeRegistryEntry)f.get(null));
                }
                catch (final IllegalArgumentException | IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    static {
        SOUND_SENSIVITY = new PotionSoundSensivity();
        SANITY_CHECKER = new PotionSanityChecker();
        register = new OnetimeCaller(PotionsTAR::$register);
    }
}

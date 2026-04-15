// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.core;

import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraftforge.event.RegistryEvent;
import java.util.Iterator;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.PotionTypes;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.potion.PotionFreeze;
import de.teamlapen.vampirism.potion.PotionPoison;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.potion.VampirismPotion;
import de.teamlapen.vampirism.potion.PotionSanguinare;
import de.teamlapen.vampirism.potion.VampirismNightVisionPotion;
import net.minecraft.init.MobEffects;
import net.minecraftforge.registries.IForgeRegistryEntry;
import de.teamlapen.vampirism.potion.PotionThirst;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.potion.Potion;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("vampirism")
public class ModPotions
{
    public static final Potion sanguinare;
    public static final Potion thirst;
    public static final Potion saturation;
    public static final Potion sunscreen;
    public static final Potion disguise_as_vampire;
    public static final Potion fire_protection;
    public static final Potion garlic;
    public static final Potion poison;
    public static final Potion freeze;
    private static Potion modded_night_vision;
    private static Potion vanilla_night_vision;
    
    static void registerPotions(final IForgeRegistry<Potion> registry) {
        registry.register((IForgeRegistryEntry)new PotionThirst("thirst", true, 859494));
        ModPotions.vanilla_night_vision = MobEffects.field_76439_r;
        registry.register((IForgeRegistryEntry)(ModPotions.modded_night_vision = new VampirismNightVisionPotion()));
        registry.register((IForgeRegistryEntry)new PotionSanguinare("sanguinare", false, 6949000));
        registry.register((IForgeRegistryEntry)new VampirismPotion("saturation", false, 14483200).setIconIndex(2, 0).func_188413_j());
        final Potion sunscreen = new VampirismPotion("sunscreen", false, 16773376).setIconIndex(3, 0).func_188413_j();
        sunscreen.func_111184_a(VReference.sunDamage, "9dc9420c-3e5e-41c7-9ba4-ff70e9dc69fc", -0.5, 2);
        registry.register((IForgeRegistryEntry)sunscreen);
        registry.register((IForgeRegistryEntry)new VampirismPotion("fire_protection", false, 14981690).setIconIndex(6, 0).func_188413_j());
        registry.register((IForgeRegistryEntry)new VampirismPotion("disguise_as_vampire", false, 10066176).setIconIndex(4, 0).func_188413_j());
        registry.register((IForgeRegistryEntry)new VampirismPotion("garlic", true, 16777215).setIconIndex(5, 0));
        registry.register((IForgeRegistryEntry)new PotionPoison("poison", true, 5149489));
        registry.register((IForgeRegistryEntry)new PotionFreeze("freeze"));
    }
    
    static void fixNightVisionPotionTypes() {
        VampirismMod.log.i("Potion", "Fixing vanilla night vision potion types", new Object[0]);
        try {
            for (final PotionEffect effect : PotionTypes.field_185234_f.func_185170_a()) {
                if (effect.func_188419_a().equals(ModPotions.vanilla_night_vision)) {
                    ReflectionHelper.setPrivateValue((Class)PotionEffect.class, (Object)effect, (Object)ModPotions.modded_night_vision, new String[] { "potion", "field_188420_b" });
                }
            }
            for (final PotionEffect effect : PotionTypes.field_185235_g.func_185170_a()) {
                if (effect.func_188419_a().equals(ModPotions.vanilla_night_vision)) {
                    ReflectionHelper.setPrivateValue((Class)PotionEffect.class, (Object)effect, (Object)ModPotions.modded_night_vision, new String[] { "potion", "field_188420_b" });
                }
            }
        }
        catch (final ReflectionHelper.UnableToAccessFieldException e) {
            VampirismMod.log.e("Potion", (Throwable)e, "Unable to modify vanilla night vision types. Potion items and more might not work", new Object[0]);
        }
    }
    
    static void fixMapping(final RegistryEvent.MissingMappings.Mapping<Potion> m) {
        if ("night_vision".equals(m.key.func_110623_a())) {
            m.ignore();
        }
    }
    
    static boolean checkNightVision() {
        if (!(MobEffects.field_76439_r instanceof VampirismNightVisionPotion)) {
            VampirismMod.log.w("Potion", "Vampirism was not able to register it's night vision potion", new Object[0]);
            return false;
        }
        return true;
    }
    
    static {
        sanguinare = UtilLib.getNull();
        thirst = UtilLib.getNull();
        saturation = UtilLib.getNull();
        sunscreen = UtilLib.getNull();
        disguise_as_vampire = UtilLib.getNull();
        fire_protection = UtilLib.getNull();
        garlic = UtilLib.getNull();
        poison = UtilLib.getNull();
        freeze = UtilLib.getNull();
    }
}

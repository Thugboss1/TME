// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.init;

import net.minecraft.entity.EntityLivingBase;
import jeresources.api.conditionals.LightLevel;
import artifacts.common.entity.EntityMimic;
import artifacts.common.item.AttributeModifierBauble;
import net.minecraftforge.fml.common.Loader;
import jeresources.api.JERPlugin;
import jeresources.api.IJERAPI;

public class ModCompat
{
    @JERPlugin
    public static IJERAPI jerApi;
    public static boolean isArtemisLibLoaded;
    
    public static void preInit() {
        if (Loader.isModLoaded("artemislib")) {
            ModCompat.isArtemisLibLoaded = true;
            AttributeModifierBauble.ExtendedAttributeModifier.initShrinkingModifier();
        }
    }
    
    public static void init() {
        if (ModCompat.jerApi == null) {
            return;
        }
        ModCompat.jerApi.getMobRegistry().register((EntityLivingBase)new EntityMimic(ModCompat.jerApi.getWorld()), LightLevel.any, 10, ModLootTables.MIMIC_UNDERGROUND);
        ModCompat.jerApi.getDungeonRegistry().registerChest("dungeon.artifacts.underground_chest", ModLootTables.CHEST_UNDERGROUND);
    }
}

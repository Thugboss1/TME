// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.init;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.Potion;
import biomesoplenty.api.potion.BOPPotions;
import biomesoplenty.common.potion.PotionCurse;

public class ModPotions
{
    public static void init() {
        BOPPotions.curse = registerPotion("curse", new PotionCurse().func_76390_b("potion.curse"));
    }
    
    public static Potion registerPotion(final String name, final Potion potion) {
        final ResourceLocation location = new ResourceLocation("biomesoplenty", name);
        potion.setRegistryName(location);
        ForgeRegistries.POTIONS.register((IForgeRegistryEntry)potion);
        return potion;
    }
}

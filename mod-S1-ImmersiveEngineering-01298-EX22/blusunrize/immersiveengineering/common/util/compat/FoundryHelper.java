// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import blusunrize.immersiveengineering.common.util.IEPotions;
import net.minecraft.util.DamageSource;
import blusunrize.immersiveengineering.api.tool.ChemthrowerHandler;

public class FoundryHelper extends IECompatModule
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
        ChemthrowerHandler.registerEffect("liquidenderpearl", new ChemthrowerHandler.ChemthrowerEffect_RandomTeleport(null, 0.0f, 0.25f));
        ChemthrowerHandler.registerEffect("liquidredstone", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, IEPotions.conductive, 100, 1));
        ChemthrowerHandler.registerEffect("liquidglowstone", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, new PotionEffect[] { new PotionEffect(MobEffects.field_188423_x, 200, 0), new PotionEffect(MobEffects.field_76424_c, 200, 0), new PotionEffect(MobEffects.field_76430_j, 200, 0) }));
    }
    
    @Override
    public void postInit() {
    }
}

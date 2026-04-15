// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.generating;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.block.material.Material;
import vazkii.botania.common.Botania;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;

public class SubTileThermalily extends SubTileHydroangeas
{
    @Override
    public int getColor() {
        return 13646848;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.thermalily;
    }
    
    @Override
    public void doBurnParticles() {
        Botania.proxy.wispFX(this.supertile.func_174877_v().func_177958_n() + 0.55 + Math.random() * 0.2 - 0.1, this.supertile.func_174877_v().func_177956_o() + 0.9 + Math.random() * 0.2 - 0.1, this.supertile.func_174877_v().func_177952_p() + 0.5, 0.7f, 0.05f, 0.05f, (float)Math.random() / 6.0f, (float)(-Math.random()) / 60.0f);
    }
    
    @Override
    public Material getMaterialToSearchFor() {
        return Material.field_151587_i;
    }
    
    @Override
    public void playSound() {
        this.supertile.func_145831_w().func_184133_a((EntityPlayer)null, this.supertile.func_174877_v(), ModSounds.thermalily, SoundCategory.BLOCKS, 0.2f, 1.0f);
    }
    
    @Override
    public int getDelayBetweenPassiveGeneration() {
        return 1;
    }
    
    @Override
    public int getBurnTime() {
        return 900;
    }
    
    @Override
    public int getValueForPassiveGeneration() {
        return 20;
    }
    
    @Override
    public int getMaxMana() {
        return 500;
    }
    
    @Override
    public int getCooldown() {
        return 6000;
    }
    
    @Override
    public boolean isPassiveFlower() {
        return false;
    }
}

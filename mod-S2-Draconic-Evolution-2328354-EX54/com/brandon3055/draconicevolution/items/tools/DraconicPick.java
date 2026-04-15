// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items.tools;

import com.brandon3055.draconicevolution.utils.DETextures;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.brandon3055.brandonscore.lib.PairKV;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import java.util.Set;

public class DraconicPick extends WyvernPick
{
    public DraconicPick() {
        super(DraconicPick.PICKAXE_OVERRIDES);
        this.setHarvestLevel("pickaxe", 10);
    }
    
    @Override
    public double getBaseMinSpeedConfig() {
        return ToolStats.DRA_PICK_MINING_SPEED;
    }
    
    @Override
    public int getBaseMinAOEConfig() {
        return ToolStats.BASE_DRACONIC_MINING_AOE;
    }
    
    @Override
    public double getBaseAttackSpeedConfig() {
        return ToolStats.DRA_PICK_ATTACK_SPEED;
    }
    
    @Override
    public double getBaseAttackDamageConfig() {
        return ToolStats.DRA_PICK_ATTACK_DAMAGE;
    }
    
    @Override
    public void loadEnergyStats() {
        this.setEnergyStats(ToolStats.DRACONIC_BASE_CAPACITY, 8000000, 0);
    }
    
    @Override
    public int getMaxUpgradeLevel(final ItemStack stack, final String upgrade) {
        return 3;
    }
    
    @Override
    public int getToolTier(final ItemStack stack) {
        return 1;
    }
    
    @Override
    public PairKV<TextureAtlasSprite, ResourceLocation> getModels(final ItemStack stack) {
        return (PairKV<TextureAtlasSprite, ResourceLocation>)new PairKV((Object)DETextures.DRACONIC_PICKAXE, (Object)new ResourceLocation("draconicevolution", "models/item/tools/draconic_pickaxe.obj"));
    }
}

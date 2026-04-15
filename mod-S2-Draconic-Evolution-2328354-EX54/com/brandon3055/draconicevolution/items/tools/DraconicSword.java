// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items.tools;

import com.brandon3055.draconicevolution.utils.DETextures;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.brandon3055.brandonscore.lib.PairKV;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.draconicevolution.client.model.tool.ToolTransforms;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.Item;
import com.brandon3055.draconicevolution.client.model.tool.ToolOverrideList;
import com.brandon3055.brandonscore.registry.Feature;
import com.brandon3055.draconicevolution.api.itemupgrade.UpgradeHelper;
import net.minecraft.item.ItemStack;

public class DraconicSword extends WyvernSword
{
    @Override
    public double getBaseAttackSpeedConfig() {
        return ToolStats.DRA_SWORD_ATTACK_SPEED;
    }
    
    @Override
    public double getBaseAttackDamageConfig() {
        return ToolStats.DRA_SWORD_ATTACK_DAMAGE;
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
    public double getMaxWeaponAOE(final ItemStack stack) {
        final int level = UpgradeHelper.getUpgradeLevel(stack, "attackAOE");
        if (level == 0) {
            return 1.0;
        }
        if (level == 1) {
            return 2.0;
        }
        if (level == 2) {
            return 4.0;
        }
        if (level == 3) {
            return 6.0;
        }
        if (level == 4) {
            return 12.0;
        }
        return 0.0;
    }
    
    @Override
    public int getReaperLevel(final ItemStack stack) {
        return 2;
    }
    
    @Override
    public void registerRenderer(final Feature feature) {
        super.registerRenderer(feature);
        ToolOverrideList.putOverride((Item)this, DraconicSword::handleTransforms);
    }
    
    @SideOnly(Side.CLIENT)
    private static IModelState handleTransforms(final ItemCameraTransforms.TransformType transformType, final IModelState state) {
        return (IModelState)((transformType == ItemCameraTransforms.TransformType.FIXED || transformType == ItemCameraTransforms.TransformType.GROUND) ? ToolTransforms.DR_SWORD_STATE : state);
    }
    
    @Override
    public PairKV<TextureAtlasSprite, ResourceLocation> getModels(final ItemStack stack) {
        return (PairKV<TextureAtlasSprite, ResourceLocation>)new PairKV((Object)DETextures.DRACONIC_SWORD, (Object)new ResourceLocation("draconicevolution", "models/item/tools/draconic_sword.obj"));
    }
}

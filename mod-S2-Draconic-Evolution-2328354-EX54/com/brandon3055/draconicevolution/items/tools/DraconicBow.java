// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items.tools;

import com.brandon3055.draconicevolution.utils.DETextures;
import codechicken.lib.util.ItemNBTUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.brandon3055.brandonscore.lib.PairKV;
import com.brandon3055.draconicevolution.api.itemconfig.DoubleConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.BooleanConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import net.minecraft.item.ItemStack;

public class DraconicBow extends WyvernBow
{
    @Override
    public double getBaseAttackSpeedConfig() {
        return 0.0;
    }
    
    @Override
    public double getBaseAttackDamageConfig() {
        return 1.0;
    }
    
    @Override
    public void loadEnergyStats() {
        this.setEnergyStats(ToolStats.DRACONIC_BASE_CAPACITY, 8000000, 0);
    }
    
    @Override
    public ItemConfigFieldRegistry getFields(final ItemStack stack, final ItemConfigFieldRegistry registry) {
        registry.register(stack, new BooleanConfigField("bowFireArrow", false, "config.field.bowFireArrow.description"));
        registry.register(stack, new DoubleConfigField("bowShockPower", 0.0, 0.0, 4.0, "config.field.bowShockPower.description", IItemConfigField.EnumControlType.SLIDER));
        return super.getFields(stack, registry);
    }
    
    @Override
    public int getMaxZoomModifier(final ItemStack stack) {
        return ToolStats.BOW_DRACONIC_MAX_ZOOM;
    }
    
    @Override
    public int getToolTier(final ItemStack stack) {
        return 1;
    }
    
    @Override
    public int getMaxUpgradeLevel(final ItemStack stack, final String upgrade) {
        return 3;
    }
    
    @Override
    public int getReaperLevel(final ItemStack stack) {
        return 2;
    }
    
    @Override
    public PairKV<TextureAtlasSprite, ResourceLocation> getModels(final ItemStack stack) {
        final byte pull = ItemNBTUtils.getByte(stack, "render:bow_pull");
        return (PairKV<TextureAtlasSprite, ResourceLocation>)new PairKV((Object)DETextures.DRACONIC_BOW[pull], (Object)new ResourceLocation("draconicevolution", String.format("models/item/tools/draconic_bow0%s.obj", pull)));
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.client.render.item;

import codechicken.lib.render.state.GlStateTracker;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.foxmcloud.draconicadditions.DAFeatures;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import codechicken.lib.util.TransformUtils;
import net.minecraftforge.common.model.IModelState;
import net.foxmcloud.draconicadditions.client.render.tile.RenderTileChaosStabilizerCore;
import codechicken.lib.render.item.IItemRenderer;

public class RenderItemChaosStabilizerCore implements IItemRenderer
{
    private static RenderTileChaosStabilizerCore coreRenderer;
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    public IModelState getTransforms() {
        return (IModelState)TransformUtils.DEFAULT_BLOCK;
    }
    
    public void renderItem(final ItemStack item, final ItemCameraTransforms.TransformType transformType) {
        if (item.func_77973_b().equals(Item.func_150898_a((Block)DAFeatures.chaosStabilizerCore))) {
            GlStateManager.func_179094_E();
            GlStateTracker.pushState();
            RenderItemChaosStabilizerCore.coreRenderer.renderItem();
            GlStateTracker.popState();
            GlStateManager.func_179121_F();
        }
    }
    
    static {
        RenderItemChaosStabilizerCore.coreRenderer = new RenderTileChaosStabilizerCore();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.item;

import com.brandon3055.draconicevolution.client.render.tile.RenderTileReactorComponent;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.client.Minecraft;
import codechicken.lib.render.state.GlStateTracker;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import codechicken.lib.util.TransformUtils;
import net.minecraftforge.common.model.IModelState;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileReactorCore;
import codechicken.lib.render.item.IItemRenderer;

public class RenderItemReactorComponent implements IItemRenderer
{
    private static RenderTileReactorCore coreRenderer;
    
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
        final boolean isCore = item.func_77973_b() == Item.func_150898_a((Block)DEFeatures.reactorCore);
        final boolean isStabilizer = !isCore && item.func_77952_i() == 0;
        GlStateManager.func_179094_E();
        GlStateTracker.pushState();
        if (isCore) {
            RenderItemReactorComponent.coreRenderer.renderItem();
        }
        else if (isStabilizer) {
            GlStateManager.func_179137_b(0.5, 0.5, 0.5);
            final float partial = Minecraft.func_71410_x().func_184121_ak();
            RenderTileReactorComponent.renderStabilizer(ClientEventHandler.elapsedTicks + partial, (ClientEventHandler.elapsedTicks + partial) * 0.6f, 1.0f, 0.0f, true, -1);
        }
        else {
            GlStateManager.func_179137_b(0.5, 0.5, 0.5);
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            RenderTileReactorComponent.renderInjector(1.0f, 0.0f, true, -1);
        }
        GlStateTracker.popState();
        GlStateManager.func_179121_F();
    }
    
    static {
        RenderItemReactorComponent.coreRenderer = new RenderTileReactorCore();
    }
}

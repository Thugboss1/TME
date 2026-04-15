// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.items;

import java.util.HashMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import java.util.Map;

public interface IRenderAwareItem
{
    public static final Map<Item, IRenderAwareItem> overrides = new HashMap<Item, IRenderAwareItem>();
    
    default void overrideRenderAwareness(final Block block, final IRenderAwareItem aware) {
        overrideRenderAwareness(Item.func_150898_a(block), aware);
    }
    
    default void appendRenderAwareness(final Block block, final IRenderAwareItem aware) {
        appendRenderAwareness(Item.func_150898_a(block), aware);
    }
    
    default void overrideRenderAwareness(final Item item, final IRenderAwareItem aware) {
        IRenderAwareItem.overrides.put(item, aware);
    }
    
    default void appendRenderAwareness(final Item item, final IRenderAwareItem aware) {
        IRenderAwareItem.overrides.put(item, IRenderAwareItem.overrides.computeIfAbsent(item, i -> aware).and(aware));
    }
    
    default IRenderAwareItem get(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return null;
        }
        final Item it = stack.func_77973_b();
        if (IRenderAwareItem.overrides.containsKey(it)) {
            return IRenderAwareItem.overrides.get(it);
        }
        if (it instanceof IRenderAwareItem) {
            return (IRenderAwareItem)it;
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    default void preRenderInGUI(final ItemStack stack, final int x, final int y, final IBakedModel model) {
    }
    
    @SideOnly(Side.CLIENT)
    default void postRenderInGUI(final ItemStack stack, final int x, final int y, final IBakedModel model) {
    }
    
    default IRenderAwareItem and(final IRenderAwareItem secondary) {
        final IRenderAwareItem primary = this;
        if (primary == secondary) {
            return primary;
        }
        return new IRenderAwareItem() {
            @Override
            public void preRenderInGUI(final ItemStack stack, final int x, final int y, final IBakedModel model) {
                primary.preRenderInGUI(stack, x, y, model);
                secondary.preRenderInGUI(stack, x, y, model);
            }
            
            @Override
            public void postRenderInGUI(final ItemStack stack, final int x, final int y, final IBakedModel model) {
                primary.postRenderInGUI(stack, x, y, model);
                secondary.postRenderInGUI(stack, x, y, model);
            }
        };
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.item;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;

@SideOnly(Side.CLIENT)
public class TileEntityItemStackRendererHC extends TileEntityItemStackRenderer
{
    private final TileEntityItemStackRenderer parent;
    
    public TileEntityItemStackRendererHC() {
        this.parent = TileEntityItemStackRendererHC.field_147719_a;
        TileEntityItemStackRendererHC.field_147719_a = this;
    }
    
    public void func_179022_a(final ItemStack itemStackIn) {
        if (itemStackIn.func_190926_b() || !ItemRenderingHandler.INSTANCE.canRender(itemStackIn.func_77973_b())) {
            this.parent.func_179022_a(itemStackIn);
        }
    }
}

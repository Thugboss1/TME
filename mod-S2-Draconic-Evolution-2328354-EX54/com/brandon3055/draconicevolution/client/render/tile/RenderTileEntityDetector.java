// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.init.Items;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import codechicken.lib.render.CCModel;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEntityDetector;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTileEntityDetector extends TESRBase<TileEntityDetector>
{
    private static CCModel model;
    private ItemStack eye;
    private ItemStack skull;
    
    public RenderTileEntityDetector() {
        this.eye = ItemStack.field_190927_a;
        this.skull = ItemStack.field_190927_a;
    }
    
    public void render(final TileEntityDetector te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 0.73, z + 0.5);
        final double scale = te.isAdvanced() ? 0.5 : 0.35;
        GlStateManager.func_179139_a(scale, scale, scale);
        final float h = te.lthRot + (te.hRot - te.lthRot) * partialTicks;
        GlStateManager.func_179114_b(-h * 57.295776f - 90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-te.yRot * 57.295776f + 90.0f, 1.0f, 0.0f, 0.0f);
        this.renderItem(this.getRenderStack(te.isAdvanced()));
        GlStateManager.func_179121_F();
    }
    
    private ItemStack getRenderStack(final boolean advanced) {
        if (advanced) {
            if (this.skull.func_190926_b()) {
                this.skull = new ItemStack(Items.field_151144_bL, 1, 1);
            }
            return this.skull;
        }
        if (this.eye.func_190926_b()) {
            this.eye = new ItemStack(Items.field_151061_bv);
        }
        return this.eye;
    }
}

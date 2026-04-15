// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.tesr;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import org.lwjgl.opengl.GL11;
import net.minecraft.util.ResourceLocation;
import java.util.Random;
import com.zeitheron.hammercore.annotations.AtTESR;
import com.zeitheron.hammercore.tile.TileLyingItem;

@AtTESR(TileLyingItem.class)
public class TESRLyingItem extends TESR<TileLyingItem>
{
    private static final Random rand;
    
    @Override
    public void renderTileEntityAt(final TileLyingItem te, final double x, final double y, final double z, final float partialTicks, final ResourceLocation destroyStage, final float alpha) {
        final ItemStack stack = te.lying.get();
        final double oos = 0.16666666666666666;
        GL11.glPushMatrix();
        GL11.glTranslated(x + oos, y, z + oos);
        TESRLyingItem.rand.setSeed(te.func_174877_v().func_177986_g() + te.lying.get().func_77973_b().getRegistryName().toString().hashCode() - te.lying.get().func_77952_i());
        GL11.glTranslated(TESRLyingItem.rand.nextFloat() * (1.0 - oos * 2.0), 0.0, TESRLyingItem.rand.nextFloat() * (1.0 - oos * 2.0));
        GL11.glTranslated(0.0625, 0.0, 0.0625);
        GL11.glRotated(TESRLyingItem.rand.nextDouble() * 360.0, 0.0, 1.0, 0.0);
        GL11.glTranslated(-0.0625, 0.0, -0.0625);
        GL11.glRotated(90.0, 1.0, 0.0, 0.0);
        this.mc.func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.GROUND);
        GL11.glPopMatrix();
    }
    
    static {
        rand = new Random();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.annotations.AtTESR;
import com.zeitheron.thaumicadditions.tiles.TileEssentiaSink;
import com.zeitheron.hammercore.client.render.tesr.TESR;

@AtTESR(TileEssentiaSink.class)
public class TESREssentiaSink extends TESR<TileEssentiaSink>
{
    public void renderTileEntityAt(final TileEssentiaSink te, final double x, final double y, final double z, final float partialTicks, final ResourceLocation destroyStage, final float alpha) {
        final ItemStack stack = te.inventory.func_70301_a(0);
    }
}

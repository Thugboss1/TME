// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.tileentity;

import net.minecraft.tileentity.TileEntity;
import mekanism.client.render.MekanismRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityGasTank;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class RenderGasTank extends TileEntitySpecialRenderer<TileEntityGasTank>
{
    public void render(final TileEntityGasTank tileEntity, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        MekanismRenderer.machineRenderer().func_192841_a(tileEntity, x, y, z, partialTick, destroyStage, alpha);
    }
}

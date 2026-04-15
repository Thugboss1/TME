// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.transmitter;

import net.minecraft.tileentity.TileEntity;
import mekanism.common.ColourRGBA;
import mekanism.common.tile.transmitter.TileEntityTransmitter;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.BufferBuilder;
import mekanism.common.config.MekanismConfig;
import mekanism.common.tile.transmitter.TileEntityUniversalCable;

public class RenderUniversalCable extends RenderTransmitterSimple<TileEntityUniversalCable>
{
    public void render(final TileEntityUniversalCable cable, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        if (!MekanismConfig.current().client.opaqueTransmitters.val() && cable.currentPower != 0.0) {
            this.render(cable, x, y, z, 15);
        }
    }
    
    @Override
    protected void renderSide(final BufferBuilder renderer, final EnumFacing side, final TileEntityUniversalCable cable) {
        this.func_147499_a(TextureMap.field_110575_b);
        this.renderTransparency(renderer, MekanismRenderer.energyIcon, this.getModelForSide(cable, side), new ColourRGBA(1.0, 1.0, 1.0, cable.currentPower));
    }
}

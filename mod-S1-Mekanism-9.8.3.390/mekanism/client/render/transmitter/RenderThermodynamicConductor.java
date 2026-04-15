// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.transmitter;

import net.minecraft.tileentity.TileEntity;
import mekanism.common.ColourRGBA;
import mekanism.client.render.ColourTemperature;
import mekanism.common.tile.transmitter.TileEntityTransmitter;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.BufferBuilder;
import mekanism.common.config.MekanismConfig;
import mekanism.common.tile.transmitter.TileEntityThermodynamicConductor;

public class RenderThermodynamicConductor extends RenderTransmitterSimple<TileEntityThermodynamicConductor>
{
    public void render(final TileEntityThermodynamicConductor transmitter, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        if (!MekanismConfig.current().client.opaqueTransmitters.val()) {
            this.render(transmitter, x, y, z, 15);
        }
    }
    
    public void renderSide(final BufferBuilder renderer, final EnumFacing side, final TileEntityThermodynamicConductor cable) {
        this.func_147499_a(TextureMap.field_110575_b);
        this.renderTransparency(renderer, MekanismRenderer.heatIcon, this.getModelForSide(cable, side), ColourTemperature.fromTemperature(cable.temperature, cable.getBaseColour()));
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.transmitter;

import net.minecraft.tileentity.TileEntity;
import mekanism.api.gas.Gas;
import mekanism.common.tile.transmitter.TileEntityTransmitter;
import mekanism.common.ColourRGBA;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.BufferBuilder;
import mekanism.api.gas.GasStack;
import mekanism.api.gas.IGasHandler;
import mekanism.common.transmitters.TransmitterImpl;
import mekanism.common.transmitters.grid.GasNetwork;
import mekanism.common.config.MekanismConfig;
import mekanism.common.tile.transmitter.TileEntityPressurizedTube;

public class RenderPressurizedTube extends RenderTransmitterSimple<TileEntityPressurizedTube>
{
    public void render(final TileEntityPressurizedTube tube, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        if (!MekanismConfig.current().client.opaqueTransmitters.val()) {
            final TransmitterImpl<IGasHandler, GasNetwork, GasStack> transmitter = tube.getTransmitter();
            if (transmitter.hasTransmitterNetwork() && transmitter.getTransmitterNetwork().refGas != null && transmitter.getTransmitterNetwork().gasScale != 0.0f) {
                this.render(tube, x, y, z, 0);
            }
        }
    }
    
    @Override
    protected void renderSide(final BufferBuilder renderer, final EnumFacing side, final TileEntityPressurizedTube tube) {
        this.func_147499_a(TextureMap.field_110575_b);
        final Gas gas = tube.getTransmitter().getTransmitterNetwork().refGas;
        final ColourRGBA c = new ColourRGBA(1.0, 1.0, 1.0, tube.currentScale);
        c.setRGBFromInt(gas.getTint());
        this.renderTransparency(renderer, gas.getSprite(), this.getModelForSide(tube, side), c);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element.gauge;

import mekanism.common.util.LangUtils;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import mekanism.api.transmitters.TransmissionType;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fluids.FluidTank;
import net.minecraftforge.fluids.FluidStack;

@SideOnly(Side.CLIENT)
public class GuiFluidGauge extends GuiTankGauge<FluidStack, FluidTank>
{
    public GuiFluidGauge(final IFluidInfoHandler handler, final Type type, final IGuiWrapper gui, final ResourceLocation def, final int x, final int y) {
        super(type, gui, def, x, y, handler);
    }
    
    public static GuiFluidGauge getDummy(final Type type, final IGuiWrapper gui, final ResourceLocation def, final int x, final int y) {
        final GuiFluidGauge gauge = new GuiFluidGauge(null, type, gui, def, x, y);
        gauge.dummy = true;
        return gauge;
    }
    
    @Override
    public TransmissionType getTransmission() {
        return TransmissionType.FLUID;
    }
    
    @Override
    public int getScaledLevel() {
        if (this.dummy) {
            return this.height - 2;
        }
        if (((FluidTank)this.infoHandler.getTank()).getFluid() == null || ((FluidTank)this.infoHandler.getTank()).getCapacity() == 0) {
            return 0;
        }
        if (((FluidTank)this.infoHandler.getTank()).getFluidAmount() == Integer.MAX_VALUE) {
            return this.height - 2;
        }
        return ((FluidTank)this.infoHandler.getTank()).getFluidAmount() * (this.height - 2) / ((FluidTank)this.infoHandler.getTank()).getCapacity();
    }
    
    @Override
    public TextureAtlasSprite getIcon() {
        if (this.dummy) {
            return MekanismRenderer.getFluidTexture((FluidStack)this.dummyType, MekanismRenderer.FluidType.STILL);
        }
        final FluidStack fluid = ((FluidTank)this.infoHandler.getTank()).getFluid();
        return MekanismRenderer.getFluidTexture((fluid == null) ? ((FluidStack)this.dummyType) : fluid, MekanismRenderer.FluidType.STILL);
    }
    
    @Override
    public String getTooltipText() {
        if (this.dummy) {
            return ((FluidStack)this.dummyType).getLocalizedName();
        }
        final FluidTank tank = (FluidTank)this.infoHandler.getTank();
        final String amountStr = (tank.getFluidAmount() == Integer.MAX_VALUE) ? LangUtils.localize("gui.infinite") : (tank.getFluidAmount() + " mB");
        return (tank.getFluid() != null) ? (LangUtils.localizeFluidStack(tank.getFluid()) + ": " + amountStr) : LangUtils.localize("gui.empty");
    }
    
    @Override
    protected void applyRenderColor() {
        MekanismRenderer.color(this.dummy ? ((FluidStack)this.dummyType) : ((FluidTank)this.infoHandler.getTank()).getFluid());
    }
    
    public interface IFluidInfoHandler extends ITankInfoHandler<FluidTank>
    {
    }
}

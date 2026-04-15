// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.gui.component.impl;

import net.minecraft.client.resources.I18n;
import java.util.Arrays;
import net.minecraft.util.text.TextFormatting;
import io.github.phantamanta44.libnine.util.render.FluidRenderUtils;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraftforge.fluids.FluidTankInfo;
import java.util.function.Supplier;
import io.github.phantamanta44.libnine.client.gui.component.GuiComponent;

public class GuiComponentFluidTank extends GuiComponent
{
    private final Supplier<FluidTankInfo> tankGetter;
    
    public GuiComponentFluidTank(final int x, final int y, final int width, final int height, final Supplier<FluidTankInfo> tankGetter) {
        super(x, y, width, height);
        this.tankGetter = tankGetter;
    }
    
    public GuiComponentFluidTank(final int x, final int y, final int width, final int height, final IFluidTank tank) {
        this(x, y, width, height, tank::getInfo);
    }
    
    @Override
    public void render(final float partialTicks, final int mX, final int mY, final boolean mouseOver) {
        final FluidTankInfo tank = this.tankGetter.get();
        if (tank.fluid != null && tank.fluid.amount > 0) {
            FluidRenderUtils.renderFluidIntoGuiCleanly(this.x, this.y, 16, 16, tank.fluid, tank.capacity);
        }
    }
    
    @Override
    public void renderTooltip(final float partialTicks, final int mX, final int mY) {
        final FluidTankInfo tank = this.tankGetter.get();
        if (tank.fluid != null && tank.fluid.amount > 0) {
            this.drawTooltip(Arrays.asList(tank.fluid.getLocalizedName(), TextFormatting.GRAY + String.format("%,d / %,d mB", tank.fluid.amount, tank.capacity)), mX, mY);
        }
        else {
            this.drawTooltip(Arrays.asList(I18n.func_135052_a("libnine.info.empty", new Object[0]), TextFormatting.GRAY + String.format("0 / %,d mB", tank.capacity)), mX, mY);
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.tileentity;

import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import mekanism.common.content.tank.SynchronizedTankData;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import mekanism.client.render.FluidRenderer;
import mekanism.common.content.boiler.SynchronizedBoilerData;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityBoilerCasing;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class RenderThermoelectricBoiler extends TileEntitySpecialRenderer<TileEntityBoilerCasing>
{
    private FluidStack STEAM;
    private FluidStack WATER;
    
    public RenderThermoelectricBoiler() {
        this.STEAM = new FluidStack(FluidRegistry.getFluid("steam"), 1);
        this.WATER = new FluidStack(FluidRegistry.WATER, 1);
    }
    
    public void render(final TileEntityBoilerCasing tileEntity, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        if (tileEntity.clientHasStructure && tileEntity.isRendering && tileEntity.structure != null && ((SynchronizedBoilerData)tileEntity.structure).renderLocation != null && ((SynchronizedBoilerData)tileEntity.structure).upperRenderLocation != null) {
            final FluidStack waterStored = ((SynchronizedBoilerData)tileEntity.structure).waterStored;
            boolean glChanged = false;
            if (waterStored != null && waterStored.amount != 0) {
                final FluidRenderer.RenderData data = new FluidRenderer.RenderData();
                data.location = ((SynchronizedBoilerData)tileEntity.structure).renderLocation;
                data.height = ((SynchronizedBoilerData)tileEntity.structure).upperRenderLocation.y - 1 - ((SynchronizedBoilerData)tileEntity.structure).renderLocation.y;
                data.length = ((SynchronizedBoilerData)tileEntity.structure).volLength;
                data.width = ((SynchronizedBoilerData)tileEntity.structure).volWidth;
                data.fluidType = this.WATER;
                if (data.height >= 1 && waterStored.getFluid() != null) {
                    this.func_147499_a(TextureMap.field_110575_b);
                    GlStateManager.func_179094_E();
                    glChanged = this.makeGLChanges(glChanged);
                    FluidRenderer.translateToOrigin(data.location);
                    final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow(waterStored);
                    MekanismRenderer.color(waterStored, waterStored.amount / (float)tileEntity.clientWaterCapacity);
                    if (waterStored.getFluid().isGaseous(waterStored)) {
                        FluidRenderer.getTankDisplay(data).render();
                    }
                    else {
                        FluidRenderer.getTankDisplay(data, tileEntity.prevWaterScale).render();
                    }
                    MekanismRenderer.resetColor();
                    MekanismRenderer.disableGlow(glowInfo);
                    GlStateManager.func_179121_F();
                    for (final SynchronizedTankData.ValveData valveData : tileEntity.valveViewing) {
                        GlStateManager.func_179094_E();
                        FluidRenderer.translateToOrigin(valveData.location);
                        final MekanismRenderer.GlowInfo valveGlowInfo = MekanismRenderer.enableGlow(waterStored);
                        FluidRenderer.getValveDisplay(FluidRenderer.ValveRenderData.get(data, valveData)).render();
                        MekanismRenderer.disableGlow(valveGlowInfo);
                        GlStateManager.func_179121_F();
                    }
                }
            }
            if (((SynchronizedBoilerData)tileEntity.structure).steamStored != null && ((SynchronizedBoilerData)tileEntity.structure).steamStored.amount > 0) {
                final FluidRenderer.RenderData data = new FluidRenderer.RenderData();
                data.location = ((SynchronizedBoilerData)tileEntity.structure).upperRenderLocation;
                data.height = ((SynchronizedBoilerData)tileEntity.structure).renderLocation.y + ((SynchronizedBoilerData)tileEntity.structure).volHeight - 2 - ((SynchronizedBoilerData)tileEntity.structure).upperRenderLocation.y;
                data.length = ((SynchronizedBoilerData)tileEntity.structure).volLength;
                data.width = ((SynchronizedBoilerData)tileEntity.structure).volWidth;
                data.fluidType = this.STEAM;
                if (data.height >= 1 && ((SynchronizedBoilerData)tileEntity.structure).steamStored.getFluid() != null) {
                    this.func_147499_a(TextureMap.field_110575_b);
                    GlStateManager.func_179094_E();
                    glChanged = this.makeGLChanges(glChanged);
                    FluidRenderer.translateToOrigin(data.location);
                    final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow(((SynchronizedBoilerData)tileEntity.structure).steamStored);
                    final MekanismRenderer.DisplayInteger display = FluidRenderer.getTankDisplay(data);
                    MekanismRenderer.color(((SynchronizedBoilerData)tileEntity.structure).steamStored, ((SynchronizedBoilerData)tileEntity.structure).steamStored.amount / (float)tileEntity.clientSteamCapacity);
                    display.render();
                    MekanismRenderer.resetColor();
                    MekanismRenderer.disableGlow(glowInfo);
                    GlStateManager.func_179121_F();
                }
            }
            if (glChanged) {
                this.func_190053_a(false);
                GlStateManager.func_179145_e();
                GlStateManager.func_179084_k();
                GlStateManager.func_179129_p();
            }
        }
    }
    
    private boolean makeGLChanges(final boolean glChanged) {
        if (!glChanged) {
            GlStateManager.func_179089_o();
            GlStateManager.func_179147_l();
            GlStateManager.func_179140_f();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            this.func_190053_a(true);
        }
        return true;
    }
}

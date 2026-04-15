// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.tileentity;

import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import mekanism.client.render.FluidRenderer;
import mekanism.common.content.tank.SynchronizedTankData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityDynamicTank;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class RenderDynamicTank extends TileEntitySpecialRenderer<TileEntityDynamicTank>
{
    public void render(final TileEntityDynamicTank tileEntity, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        if (tileEntity.clientHasStructure && tileEntity.isRendering && tileEntity.structure != null && ((SynchronizedTankData)tileEntity.structure).fluidStored != null && ((SynchronizedTankData)tileEntity.structure).fluidStored.amount != 0) {
            final FluidRenderer.RenderData data = new FluidRenderer.RenderData();
            data.location = ((SynchronizedTankData)tileEntity.structure).renderLocation;
            data.height = ((SynchronizedTankData)tileEntity.structure).volHeight - 2;
            data.length = ((SynchronizedTankData)tileEntity.structure).volLength;
            data.width = ((SynchronizedTankData)tileEntity.structure).volWidth;
            data.fluidType = ((SynchronizedTankData)tileEntity.structure).fluidStored;
            if (data.location != null && data.height >= 1) {
                this.func_147499_a(TextureMap.field_110575_b);
                GlStateManager.func_179094_E();
                GlStateManager.func_179089_o();
                GlStateManager.func_179147_l();
                GlStateManager.func_179140_f();
                GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                this.func_190053_a(true);
                FluidRenderer.translateToOrigin(data.location);
                final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow(data.fluidType);
                MekanismRenderer.color(data.fluidType, data.fluidType.amount / (float)tileEntity.clientCapacity);
                if (data.fluidType.getFluid().isGaseous(data.fluidType)) {
                    FluidRenderer.getTankDisplay(data).render();
                }
                else {
                    FluidRenderer.getTankDisplay(data, tileEntity.prevScale).render();
                }
                MekanismRenderer.resetColor();
                MekanismRenderer.disableGlow(glowInfo);
                GlStateManager.func_179121_F();
                for (final SynchronizedTankData.ValveData valveData : tileEntity.valveViewing) {
                    GlStateManager.func_179094_E();
                    FluidRenderer.translateToOrigin(valveData.location);
                    final MekanismRenderer.GlowInfo valveGlowInfo = MekanismRenderer.enableGlow(data.fluidType);
                    MekanismRenderer.color(data.fluidType);
                    FluidRenderer.getValveDisplay(FluidRenderer.ValveRenderData.get(data, valveData)).render();
                    MekanismRenderer.disableGlow(valveGlowInfo);
                    GlStateManager.func_179121_F();
                }
                MekanismRenderer.resetColor();
                this.func_190053_a(false);
                GlStateManager.func_179145_e();
                GlStateManager.func_179084_k();
                GlStateManager.func_179129_p();
            }
        }
    }
}

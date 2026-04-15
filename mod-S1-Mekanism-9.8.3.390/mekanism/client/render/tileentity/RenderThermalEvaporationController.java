// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.tileentity;

import net.minecraft.tileentity.TileEntity;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import mekanism.client.render.FluidRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityThermalEvaporationController;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class RenderThermalEvaporationController extends TileEntitySpecialRenderer<TileEntityThermalEvaporationController>
{
    public void render(final TileEntityThermalEvaporationController tileEntity, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        if (tileEntity.structured && tileEntity.inputTank.getFluid() != null && tileEntity.height - 2 >= 1 && tileEntity.inputTank.getFluidAmount() > 0) {
            final FluidRenderer.RenderData data = new FluidRenderer.RenderData();
            data.location = tileEntity.getRenderLocation();
            data.height = tileEntity.height - 2;
            data.length = 2;
            data.width = 2;
            data.fluidType = tileEntity.inputTank.getFluid();
            this.func_147499_a(TextureMap.field_110575_b);
            GlStateManager.func_179094_E();
            GlStateManager.func_179089_o();
            GlStateManager.func_179147_l();
            GlStateManager.func_179140_f();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            this.func_190053_a(true);
            FluidRenderer.translateToOrigin(data.location);
            final float fluidScale = tileEntity.inputTank.getFluidAmount() / (float)tileEntity.getMaxFluid();
            final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow(data.fluidType);
            MekanismRenderer.color(data.fluidType, fluidScale);
            if (data.fluidType.getFluid().isGaseous(data.fluidType)) {
                FluidRenderer.getTankDisplay(data).render();
            }
            else {
                FluidRenderer.getTankDisplay(data, Math.min(1.0f, fluidScale)).render();
            }
            MekanismRenderer.resetColor();
            MekanismRenderer.disableGlow(glowInfo);
            this.func_190053_a(false);
            GlStateManager.func_179145_e();
            GlStateManager.func_179084_k();
            GlStateManager.func_179129_p();
            GlStateManager.func_179121_F();
        }
    }
}

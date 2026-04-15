// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.render;

import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import mekanism.client.render.FluidRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import mekanism.generators.common.tile.turbine.TileEntityTurbineRotor;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import mekanism.generators.common.content.turbine.SynchronizedTurbineData;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.generators.common.tile.turbine.TileEntityTurbineCasing;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class RenderIndustrialTurbine extends TileEntitySpecialRenderer<TileEntityTurbineCasing>
{
    private FluidStack STEAM;
    
    public RenderIndustrialTurbine() {
        this.STEAM = new FluidStack(FluidRegistry.getFluid("steam"), 1);
    }
    
    public void render(final TileEntityTurbineCasing tileEntity, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        this.renderAModelAt(tileEntity, x, y, z, partialTick, destroyStage);
    }
    
    public void renderAModelAt(final TileEntityTurbineCasing tileEntity, final double x, final double y, final double z, final float partialTick, final int destroyStage) {
        if (tileEntity.clientHasStructure && tileEntity.isRendering && tileEntity.structure != null && ((SynchronizedTurbineData)tileEntity.structure).complex != null) {
            RenderTurbineRotor.internalRender = true;
            Coord4D coord = ((SynchronizedTurbineData)tileEntity.structure).complex;
            while (true) {
                coord = coord.offset(EnumFacing.DOWN);
                final TileEntity tile = coord.getTileEntity((IBlockAccess)tileEntity.func_145831_w());
                if (!(tile instanceof TileEntityTurbineRotor)) {
                    break;
                }
                TileEntityRendererDispatcher.field_147556_a.func_180546_a(tile, partialTick, destroyStage);
            }
            RenderTurbineRotor.internalRender = false;
            if (((SynchronizedTurbineData)tileEntity.structure).fluidStored != null && ((SynchronizedTurbineData)tileEntity.structure).fluidStored.amount != 0 && ((SynchronizedTurbineData)tileEntity.structure).volLength > 0) {
                final FluidRenderer.RenderData data = new FluidRenderer.RenderData();
                data.location = ((SynchronizedTurbineData)tileEntity.structure).renderLocation;
                data.height = ((SynchronizedTurbineData)tileEntity.structure).lowerVolume / (((SynchronizedTurbineData)tileEntity.structure).volLength * ((SynchronizedTurbineData)tileEntity.structure).volWidth);
                data.length = ((SynchronizedTurbineData)tileEntity.structure).volLength;
                data.width = ((SynchronizedTurbineData)tileEntity.structure).volWidth;
                data.fluidType = this.STEAM;
                this.func_147499_a(TextureMap.field_110575_b);
                if (data.location != null && data.height >= 1 && ((SynchronizedTurbineData)tileEntity.structure).fluidStored.getFluid() != null) {
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179089_o();
                    GlStateManager.func_179147_l();
                    GlStateManager.func_179140_f();
                    GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                    FluidRenderer.translateToOrigin(data.location);
                    final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow(((SynchronizedTurbineData)tileEntity.structure).fluidStored);
                    MekanismRenderer.color(((SynchronizedTurbineData)tileEntity.structure).fluidStored, ((SynchronizedTurbineData)tileEntity.structure).fluidStored.amount / (float)((SynchronizedTurbineData)tileEntity.structure).getFluidCapacity());
                    FluidRenderer.getTankDisplay(data).render();
                    MekanismRenderer.resetColor();
                    MekanismRenderer.disableGlow(glowInfo);
                    GlStateManager.func_179145_e();
                    GlStateManager.func_179084_k();
                    GlStateManager.func_179129_p();
                    GlStateManager.func_179121_F();
                }
            }
        }
    }
}

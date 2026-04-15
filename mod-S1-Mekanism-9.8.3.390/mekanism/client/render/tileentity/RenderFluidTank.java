// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.tileentity;

import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.init.Blocks;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.common.tier.FluidTankTier;
import net.minecraftforge.fluids.FluidStack;
import mekanism.client.render.MekanismRenderer;
import mekanism.client.render.FluidRenderMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityFluidTank;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class RenderFluidTank extends TileEntitySpecialRenderer<TileEntityFluidTank>
{
    public static final RenderFluidTank INSTANCE;
    private static FluidRenderMap<MekanismRenderer.DisplayInteger[]> cachedCenterFluids;
    private static FluidRenderMap<MekanismRenderer.DisplayInteger[]> cachedValveFluids;
    private static int stages;
    
    public static void resetDisplayInts() {
        RenderFluidTank.cachedCenterFluids.clear();
        RenderFluidTank.cachedValveFluids.clear();
    }
    
    public void render(final TileEntityFluidTank tileEntity, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        final FluidStack fluid = tileEntity.fluidTank.getFluid();
        this.render(tileEntity.tier, fluid, tileEntity.prevScale, tileEntity.isActive, (tileEntity.valve > 0) ? tileEntity.valveFluid : null, x, y, z);
    }
    
    public void render(final FluidTankTier tier, final FluidStack fluid, float fluidScale, final boolean active, final FluidStack valveFluid, final double x, final double y, final double z) {
        boolean glChanged = false;
        if (fluid != null && fluidScale > 0.0f) {
            GlStateManager.func_179094_E();
            glChanged = this.enableGL();
            this.func_147499_a(TextureMap.field_110575_b);
            GlStateManager.func_179109_b((float)x, (float)y, (float)z);
            final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow(fluid);
            final MekanismRenderer.DisplayInteger[] displayList = this.getListAndRender(fluid);
            if (tier == FluidTankTier.CREATIVE) {
                fluidScale = 1.0f;
            }
            MekanismRenderer.color(fluid, fluidScale);
            if (fluid.getFluid().isGaseous(fluid)) {
                displayList[RenderFluidTank.stages - 1].render();
            }
            else {
                displayList[Math.min(RenderFluidTank.stages - 1, (int)(fluidScale * (RenderFluidTank.stages - 1.0f)))].render();
            }
            MekanismRenderer.resetColor();
            MekanismRenderer.disableGlow(glowInfo);
            GlStateManager.func_179121_F();
        }
        if (valveFluid != null && !valveFluid.getFluid().isGaseous(valveFluid)) {
            GlStateManager.func_179094_E();
            glChanged = this.enableGL();
            this.func_147499_a(TextureMap.field_110575_b);
            GlStateManager.func_179109_b((float)x, (float)y, (float)z);
            final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow(valveFluid);
            MekanismRenderer.color(valveFluid);
            final MekanismRenderer.DisplayInteger[] valveList = this.getValveRender(valveFluid);
            valveList[Math.min(RenderFluidTank.stages - 1, (int)(fluidScale * (RenderFluidTank.stages - 1.0f)))].render();
            MekanismRenderer.resetColor();
            MekanismRenderer.disableGlow(glowInfo);
            GlStateManager.func_179121_F();
        }
        if (glChanged) {
            GlStateManager.func_179084_k();
            GlStateManager.func_179141_d();
            GlStateManager.func_179145_e();
            GlStateManager.func_179129_p();
        }
    }
    
    private boolean enableGL() {
        GlStateManager.func_179089_o();
        GlStateManager.func_179140_f();
        GlStateManager.func_179103_j(7425);
        GlStateManager.func_179118_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        return true;
    }
    
    private MekanismRenderer.DisplayInteger[] getValveRender(final FluidStack fluid) {
        if (RenderFluidTank.cachedValveFluids.containsKey((Object)fluid)) {
            return (MekanismRenderer.DisplayInteger[])RenderFluidTank.cachedValveFluids.get((Object)fluid);
        }
        final MekanismRenderer.Model3D toReturn = new MekanismRenderer.Model3D();
        toReturn.baseBlock = (Block)Blocks.field_150355_j;
        MekanismRenderer.prepFlowing(toReturn, fluid);
        final MekanismRenderer.DisplayInteger[] displays = new MekanismRenderer.DisplayInteger[RenderFluidTank.stages];
        RenderFluidTank.cachedValveFluids.put((Object)fluid, (Object)displays);
        for (int i = 0; i < RenderFluidTank.stages; ++i) {
            displays[i] = MekanismRenderer.DisplayInteger.createAndStart();
            if (fluid.getFluid().getStill(fluid) != null) {
                toReturn.minX = 0.3225;
                toReturn.minY = 0.0625 + i / (float)RenderFluidTank.stages * 0.875;
                toReturn.minZ = 0.3225;
                toReturn.maxX = 0.6775;
                toReturn.maxY = 0.9275;
                toReturn.maxZ = 0.6775;
                MekanismRenderer.renderObject(toReturn);
            }
            MekanismRenderer.DisplayInteger.endList();
        }
        return displays;
    }
    
    private MekanismRenderer.DisplayInteger[] getListAndRender(final FluidStack fluid) {
        if (RenderFluidTank.cachedCenterFluids.containsKey((Object)fluid)) {
            return (MekanismRenderer.DisplayInteger[])RenderFluidTank.cachedCenterFluids.get((Object)fluid);
        }
        final MekanismRenderer.Model3D toReturn = new MekanismRenderer.Model3D();
        toReturn.baseBlock = (Block)Blocks.field_150355_j;
        toReturn.setTexture(MekanismRenderer.getFluidTexture(fluid, MekanismRenderer.FluidType.STILL));
        final MekanismRenderer.DisplayInteger[] displays = new MekanismRenderer.DisplayInteger[RenderFluidTank.stages];
        RenderFluidTank.cachedCenterFluids.put((Object)fluid, (Object)displays);
        for (int i = 0; i < RenderFluidTank.stages; ++i) {
            displays[i] = MekanismRenderer.DisplayInteger.createAndStart();
            if (fluid.getFluid().getStill(fluid) != null) {
                toReturn.minX = 0.135;
                toReturn.minY = 0.0725;
                toReturn.minZ = 0.135;
                toReturn.maxX = 0.865;
                toReturn.maxY = 0.0625 + i / (float)RenderFluidTank.stages * 0.875 - 0.01;
                toReturn.maxZ = 0.865;
                MekanismRenderer.renderObject(toReturn);
            }
            MekanismRenderer.DisplayInteger.endList();
        }
        return displays;
    }
    
    static {
        INSTANCE = new RenderFluidTank();
        RenderFluidTank.cachedCenterFluids = new FluidRenderMap<MekanismRenderer.DisplayInteger[]>();
        RenderFluidTank.cachedValveFluids = new FluidRenderMap<MekanismRenderer.DisplayInteger[]>();
        RenderFluidTank.stages = 1400;
    }
}

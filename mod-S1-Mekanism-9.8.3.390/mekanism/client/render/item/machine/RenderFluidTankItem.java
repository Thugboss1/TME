// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.item.machine;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.common.tier.FluidTankTier;
import mekanism.common.item.ItemBlockMachine;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import mekanism.client.render.MekanismRenderer;
import mekanism.client.render.FluidRenderMap;
import mekanism.client.model.ModelFluidTank;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderFluidTankItem
{
    private static ModelFluidTank fluidTank;
    private static FluidRenderMap<MekanismRenderer.DisplayInteger[]> cachedCenterFluids;
    private static int stages;
    
    public static void renderStack(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        final ItemBlockMachine itemMachine = (ItemBlockMachine)stack.func_77973_b();
        float fluidScale = ((itemMachine.getFluidStack(stack) != null) ? itemMachine.getFluidStack(stack).amount : 0) / (float)itemMachine.getCapacity(stack);
        final FluidTankTier tier = FluidTankTier.values()[itemMachine.getBaseTier(stack).ordinal()];
        final FluidStack fluid = itemMachine.getFluidStack(stack);
        GlStateManager.func_179094_E();
        if (fluid != null && fluidScale > 0.0f) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179089_o();
            GlStateManager.func_179140_f();
            GlStateManager.func_179103_j(7425);
            GlStateManager.func_179118_c();
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            MekanismRenderer.bindTexture(TextureMap.field_110575_b);
            GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
            final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow(fluid);
            final MekanismRenderer.DisplayInteger[] displayList = getListAndRender(fluid);
            if (tier == FluidTankTier.CREATIVE) {
                fluidScale = 1.0f;
            }
            MekanismRenderer.color(fluid, fluidScale);
            if (fluid.getFluid().isGaseous(fluid)) {
                displayList[RenderFluidTankItem.stages - 1].render();
            }
            else {
                displayList[Math.min(RenderFluidTankItem.stages - 1, (int)(fluidScale * (RenderFluidTankItem.stages - 1.0f)))].render();
            }
            MekanismRenderer.resetColor();
            MekanismRenderer.disableGlow(glowInfo);
            GlStateManager.func_179084_k();
            GlStateManager.func_179141_d();
            GlStateManager.func_179145_e();
            GlStateManager.func_179129_p();
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179109_b(0.0f, -0.9f, 0.0f);
        GlStateManager.func_179152_a(0.9f, 0.8f, 0.9f);
        MekanismRenderer.bindTexture(MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "FluidTank.png"));
        RenderFluidTankItem.fluidTank.render(0.073f, tier);
        GlStateManager.func_179121_F();
    }
    
    private static MekanismRenderer.DisplayInteger[] getListAndRender(final FluidStack fluid) {
        if (RenderFluidTankItem.cachedCenterFluids.containsKey((Object)fluid)) {
            return (MekanismRenderer.DisplayInteger[])RenderFluidTankItem.cachedCenterFluids.get((Object)fluid);
        }
        final MekanismRenderer.Model3D toReturn = new MekanismRenderer.Model3D();
        toReturn.baseBlock = (Block)Blocks.field_150355_j;
        toReturn.setTexture(MekanismRenderer.getFluidTexture(fluid, MekanismRenderer.FluidType.STILL));
        final MekanismRenderer.DisplayInteger[] displays = new MekanismRenderer.DisplayInteger[RenderFluidTankItem.stages];
        RenderFluidTankItem.cachedCenterFluids.put((Object)fluid, (Object)displays);
        for (int i = 0; i < RenderFluidTankItem.stages; ++i) {
            displays[i] = MekanismRenderer.DisplayInteger.createAndStart();
            if (fluid.getFluid().getStill(fluid) != null) {
                toReturn.minX = 0.135;
                toReturn.minY = 0.0725;
                toReturn.minZ = 0.135;
                toReturn.maxX = 0.865;
                toReturn.maxY = 0.0625 + i / (float)RenderFluidTankItem.stages * 0.875 - 0.01;
                toReturn.maxZ = 0.865;
                MekanismRenderer.renderObject(toReturn);
            }
            MekanismRenderer.DisplayInteger.endList();
        }
        return displays;
    }
    
    static {
        RenderFluidTankItem.fluidTank = new ModelFluidTank();
        RenderFluidTankItem.cachedCenterFluids = new FluidRenderMap<MekanismRenderer.DisplayInteger[]>();
        RenderFluidTankItem.stages = 1400;
    }
}

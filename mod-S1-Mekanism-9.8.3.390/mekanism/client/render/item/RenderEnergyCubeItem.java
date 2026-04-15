// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.item;

import mekanism.client.MekanismClient;
import mekanism.common.util.ItemDataUtils;
import mekanism.common.SideData;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.Minecraft;
import mekanism.client.render.MekanismRenderer;
import mekanism.client.render.tileentity.RenderEnergyCube;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.common.base.ITierItem;
import mekanism.common.tier.EnergyCubeTier;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import mekanism.client.model.ModelEnergyCube;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderEnergyCubeItem extends MekanismItemStackRenderer
{
    private static ModelEnergyCube energyCube;
    private static ModelEnergyCube.ModelEnergyCore core;
    public static ItemLayerWrapper model;
    
    @Override
    protected void renderBlockSpecific(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        final EnergyCubeTier tier = EnergyCubeTier.values()[((ITierItem)stack.func_77973_b()).getBaseTier(stack).ordinal()];
        GlStateManager.func_179094_E();
        GlStateManager.func_179103_j(7425);
        GlStateManager.func_179118_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
        MekanismRenderer.bindTexture(RenderEnergyCube.baseTexture);
        RenderEnergyCubeItem.energyCube.render(0.0625f, tier, Minecraft.func_71410_x().field_71446_o, true);
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            MekanismRenderer.bindTexture(RenderEnergyCube.baseTexture);
            RenderEnergyCubeItem.energyCube.renderSide(0.0625f, side, (side == EnumFacing.NORTH) ? SideData.IOState.OUTPUT : SideData.IOState.INPUT, tier, Minecraft.func_71410_x().field_71446_o);
        }
        GlStateManager.func_179121_F();
        final double energy = ItemDataUtils.getDouble(stack, "energyStored");
        final double energyPercentage = energy / tier.getMaxEnergy();
        if (energyPercentage > 0.1) {
            MekanismRenderer.bindTexture(RenderEnergyCube.coreTexture);
            final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow();
            GlStateManager.func_179152_a(0.4f, 0.4f, 0.4f);
            MekanismRenderer.color(tier.getBaseTier().getColor(), (float)energyPercentage);
            GlStateManager.func_179109_b(0.0f, (float)Math.sin(Math.toRadians((double)(3L * MekanismClient.ticksPassed))) / 7.0f, 0.0f);
            GlStateManager.func_179114_b((float)(4L * MekanismClient.ticksPassed), 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(36.0f + 4L * MekanismClient.ticksPassed, 0.0f, 1.0f, 1.0f);
            RenderEnergyCubeItem.core.render(0.0625f);
            MekanismRenderer.resetColor();
            MekanismRenderer.disableGlow(glowInfo);
        }
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179121_F();
    }
    
    @Override
    protected void renderItemSpecific(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
    }
    
    @Nonnull
    @Override
    protected ItemCameraTransforms.TransformType getTransform(@Nonnull final ItemStack stack) {
        return RenderEnergyCubeItem.model.getTransform();
    }
    
    static {
        RenderEnergyCubeItem.energyCube = new ModelEnergyCube();
        RenderEnergyCubeItem.core = new ModelEnergyCube.ModelEnergyCore();
    }
}

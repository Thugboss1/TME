// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.render;

import net.minecraft.tileentity.TileEntity;
import mekanism.api.EnumColor;
import mekanism.client.MekanismClient;
import mekanism.client.render.MekanismRenderer;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.client.model.ModelEnergyCube;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.generators.common.tile.reactor.TileEntityReactorController;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class RenderReactor extends TileEntitySpecialRenderer<TileEntityReactorController>
{
    private ModelEnergyCube.ModelEnergyCore core;
    
    public RenderReactor() {
        this.core = new ModelEnergyCube.ModelEnergyCore();
    }
    
    public void render(final TileEntityReactorController tileEntity, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        if (tileEntity.isBurning()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)x + 0.5f, (float)y - 1.5f, (float)z + 0.5f);
            this.func_147499_a(MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "EnergyCore.png"));
            GlStateManager.func_179103_j(7425);
            GlStateManager.func_179118_c();
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow();
            final long scaledTemp = Math.round(tileEntity.getPlasmaTemp() / 1.0E8);
            final float ticks = MekanismClient.ticksPassed + partialTick;
            double scale = 1.0 + 0.7 * Math.sin(Math.toRadians(ticks * 3.14 * scaledTemp + 135.0));
            this.renderPart(EnumColor.AQUA, scale, ticks, scaledTemp, -6, -7, 0, 36);
            scale = 1.0 + 0.8 * Math.sin(Math.toRadians(ticks * 3.0f * scaledTemp));
            this.renderPart(EnumColor.RED, scale, ticks, scaledTemp, 4, 4, 0, 36);
            scale = 1.0 - 0.9 * Math.sin(Math.toRadians(ticks * 4.0f * scaledTemp + 90.0f));
            this.renderPart(EnumColor.ORANGE, scale, ticks, scaledTemp, 5, -3, -35, 106);
            MekanismRenderer.disableGlow(glowInfo);
            GlStateManager.func_179084_k();
            GlStateManager.func_179141_d();
            GlStateManager.func_179121_F();
        }
    }
    
    private void renderPart(final EnumColor color, final double scale, final float ticks, final long scaledTemp, final int mult1, final int mult2, final int shift1, final int shift2) {
        final float ticksScaledTemp = ticks * scaledTemp;
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a((float)scale, (float)scale, (float)scale);
        MekanismRenderer.color(color);
        GlStateManager.func_179114_b(ticksScaledTemp * mult1 + shift1, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(ticksScaledTemp * mult2 + shift2, 0.0f, 1.0f, 1.0f);
        this.core.render(0.0625f);
        MekanismRenderer.resetColor();
        GlStateManager.func_179121_F();
    }
}

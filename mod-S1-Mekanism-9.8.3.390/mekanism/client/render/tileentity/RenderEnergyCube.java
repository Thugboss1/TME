// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.tileentity;

import mekanism.common.util.MekanismUtils;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.MekanismClient;
import mekanism.api.transmitters.TransmissionType;
import net.minecraft.util.EnumFacing;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.client.model.ModelEnergyCube;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityEnergyCube;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class RenderEnergyCube extends TileEntitySpecialRenderer<TileEntityEnergyCube>
{
    public static ResourceLocation baseTexture;
    public static ResourceLocation coreTexture;
    private ModelEnergyCube model;
    private ModelEnergyCube.ModelEnergyCore core;
    
    public RenderEnergyCube() {
        this.model = new ModelEnergyCube();
        this.core = new ModelEnergyCube.ModelEnergyCore();
    }
    
    public void render(final TileEntityEnergyCube tileEntity, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179103_j(7425);
        GlStateManager.func_179118_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179109_b((float)x + 0.5f, (float)y + 1.5f, (float)z + 0.5f);
        GlStateManager.func_179094_E();
        switch (tileEntity.facing) {
            case DOWN: {
                GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
                GlStateManager.func_179109_b(0.0f, 1.0f, -1.0f);
                break;
            }
            case UP: {
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179109_b(0.0f, 1.0f, 1.0f);
                break;
            }
            default: {
                MekanismRenderer.rotate(tileEntity.facing, 0.0f, 180.0f, 90.0f, 270.0f);
                break;
            }
        }
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        this.model.render(0.0625f, tileEntity.tier, this.field_147501_a.field_147553_e, false);
        this.func_190053_a(true);
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            this.func_147499_a(RenderEnergyCube.baseTexture);
            this.model.renderSide(0.0625f, side, tileEntity.configComponent.getOutput(TransmissionType.ENERGY, side).ioState, tileEntity.tier, this.field_147501_a.field_147553_e);
        }
        this.func_190053_a(false);
        GlStateManager.func_179121_F();
        final double energyPercentage = tileEntity.getEnergy() / tileEntity.getMaxEnergy();
        if (energyPercentage > 0.1) {
            GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
            this.func_147499_a(RenderEnergyCube.coreTexture);
            final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow();
            final float ticks = MekanismClient.ticksPassed + partialTick;
            GlStateManager.func_179152_a(0.4f, 0.4f, 0.4f);
            MekanismRenderer.color(tileEntity.tier.getBaseTier().getColor(), (float)energyPercentage);
            GlStateManager.func_179109_b(0.0f, (float)Math.sin(Math.toRadians(3.0f * ticks)) / 7.0f, 0.0f);
            GlStateManager.func_179114_b(4.0f * ticks, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(36.0f + 4.0f * ticks, 0.0f, 1.0f, 1.0f);
            this.core.render(0.0625f);
            MekanismRenderer.resetColor();
            MekanismRenderer.disableGlow(glowInfo);
        }
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179121_F();
        MekanismRenderer.machineRenderer().func_192841_a(tileEntity, x, y, z, partialTick, destroyStage, alpha);
    }
    
    static {
        RenderEnergyCube.baseTexture = MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "EnergyCube.png");
        RenderEnergyCube.coreTexture = MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "EnergyCore.png");
    }
}

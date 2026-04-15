// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.tiles;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.BufferBuilder;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.tileentity.TileAltarInfusion;

@SideOnly(Side.CLIENT)
public class AltarInfusionTESR extends VampirismTESR<TileAltarInfusion>
{
    private final ResourceLocation enderDragonCrystalBeamTextures;
    private final ResourceLocation beaconBeamTexture;
    
    public AltarInfusionTESR() {
        this.enderDragonCrystalBeamTextures = new ResourceLocation("textures/entity/endercrystal/endercrystal_beam.png");
        this.beaconBeamTexture = new ResourceLocation("textures/entity/beacon_beam.png");
    }
    
    public void render(final TileAltarInfusion te, double x, double y, double z, final float partialTicks, final int destroyStage, final float alpha) {
        final TileAltarInfusion.PHASE phase = te.getCurrentPhase();
        if (phase == TileAltarInfusion.PHASE.BEAM1 || phase == TileAltarInfusion.PHASE.BEAM2) {
            x += 0.5;
            y += 3.0;
            z += 0.5;
            final double cX = te.func_174877_v().func_177958_n() + 0.5;
            double cY = te.func_174877_v().func_177956_o() + 3;
            final double cZ = te.func_174877_v().func_177952_p() + 0.5;
            try {
                final BlockPos[] tips2;
                final BlockPos[] tips = tips2 = te.getTips();
                for (final BlockPos tip : tips2) {
                    this.renderBeam(x, y, z, cX, cY, cZ, tip.func_177958_n() + 0.5, tip.func_177956_o() + 0.5, tip.func_177952_p() + 0.5, te.getRunningTick() + partialTicks, false);
                }
                if (phase == TileAltarInfusion.PHASE.BEAM2) {
                    final EntityPlayer p = te.getPlayer();
                    if (p != null) {
                        double rX = 0.0;
                        double rZ = 0.0;
                        double rY = 1.0;
                        double playerY = p.field_70163_u;
                        if (!p.equals((Object)Minecraft.func_71410_x().field_71439_g)) {
                            final Entity e = (Entity)Minecraft.func_71410_x().field_71439_g;
                            rX += p.field_70165_t - e.field_70165_t;
                            rY += p.field_70163_u - e.field_70163_u;
                            rZ += p.field_70161_v - e.field_70161_v;
                            playerY += 1.5;
                            cY += 1.6;
                        }
                        this.renderBeam(rX, rY, rZ, p.field_70165_t, playerY, p.field_70161_v, cX, cY - 1.2, cZ, -(te.getRunningTick() + partialTicks), true);
                    }
                }
            }
            catch (final NullPointerException ex) {}
        }
    }
    
    private void renderBeam(final double relX, final double relY, final double relZ, final double centerX, final double centerY, final double centerZ, final double targetX, final double targetY, final double targetZ, final float tickStuff, final boolean beacon) {
        final float f2 = 50000.0f;
        float f3 = MathHelper.func_76126_a(f2 * 0.2f) / 2.0f + 0.5f;
        f3 = (f3 * f3 + f3) * 0.2f;
        final float wayX = (float)(targetX - centerX);
        final float wayY = (float)(targetY - centerY);
        final float wayZ = (float)(targetZ - centerZ);
        final float distFlat = MathHelper.func_76129_c(wayX * wayX + wayZ * wayZ);
        final float dist = MathHelper.func_76129_c(wayX * wayX + wayY * wayY + wayZ * wayZ);
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(relX, relY, relZ);
        GlStateManager.func_179114_b((float)(-Math.atan2(wayZ, wayX)) * 180.0f / 3.1415927f - 90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float)(-Math.atan2(distFlat, wayY)) * 180.0f / 3.1415927f - 90.0f, 1.0f, 0.0f, 0.0f);
        RenderHelper.func_74518_a();
        GlStateManager.func_179129_p();
        if (beacon) {
            this.func_147499_a(this.beaconBeamTexture);
        }
        else {
            this.func_147499_a(this.enderDragonCrystalBeamTextures);
        }
        GlStateManager.func_179103_j(7425);
        final float f4 = -(tickStuff * 0.005f);
        final float f5 = MathHelper.func_76129_c(wayX * wayX + wayY * wayY + wayZ * wayZ) / 32.0f + f4;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldRenderer = tessellator.func_178180_c();
        worldRenderer.func_181668_a(5, DefaultVertexFormats.field_181709_i);
        final byte b0 = 8;
        for (int i = 0; i <= b0; ++i) {
            final float f6 = 0.2f * (MathHelper.func_76126_a(i % b0 * 3.1415927f * 2.0f / b0) * 0.75f);
            final float f7 = 0.2f * (MathHelper.func_76134_b(i % b0 * 3.1415927f * 2.0f / b0) * 0.75f);
            final float f8 = i % b0 * 1.0f / b0;
            worldRenderer.func_181662_b((double)f6, (double)f7, 0.0).func_187315_a((double)f8, (double)f5).func_181669_b(255, 0, 0, 255).func_181675_d();
            if (beacon) {
                worldRenderer.func_181662_b((double)f6, (double)f7, (double)dist).func_187315_a((double)f8, (double)f4).func_181669_b(255, 0, 0, 255).func_181675_d();
            }
            else {
                worldRenderer.func_181662_b((double)f6, (double)f7, (double)dist).func_187315_a((double)f8, (double)f4).func_181669_b(255, 255, 255, 255).func_181675_d();
            }
        }
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179089_o();
        RenderHelper.func_74519_b();
        GL11.glPopMatrix();
    }
}

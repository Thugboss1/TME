// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.tiles;

import net.minecraft.client.renderer.tileentity.TileEntityBeaconRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.tileentity.TileTotem;

@SideOnly(Side.CLIENT)
public class TotemTESR extends VampirismTESR<TileTotem>
{
    private static final ResourceLocation TEXTURE_BEACON_BEAM;
    private static final int HEIGHT = 100;
    
    public boolean isGlobalRenderer(final TileTotem te) {
        return true;
    }
    
    public void render(final TileTotem te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        super.func_192841_a((TileEntity)te, x, y, z, partialTicks, destroyStage, alpha);
        GlStateManager.func_179092_a(516, 0.1f);
        this.func_147499_a(TotemTESR.TEXTURE_BEACON_BEAM);
        final double textureScale = te.shouldBeamRender();
        if (textureScale > 0.0) {
            final double totalWorldTime = (double)te.func_145831_w().func_82737_E();
            final int captureProgress = te.getCaptureProgress();
            final float[] baseColors = te.getBaseColors();
            GlStateManager.func_179106_n();
            int offset = 0;
            if (captureProgress > 0) {
                final float[] overtakeColors = te.getCapturingColors();
                offset = captureProgress * 100 / 100;
                TileEntityBeaconRenderer.func_188205_a(x, y, z, (double)partialTicks, textureScale, totalWorldTime, 0, offset, overtakeColors, 0.2, 0.25);
            }
            TileEntityBeaconRenderer.func_188205_a(x, y, z, (double)partialTicks, textureScale, totalWorldTime, offset, 100 - offset, baseColors, 0.2, 0.25);
        }
    }
    
    static {
        TEXTURE_BEACON_BEAM = new ResourceLocation("vampirism", "textures/entity/totem_beam.png");
    }
}

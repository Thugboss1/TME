// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.client.renderers.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import thaumcraft.client.lib.UtilsFX;
import net.minecraft.world.IBlockAccess;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.init.Blocks;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;
import thaumcraft.common.tiles.crafting.TileCrucible;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileCrucibleRenderer extends TileEntitySpecialRenderer
{
    public void renderEntityAt(final TileCrucible cr, final double x, final double y, final double z, final float fq) {
        if (cr.tank.getFluidAmount() > 0) {
            this.renderFluid(cr, x, y, z);
        }
    }
    
    public void renderFluid(final TileCrucible cr, final double x, final double y, final double z) {
        GL11.glPushMatrix();
        GL11.glTranslated(x, y + cr.getFluidHeight(), z + 1.0);
        GL11.glRotatef(90.0f, -1.0f, 0.0f, 0.0f);
        if (cr.tank.getFluidAmount() > 0) {
            final TextureAtlasSprite icon = Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178122_a(Blocks.field_150355_j.func_176223_P());
            final float n = (float)cr.aspects.visSize();
            cr.getClass();
            float recolor = n / 500.0f;
            if (recolor > 0.0f) {
                recolor = 0.5f + recolor / 2.0f;
            }
            if (recolor > 1.0f) {
                recolor = 1.0f;
            }
            UtilsFX.renderQuadFromIcon(icon, 1.0f, 1.0f - recolor / 3.0f, 1.0f - recolor, 1.0f - recolor / 2.0f, BlocksTC.crucible.func_185484_c(cr.func_145831_w().func_180495_p(cr.func_174877_v()), (IBlockAccess)cr.func_145831_w(), cr.func_174877_v()), 771, 1.0f);
        }
        GL11.glPopMatrix();
    }
    
    public void func_192841_a(final TileEntity te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        super.func_192841_a(te, x, y, z, partialTicks, destroyStage, alpha);
        this.renderEntityAt((TileCrucible)te, x, y, z, partialTicks);
    }
}

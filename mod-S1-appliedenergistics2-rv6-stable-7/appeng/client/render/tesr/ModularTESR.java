// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.tesr;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.BufferBuilder;
import appeng.client.render.FacingToRotation;
import net.minecraft.client.renderer.GlStateManager;
import appeng.client.render.renderable.Renderable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import appeng.tile.AEBaseTile;

@SideOnly(Side.CLIENT)
public class ModularTESR<T extends AEBaseTile> extends TileEntitySpecialRenderer<T>
{
    private final Renderable[] renderables;
    
    public ModularTESR(final Renderable... renderables) {
        this.renderables = renderables;
    }
    
    public void render(final T te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float p_render_10_) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_179137_b(0.5, 0.5, 0.5);
        FacingToRotation.get(te.getForward(), te.getUp()).glRotateCurrentMat();
        GlStateManager.func_179137_b(-0.5, -0.5, -0.5);
        for (final Renderable renderable : this.renderables) {
            renderable.renderTileEntityAt(te, x, y, z, partialTicks, destroyStage);
        }
        GlStateManager.func_179121_F();
    }
    
    public void renderTileEntityFast(final T te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float p_render_10_, final BufferBuilder buffer) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_179137_b(0.5, 0.5, 0.5);
        FacingToRotation.get(te.getForward(), te.getUp()).glRotateCurrentMat();
        GlStateManager.func_179137_b(-0.5, -0.5, -0.5);
        for (final Renderable renderable : this.renderables) {
            renderable.renderTileEntityFast(te, x, y, z, partialTicks, destroyStage, buffer);
        }
        GlStateManager.func_179121_F();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.crafting;

import net.minecraft.tileentity.TileEntity;
import appeng.api.storage.data.IAEItemStack;
import net.minecraft.util.EnumFacing;
import appeng.client.render.TesrRenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import appeng.tile.crafting.TileCraftingMonitorTile;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class CraftingMonitorTESR extends TileEntitySpecialRenderer<TileCraftingMonitorTile>
{
    public void render(final TileCraftingMonitorTile te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float p_render_10_) {
        if (te == null) {
            return;
        }
        final EnumFacing facing = te.getForward();
        final IAEItemStack jobProgress = te.getJobProgress();
        if (jobProgress != null) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
            TesrRenderHelper.moveToFace(facing);
            TesrRenderHelper.rotateToFace(facing, (byte)0);
            TesrRenderHelper.renderItem2dWithAmount(jobProgress, 0.7f, 0.1f);
            GlStateManager.func_179121_F();
        }
    }
}

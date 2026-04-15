// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.block;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.tile.TileMimic;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class RenderMimic extends TileEntitySpecialRenderer<TileMimic>
{
    public void render(final TileMimic mimic, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (mimic.func_70301_a(0) != null) {
            final TileEntity testTile = mimic.mimicedTile;
            if (mimic != null) {
                TileEntityRendererDispatcher.field_147556_a.func_192855_a(testTile, x, y, z, partialTicks, (float)destroyStage);
            }
        }
    }
}

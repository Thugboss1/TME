// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.networking;

import net.minecraft.tileentity.TileEntity;
import appeng.api.parts.IPart;
import net.minecraft.util.EnumFacing;
import appeng.tile.AEBaseTile;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class CableBusTESR extends TileEntitySpecialRenderer<AEBaseTile>
{
    public void render(final AEBaseTile te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float p_render_10_) {
        if (!(te instanceof TileCableBusTESR)) {
            return;
        }
        final TileCableBusTESR realTe = (TileCableBusTESR)te;
        for (final EnumFacing facing : EnumFacing.values()) {
            final IPart part = realTe.getPart(facing);
            if (part != null && part.requireDynamicRender()) {
                part.renderDynamic(x, y, z, partialTicks, destroyStage);
            }
        }
    }
}

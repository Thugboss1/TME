// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import vazkii.botania.client.core.handler.RedStringRenderer;
import net.minecraft.client.renderer.BufferBuilder;
import javax.annotation.Nonnull;
import vazkii.botania.common.block.tile.string.TileRedString;
import net.minecraftforge.client.model.animation.FastTESR;

public class RenderTileRedString extends FastTESR<TileRedString>
{
    public void renderTileEntityFast(@Nonnull final TileRedString trs, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float unused, @Nonnull final BufferBuilder worldRenderer) {
        RedStringRenderer.redStringTiles.add(trs);
    }
}

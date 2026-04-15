// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.tile;

import net.minecraft.tileentity.TileEntity;
import thecodex6824.thaumicaugmentation.common.util.IShaderRenderingCallback;
import thecodex6824.thaumicaugmentation.client.event.RenderEventHandler;
import thecodex6824.thaumicaugmentation.common.util.ShaderType;
import net.minecraft.client.renderer.BufferBuilder;
import thecodex6824.thaumicaugmentation.common.tile.TileRiftBarrier;
import net.minecraftforge.client.model.animation.FastTESR;

public class RenderRiftBarrier extends FastTESR<TileRiftBarrier>
{
    public void renderTileEntityFast(final TileRiftBarrier te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float partial, final BufferBuilder buffer) {
        RenderEventHandler.onRenderShaderTile(ShaderType.RIFT, te);
    }
}

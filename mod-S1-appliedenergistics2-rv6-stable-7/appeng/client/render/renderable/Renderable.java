// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.renderable;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.tileentity.TileEntity;

public interface Renderable<T extends TileEntity>
{
    void renderTileEntityAt(final T p0, final double p1, final double p2, final double p3, final float p4, final int p5);
    
    void renderTileEntityFast(final T p0, final double p1, final double p2, final double p3, final float p4, final int p5, final BufferBuilder p6);
}

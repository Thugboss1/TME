// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.library.tank;

import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;

public interface IFastMarkDirty
{
    default TileEntity getTE() {
        return (TileEntity)this;
    }
    
    default void markDirtyFast() {
        final TileEntity te = this.getTE();
        final World world = te.func_145831_w();
        if (world != null) {
            world.func_175646_b(te.func_174877_v(), te);
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.corporea;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.items.IItemHandler;

public class InvWithLocation
{
    public final IItemHandler handler;
    public final World world;
    public final BlockPos pos;
    
    public InvWithLocation(final IItemHandler itemHandler, final World world, final BlockPos pos) {
        this.handler = itemHandler;
        this.world = world;
        this.pos = pos;
    }
    
    @Override
    public int hashCode() {
        return 31 * this.handler.hashCode() ^ this.world.hashCode() ^ this.pos.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof InvWithLocation && this.handler.equals(((InvWithLocation)o).handler) && this.world == ((InvWithLocation)o).world && this.pos.equals((Object)((InvWithLocation)o).pos);
    }
}

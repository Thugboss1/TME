// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import com.google.common.base.MoreObjects;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;

public class DirectionalBlockPos extends BlockPos
{
    public EnumFacing direction;
    
    public DirectionalBlockPos(final BlockPos pos) {
        this(pos, EnumFacing.DOWN);
    }
    
    public DirectionalBlockPos(final BlockPos pos, final EnumFacing direction) {
        this(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), direction);
    }
    
    public DirectionalBlockPos(final int x, final int y, final int z, final EnumFacing direction) {
        super(x, y, z);
        this.direction = direction;
    }
    
    public String toString() {
        return MoreObjects.toStringHelper((Object)this).add("x", this.func_177958_n()).add("y", this.func_177956_o()).add("z", this.func_177952_p()).add("direction", (Object)this.direction.toString()).toString();
    }
    
    public TileEntity getTile(final World world) {
        return world.func_175625_s((BlockPos)this);
    }
}

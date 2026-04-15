// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.world;

import java.util.Objects;
import crafttweaker.mc1120.util.MCPosition3f;
import crafttweaker.api.util.Position3f;
import net.minecraft.util.EnumFacing;
import crafttweaker.api.world.IFacing;
import net.minecraft.util.math.BlockPos;
import crafttweaker.api.world.IBlockPos;

public class MCBlockPos implements IBlockPos
{
    private final BlockPos blockPos;
    
    public MCBlockPos(final BlockPos blockPos) {
        this.blockPos = blockPos;
    }
    
    public MCBlockPos(final int x, final int y, final int z) {
        this.blockPos = new BlockPos(x, y, z);
    }
    
    @Override
    public int getX() {
        return this.blockPos.func_177958_n();
    }
    
    @Override
    public int getY() {
        return this.blockPos.func_177956_o();
    }
    
    @Override
    public int getZ() {
        return this.blockPos.func_177952_p();
    }
    
    @Override
    public IBlockPos getOffset(final IFacing direction, final int offset) {
        return new MCBlockPos(this.blockPos.func_177967_a((EnumFacing)direction.getInternal(), offset));
    }
    
    @Override
    public Position3f asPosition3f() {
        return new MCPosition3f((float)this.getX(), (float)this.getY(), (float)this.getZ());
    }
    
    @Override
    public Object getInternal() {
        return this.blockPos;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCBlockPos that = (MCBlockPos)o;
        return Objects.equals(this.blockPos, that.blockPos);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.blockPos);
    }
}

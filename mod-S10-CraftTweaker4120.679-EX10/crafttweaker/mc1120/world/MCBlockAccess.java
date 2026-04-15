// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.world;

import java.util.Objects;
import net.minecraft.util.EnumFacing;
import crafttweaker.api.world.IFacing;
import crafttweaker.mc1120.block.MCBlockState;
import net.minecraft.util.math.BlockPos;
import crafttweaker.api.block.IBlockState;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.world.IBlockAccess;

public class MCBlockAccess implements IBlockAccess
{
    private final net.minecraft.world.IBlockAccess access;
    
    public MCBlockAccess(final net.minecraft.world.IBlockAccess access) {
        this.access = access;
    }
    
    @Override
    public IBlockState getBlockState(final IBlockPos pos) {
        return new MCBlockState(this.access.func_180495_p((BlockPos)pos.getInternal()));
    }
    
    @Override
    public boolean isAirBlock(final IBlockPos pos) {
        return this.access.func_175623_d((BlockPos)pos.getInternal());
    }
    
    @Override
    public int getStrongPower(final IBlockPos pos, final IFacing facing) {
        return this.access.func_175627_a((BlockPos)pos.getInternal(), (EnumFacing)facing.getInternal());
    }
    
    @Override
    public Object getInternal() {
        return this.access;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCBlockAccess that = (MCBlockAccess)o;
        return Objects.equals(this.access, that.access);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.access);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.tile;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class TileArcaneTrapdoor extends TileWarded
{
    protected boolean powered;
    
    public boolean isPowered() {
        return this.powered;
    }
    
    public void setPowered(final boolean powered) {
        this.powered = powered;
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.powered = compound.func_74767_n("powered");
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        compound.func_74757_a("powered", this.powered);
        return super.func_189515_b(compound);
    }
}

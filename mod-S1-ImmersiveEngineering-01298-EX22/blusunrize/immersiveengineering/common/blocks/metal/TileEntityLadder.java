// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityLadder extends TileEntityIEBase implements IEBlockInterfaces.IDirectionalTile
{
    public EnumFacing facing;
    
    public TileEntityLadder() {
        this.facing = EnumFacing.NORTH;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74768_a("facing", this.facing.ordinal());
    }
    
    @Override
    public EnumFacing getFacingForPlacement(final EntityLivingBase placer, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final World world = placer.func_130014_f_();
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() instanceof BlockMetalLadder) {
            final BlockMetalLadder ladder = (BlockMetalLadder)state.func_177230_c();
            if (side.func_176740_k().func_176722_c() && ladder.canAttachTo(world, pos.func_177972_a(side.func_176734_d()), this.facing)) {
                return side;
            }
            if (ladder.func_176201_c(state) > 0) {
                return placer.func_184172_bi().func_176734_d();
            }
            for (final EnumFacing enumfacing : EnumFacing.Plane.HORIZONTAL) {
                if (ladder.canAttachTo(world, pos.func_177972_a(enumfacing.func_176734_d()), enumfacing)) {
                    return enumfacing;
                }
            }
        }
        return EnumFacing.NORTH;
    }
    
    @Override
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    @Override
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    @Override
    public int getFacingLimitation() {
        return -1;
    }
    
    @Override
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return false;
    }
    
    @Override
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return true;
    }
    
    @Override
    public boolean canRotate(final EnumFacing axis) {
        return true;
    }
}

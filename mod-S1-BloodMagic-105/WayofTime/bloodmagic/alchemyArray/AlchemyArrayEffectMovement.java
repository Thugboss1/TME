// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.alchemyArray;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import WayofTime.bloodmagic.tile.TileAlchemyArray;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import WayofTime.bloodmagic.iface.IAlchemyArray;
import net.minecraft.tileentity.TileEntity;

public class AlchemyArrayEffectMovement extends AlchemyArrayEffect
{
    public AlchemyArrayEffectMovement(final String key) {
        super(key);
    }
    
    @Override
    public boolean update(final TileEntity tile, final int ticksActive) {
        return false;
    }
    
    @Override
    public void onEntityCollidedWithBlock(final IAlchemyArray array, final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        double motionY = 0.5;
        final double motionYGlowstoneMod = 0.05;
        double speed = 1.5;
        final double speedRedstoneMod = 0.15;
        final EnumFacing direction = array.getRotation();
        final TileAlchemyArray tileArray = (TileAlchemyArray)array;
        motionY += motionYGlowstoneMod * (tileArray.func_70301_a(0).func_190916_E() - 1);
        speed += speedRedstoneMod * (tileArray.func_70301_a(1).func_190916_E() - 1);
        entity.field_70181_x = motionY;
        entity.field_70143_R = 0.0f;
        switch (direction) {
            case NORTH: {
                entity.field_70159_w = 0.0;
                entity.field_70181_x = motionY;
                entity.field_70179_y = -speed;
                break;
            }
            case SOUTH: {
                entity.field_70159_w = 0.0;
                entity.field_70181_x = motionY;
                entity.field_70179_y = speed;
                break;
            }
            case WEST: {
                entity.field_70159_w = -speed;
                entity.field_70181_x = motionY;
                entity.field_70179_y = 0.0;
                break;
            }
            case EAST: {
                entity.field_70159_w = speed;
                entity.field_70181_x = motionY;
                entity.field_70179_y = 0.0;
                break;
            }
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public AlchemyArrayEffect getNewCopy() {
        return new AlchemyArrayEffectMovement(this.key);
    }
}

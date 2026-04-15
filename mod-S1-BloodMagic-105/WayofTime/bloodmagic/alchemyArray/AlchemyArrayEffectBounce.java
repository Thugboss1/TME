// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.alchemyArray;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import WayofTime.bloodmagic.iface.IAlchemyArray;
import net.minecraft.tileentity.TileEntity;

public class AlchemyArrayEffectBounce extends AlchemyArrayEffect
{
    public AlchemyArrayEffectBounce(final String key) {
        super(key);
    }
    
    @Override
    public boolean update(final TileEntity tile, final int ticksActive) {
        return false;
    }
    
    @Override
    public void onEntityCollidedWithBlock(final IAlchemyArray array, final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        if (entity.func_70093_af()) {
            entity.field_70143_R = 0.0f;
        }
        else if (entity.field_70181_x < 0.0) {
            entity.field_70181_x = -entity.field_70181_x;
            if (!(entity instanceof EntityLivingBase)) {
                entity.field_70181_x *= 0.8;
            }
            entity.field_70143_R = 0.0f;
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
        return new AlchemyArrayEffectBounce(this.key);
    }
}

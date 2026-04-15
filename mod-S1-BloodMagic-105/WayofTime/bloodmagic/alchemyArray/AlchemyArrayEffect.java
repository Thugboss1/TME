// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.alchemyArray;

import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import WayofTime.bloodmagic.iface.IAlchemyArray;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public abstract class AlchemyArrayEffect
{
    public final String key;
    
    public AlchemyArrayEffect(final String key) {
        this.key = key;
    }
    
    public abstract boolean update(final TileEntity p0, final int p1);
    
    public abstract void writeToNBT(final NBTTagCompound p0);
    
    public abstract void readFromNBT(final NBTTagCompound p0);
    
    public abstract AlchemyArrayEffect getNewCopy();
    
    public void onEntityCollidedWithBlock(final IAlchemyArray array, final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
    }
    
    public String getKey() {
        return this.key;
    }
}

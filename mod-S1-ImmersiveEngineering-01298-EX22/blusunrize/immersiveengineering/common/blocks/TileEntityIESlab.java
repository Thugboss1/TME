// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks;

import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;

public class TileEntityIESlab extends TileEntityIEBase
{
    public int slabType;
    
    public TileEntityIESlab() {
        this.slabType = 0;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.slabType = nbt.func_74762_e("slabType");
        if (descPacket && this.field_145850_b != null) {
            this.markContainingBlockForUpdate(null);
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74768_a("slabType", this.slabType);
    }
}

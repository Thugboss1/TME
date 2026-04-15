// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.block.BlockCardboardBox;
import net.minecraft.tileentity.TileEntity;

public class TileEntityCardboardBox extends TileEntity
{
    public BlockCardboardBox.BlockData storedData;
    
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        if (nbtTags.func_74764_b("storedData")) {
            this.storedData = BlockCardboardBox.BlockData.read(nbtTags.func_74775_l("storedData"));
        }
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        if (this.storedData != null) {
            nbtTags.func_74782_a("storedData", (NBTBase)this.storedData.write(new NBTTagCompound()));
        }
        return nbtTags;
    }
}

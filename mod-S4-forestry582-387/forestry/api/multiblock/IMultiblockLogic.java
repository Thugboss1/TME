// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.multiblock;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import forestry.api.core.INbtWritable;

public interface IMultiblockLogic extends INbtWritable
{
    boolean isConnected();
    
    IMultiblockController getController();
    
    void validate(final World p0, final IMultiblockComponent p1);
    
    void invalidate(final World p0, final IMultiblockComponent p1);
    
    void onChunkUnload(final World p0, final IMultiblockComponent p1);
    
    void encodeDescriptionPacket(final NBTTagCompound p0);
    
    void decodeDescriptionPacket(final NBTTagCompound p0);
    
    void readFromNBT(final NBTTagCompound p0);
    
    NBTTagCompound writeToNBT(final NBTTagCompound p0);
}

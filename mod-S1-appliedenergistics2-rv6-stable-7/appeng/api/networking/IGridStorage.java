// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking;

import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;

public interface IGridStorage
{
    @Nonnull
    NBTTagCompound dataObject();
    
    long getID();
}

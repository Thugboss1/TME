// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.api;

import java.util.List;
import net.minecraft.nbt.NBTTagCompound;

public interface IRecipeList
{
    void readFromNBT(final NBTTagCompound p0);
    
    NBTTagCompound writeToNBT(final NBTTagCompound p0);
    
    List<IRecipeInfo> getRecipeList();
    
    void setRecipeList(final List<IRecipeInfo> p0);
}

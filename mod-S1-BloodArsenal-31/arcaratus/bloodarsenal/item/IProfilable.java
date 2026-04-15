// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item;

import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.ItemStack;

public interface IProfilable
{
    int getProfileIndex(final ItemStack p0);
    
    int getMaxProfiles(final ItemStack p0);
    
    void setProfileIndex(final ItemStack p0, final int p1);
    
    NBTTagList getProfiles(final ItemStack p0);
}

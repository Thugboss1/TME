// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.items;

import net.minecraft.entity.player.EntityPlayer;
import appeng.api.util.AEColor;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public interface IMemoryCard
{
    void setMemoryCardContents(final ItemStack p0, final String p1, final NBTTagCompound p2);
    
    String getSettingsName(final ItemStack p0);
    
    NBTTagCompound getData(final ItemStack p0);
    
    AEColor[] getColorCode(final ItemStack p0);
    
    void notifyUser(final EntityPlayer p0, final MemoryCardMessages p1);
}

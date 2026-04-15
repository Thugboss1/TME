// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.tool;

import net.minecraft.nbt.NBTTagCompound;
import java.util.Set;
import net.minecraft.item.ItemStack;

public interface IUpgrade
{
    Set<String> getUpgradeTypes(final ItemStack p0);
    
    boolean canApplyUpgrades(final ItemStack p0, final ItemStack p1);
    
    void applyUpgrades(final ItemStack p0, final ItemStack p1, final NBTTagCompound p2);
}

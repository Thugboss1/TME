// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.iface;

import java.util.List;
import net.minecraft.item.ItemStack;

public interface IUpgradeTrainer
{
    List<String> getTrainedUpgrades(final ItemStack p0);
    
    boolean setTrainedUpgrades(final ItemStack p0, final List<String> p1);
}

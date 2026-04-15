// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.api;

import java.util.List;
import java.util.Optional;
import net.minecraft.item.ItemStack;

public interface IThEUpgrades
{
    IThEUpgrade arcaneCharger();
    
    Optional<IThEUpgrade> getUpgrade(final ItemStack p0);
    
    List<IThEUpgrade> getUpgrades();
}

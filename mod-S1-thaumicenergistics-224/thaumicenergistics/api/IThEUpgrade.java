// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.api;

import java.util.Map;
import net.minecraft.item.ItemStack;
import appeng.api.definitions.IItemDefinition;

public interface IThEUpgrade
{
    void registerItem(final IItemDefinition p0, final int p1);
    
    void registerItem(final ItemStack p0, final int p1);
    
    IItemDefinition getDefinition();
    
    Map<ItemStack, Integer> getSupported();
    
    int getSupported(final ItemStack p0);
    
    boolean isSupported(final ItemStack p0);
}

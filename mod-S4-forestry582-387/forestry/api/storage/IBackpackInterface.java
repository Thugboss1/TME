// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.storage;

import java.util.function.Predicate;
import forestry.api.genetics.ISpeciesRoot;
import net.minecraft.item.Item;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public interface IBackpackInterface
{
    void addItemToForestryBackpack(final String p0, final ItemStack p1);
    
    void registerBackpackDefinition(final String p0, final IBackpackDefinition p1);
    
    @Nullable
    IBackpackDefinition getBackpackDefinition(final String p0);
    
    Item createBackpack(final String p0, final EnumBackpackType p1);
    
    Item createNaturalistBackpack(final String p0, final ISpeciesRoot p1);
    
    IBackpackFilterConfigurable createBackpackFilter();
    
    Predicate<ItemStack> createNaturalistBackpackFilter(final String p0);
}

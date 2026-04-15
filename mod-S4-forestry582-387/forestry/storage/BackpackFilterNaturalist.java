// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage;

import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleManager;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;

public class BackpackFilterNaturalist implements Predicate<ItemStack>
{
    private final String speciesRootUid;
    
    public BackpackFilterNaturalist(final String speciesRootUid) {
        this.speciesRootUid = speciesRootUid;
    }
    
    @Override
    public boolean test(final ItemStack itemStack) {
        final ISpeciesRoot speciesRoot = AlleleManager.alleleRegistry.getSpeciesRoot(this.speciesRootUid);
        return speciesRoot != null && speciesRoot.isMember(itemStack);
    }
}

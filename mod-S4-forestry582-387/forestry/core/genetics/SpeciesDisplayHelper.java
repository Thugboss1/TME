// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics;

import forestry.api.genetics.IAlleleSpecies;
import java.util.Iterator;
import forestry.api.genetics.IIndividual;
import com.google.common.collect.HashBasedTable;
import forestry.api.genetics.ISpeciesRoot;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.ISpeciesType;
import com.google.common.collect.Table;
import forestry.api.genetics.ISpeciesDisplayHelper;

public class SpeciesDisplayHelper implements ISpeciesDisplayHelper
{
    private final Table<ISpeciesType, String, ItemStack> iconStacks;
    private final ISpeciesRoot root;
    
    public SpeciesDisplayHelper(final ISpeciesRoot root) {
        this.iconStacks = (Table<ISpeciesType, String, ItemStack>)HashBasedTable.create();
        this.root = root;
        final ISpeciesType type = root.getIconType();
        for (final IIndividual individual : root.getIndividualTemplates()) {
            final ItemStack itemStack = root.getMemberStack(individual, type);
            this.iconStacks.put((Object)type, (Object)individual.getGenome().getPrimary().getUID(), (Object)itemStack);
        }
    }
    
    @Override
    public ItemStack getDisplayStack(final IAlleleSpecies species, final ISpeciesType type) {
        ItemStack stack = (ItemStack)this.iconStacks.get((Object)type, (Object)species.getUID());
        if (stack == null) {
            stack = this.root.getMemberStack(species, type);
            this.iconStacks.put((Object)type, (Object)species.getUID(), (Object)stack);
        }
        return stack;
    }
    
    @Override
    public ItemStack getDisplayStack(final IAlleleSpecies species) {
        return this.getDisplayStack(species, this.root.getIconType());
    }
}

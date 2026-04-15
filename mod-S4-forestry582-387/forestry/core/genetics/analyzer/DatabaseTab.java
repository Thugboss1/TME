// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.analyzer;

import net.minecraft.util.text.translation.I18n;
import net.minecraft.item.ItemStack;
import java.util.function.Supplier;
import forestry.api.genetics.IDatabaseTab;
import forestry.api.genetics.IIndividual;

public abstract class DatabaseTab<I extends IIndividual> implements IDatabaseTab<I>
{
    private final Supplier<ItemStack> stackSupplier;
    private final String name;
    
    public DatabaseTab(final String name, final Supplier<ItemStack> stackSupplier) {
        this.name = name;
        this.stackSupplier = stackSupplier;
    }
    
    @Override
    public ItemStack getIconStack() {
        return this.stackSupplier.get();
    }
    
    @Override
    public String getTooltip(final IIndividual individual) {
        return I18n.func_74838_a("for.gui.database.tab." + this.name + ".name");
    }
}

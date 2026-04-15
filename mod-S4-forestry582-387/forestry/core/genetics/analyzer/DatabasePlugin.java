// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.analyzer;

import forestry.api.genetics.IDatabaseTab;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.genetics.IDatabasePlugin;
import forestry.api.genetics.IIndividual;

@SideOnly(Side.CLIENT)
public abstract class DatabasePlugin<I extends IIndividual> implements IDatabasePlugin<I>
{
    private final IDatabaseTab<I> activeTab;
    private final IDatabaseTab<I> inactiveTab;
    private final IDatabaseTab productsTab;
    private final IDatabaseTab mutationsTab;
    
    public DatabasePlugin(final IDatabaseTab<I> activeTab, final IDatabaseTab<I> inactiveTab, final IDatabaseTab productsTab, final IDatabaseTab mutationsTab) {
        this.activeTab = activeTab;
        this.inactiveTab = inactiveTab;
        this.productsTab = productsTab;
        this.mutationsTab = mutationsTab;
    }
    
    @Override
    public IDatabaseTab[] getTabs() {
        return new IDatabaseTab[] { this.activeTab, this.inactiveTab, this.productsTab, this.mutationsTab };
    }
}

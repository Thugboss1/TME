// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.core.config.Config;
import java.util.List;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import java.util.HashMap;
import forestry.api.genetics.IDatabaseTab;
import forestry.core.genetics.analyzer.MutationsTab;
import forestry.arboriculture.ModuleArboriculture;
import forestry.core.genetics.analyzer.ProductsTab;
import forestry.core.items.ItemFruit;
import forestry.api.genetics.DatabaseMode;
import net.minecraft.item.ItemStack;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.arboriculture.ITree;
import forestry.core.genetics.analyzer.DatabasePlugin;

@SideOnly(Side.CLIENT)
public class TreePlugin extends DatabasePlugin<ITree>
{
    public static final TreePlugin INSTANCE;
    protected final Map<String, ItemStack> iconStacks;
    
    private TreePlugin() {
        super(new TreeDatabaseTab(DatabaseMode.ACTIVE), new TreeDatabaseTab(DatabaseMode.INACTIVE), new ProductsTab(ItemFruit.EnumFruit.CHERRY::getStack), new MutationsTab(() -> ModuleArboriculture.getItems().grafter.getItemStack()));
        this.iconStacks = new HashMap<String, ItemStack>();
        final NonNullList<ItemStack> treeList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        ModuleArboriculture.getItems().sapling.addCreativeItems(treeList, false);
        for (final ItemStack treeStack : treeList) {
            final IAlleleTreeSpecies species = TreeGenome.getSpecies(treeStack);
            this.iconStacks.put(species.getUID(), treeStack);
        }
    }
    
    @Override
    public Map<String, ItemStack> getIndividualStacks() {
        return this.iconStacks;
    }
    
    @Override
    public List<String> getHints() {
        return Config.hints.get((Object)"treealyzer");
    }
    
    static {
        INSTANCE = new TreePlugin();
    }
}

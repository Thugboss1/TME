// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import forestry.core.config.Config;
import java.util.List;
import forestry.api.apiculture.IAlleleBeeSpecies;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import java.util.HashMap;
import forestry.api.genetics.IDatabaseTab;
import forestry.core.genetics.analyzer.MutationsTab;
import forestry.core.genetics.analyzer.ProductsTab;
import forestry.apiculture.items.EnumHoneyComb;
import forestry.apiculture.ModuleApiculture;
import forestry.api.genetics.DatabaseMode;
import net.minecraft.item.ItemStack;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.apiculture.IBee;
import forestry.core.genetics.analyzer.DatabasePlugin;

@SideOnly(Side.CLIENT)
public class BeePlugin extends DatabasePlugin<IBee>
{
    public static final BeePlugin INSTANCE;
    protected final Map<String, ItemStack> iconStacks;
    
    private BeePlugin() {
        super(new BeeDatabaseTab(DatabaseMode.ACTIVE), new BeeDatabaseTab(DatabaseMode.INACTIVE), new ProductsTab(() -> ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.HONEY, 1)), new MutationsTab(() -> ModuleApiculture.getItems().frameImpregnated.getItemStack()));
        this.iconStacks = new HashMap<String, ItemStack>();
        final NonNullList<ItemStack> beeList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        ModuleApiculture.getItems().beeDroneGE.addCreativeItems(beeList, false);
        for (final ItemStack beeStack : beeList) {
            final IAlleleBeeSpecies species = BeeGenome.getSpecies(beeStack);
            this.iconStacks.put(species.getUID(), beeStack);
        }
    }
    
    @Override
    public Map<String, ItemStack> getIndividualStacks() {
        return this.iconStacks;
    }
    
    @Override
    public List<String> getHints() {
        return Config.hints.get((Object)"beealyzer");
    }
    
    static {
        INSTANCE = new BeePlugin();
    }
}

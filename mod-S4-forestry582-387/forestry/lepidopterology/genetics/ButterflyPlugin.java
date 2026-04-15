// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.genetics;

import forestry.core.config.Config;
import java.util.List;
import forestry.api.lepidopterology.IAlleleButterflySpecies;
import java.util.Iterator;
import forestry.lepidopterology.ModuleLepidopterology;
import net.minecraft.util.NonNullList;
import java.util.HashMap;
import forestry.api.genetics.IDatabaseTab;
import forestry.core.genetics.analyzer.MutationsTab;
import forestry.api.lepidopterology.EnumFlutterType;
import forestry.api.genetics.DatabaseMode;
import net.minecraft.item.ItemStack;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.lepidopterology.IButterfly;
import forestry.core.genetics.analyzer.DatabasePlugin;

@SideOnly(Side.CLIENT)
public class ButterflyPlugin extends DatabasePlugin<IButterfly>
{
    public static final ButterflyPlugin INSTANCE;
    protected final Map<String, ItemStack> iconStacks;
    
    private ButterflyPlugin() {
        super(new ButterflyDatabaseTab(DatabaseMode.ACTIVE), new ButterflyDatabaseTab(DatabaseMode.INACTIVE), new ButterflyProductsTab(), new MutationsTab(() -> ButterflyDefinition.Glasswing.getMemberStack(EnumFlutterType.COCOON)));
        this.iconStacks = new HashMap<String, ItemStack>();
        final NonNullList<ItemStack> butterflyList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        ModuleLepidopterology.getItems().butterflyGE.addCreativeItems(butterflyList, false);
        for (final ItemStack butterflyStack : butterflyList) {
            final IAlleleButterflySpecies species = ButterflyGenome.getSpecies(butterflyStack);
            this.iconStacks.put(species.getUID(), butterflyStack);
        }
    }
    
    @Override
    public Map<String, ItemStack> getIndividualStacks() {
        return this.iconStacks;
    }
    
    @Override
    public List<String> getHints() {
        return Config.hints.get((Object)"flutterlyzer");
    }
    
    static {
        INSTANCE = new ButterflyPlugin();
    }
}

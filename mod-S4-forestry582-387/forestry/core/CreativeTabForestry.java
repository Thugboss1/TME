// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core;

import forestry.api.core.Tabs;
import forestry.modules.ModuleHelper;
import forestry.api.lepidopterology.EnumFlutterType;
import forestry.lepidopterology.genetics.Butterfly;
import forestry.lepidopterology.genetics.ButterflyDefinition;
import forestry.api.lepidopterology.ButterflyManager;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.arboriculture.genetics.Tree;
import forestry.arboriculture.genetics.TreeDefinition;
import forestry.api.arboriculture.TreeManager;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.apiculture.EnumBeeType;
import forestry.apiculture.genetics.Bee;
import forestry.apiculture.genetics.BeeDefinition;
import forestry.api.apiculture.BeeManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public class CreativeTabForestry extends CreativeTabs
{
    public static final CreativeTabs tabForestry;
    private final int icon;
    
    private CreativeTabForestry(final int icon, final String label) {
        super(label);
        this.icon = icon;
    }
    
    public ItemStack func_151244_d() {
        Item iconItem = null;
        switch (this.icon) {
            case 1: {
                iconItem = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation("forestry", "ffarm"));
                break;
            }
            case 2: {
                return BeeManager.beeRoot.getMemberStack(new Bee(BeeDefinition.FOREST.getGenome()), EnumBeeType.DRONE);
            }
            case 3: {
                return TreeManager.treeRoot.getMemberStack(new Tree(TreeDefinition.Oak.getGenome()), EnumGermlingType.SAPLING);
            }
            case 4: {
                return ButterflyManager.butterflyRoot.getMemberStack(new Butterfly(ButterflyDefinition.Brimstone.getGenome()), EnumFlutterType.BUTTERFLY);
            }
            default: {
                iconItem = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation("forestry", "fertilizerCompound"));
                break;
            }
        }
        if (iconItem == null) {
            iconItem = ModuleCore.getItems().wrench;
        }
        return new ItemStack(iconItem);
    }
    
    public ItemStack func_78016_d() {
        return this.func_151244_d();
    }
    
    static {
        if (ModuleHelper.isEnabled("farming")) {
            Tabs.tabAgriculture = new CreativeTabForestry(1, "agriculture");
        }
        if (ModuleHelper.isEnabled("apiculture")) {
            Tabs.tabApiculture = new CreativeTabForestry(2, "apiculture");
        }
        if (ModuleHelper.isEnabled("arboriculture")) {
            Tabs.tabArboriculture = new CreativeTabForestry(3, "arboriculture");
        }
        if (ModuleHelper.isEnabled("lepidopterology")) {
            Tabs.tabLepidopterology = new CreativeTabForestry(4, "lepidopterology");
        }
        tabForestry = new CreativeTabForestry(0, "forestry");
    }
}

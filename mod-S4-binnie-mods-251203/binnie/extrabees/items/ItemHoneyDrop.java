// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.items;

import forestry.api.genetics.AlleleManager;
import forestry.api.lepidopterology.ButterflyManager;
import forestry.api.arboriculture.TreeManager;
import forestry.api.apiculture.BeeManager;
import forestry.api.core.Tabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import forestry.api.genetics.ISpeciesRoot;
import forestry.core.items.IColoredItem;
import binnie.extrabees.items.types.EnumHoneyDrop;

public class ItemHoneyDrop extends ItemProduct<EnumHoneyDrop> implements IColoredItem
{
    private static final float RESEARCH_SUITABILITY = 0.5f;
    private static final String BOTANY_UID = "rootFlowers";
    
    private void setResearchSuitability(@Nullable final ISpeciesRoot speciesRoot) {
        if (speciesRoot != null) {
            speciesRoot.setResearchSuitability(new ItemStack((Item)this, 1, 32767), 0.5f);
        }
    }
    
    public ItemHoneyDrop() {
        super(EnumHoneyDrop.values());
        this.func_77637_a(Tabs.tabApiculture);
        this.func_77655_b("honey_drop");
        this.setRegistryName("honey_drop");
        BeeManager.beeRoot.setResearchSuitability(new ItemStack((Item)this, 1, 32767), 0.5f);
        this.setResearchSuitability((ISpeciesRoot)TreeManager.treeRoot);
        this.setResearchSuitability((ISpeciesRoot)ButterflyManager.butterflyRoot);
        this.setResearchSuitability(AlleleManager.alleleRegistry.getSpeciesRoot("rootFlowers"));
    }
    
    public int getColorFromItemstack(final ItemStack itemStack, final int tintIndex) {
        final EnumHoneyDrop drop = this.get(itemStack);
        return drop.getSpriteColour(tintIndex);
    }
}

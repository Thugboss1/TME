// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.items;

import binnie.core.Mods;
import binnie.extrabees.modules.ModuleCore;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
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
import binnie.extrabees.items.types.EnumHoneyComb;

public class ItemHoneyComb extends ItemProduct<EnumHoneyComb> implements IColoredItem
{
    private static final float RESEARCH_SUITABILITY = 0.4f;
    private static final String BOTANY_UID = "rootFlowers";
    
    private void setResearchSuitability(@Nullable final ISpeciesRoot speciesRoot) {
        if (speciesRoot != null) {
            speciesRoot.setResearchSuitability(new ItemStack((Item)this, 1, 32767), 0.4f);
        }
    }
    
    public ItemHoneyComb() {
        super(EnumHoneyComb.values());
        this.func_77637_a(Tabs.tabApiculture);
        this.func_77655_b("honey_comb");
        this.setRegistryName("honey_comb");
        BeeManager.beeRoot.setResearchSuitability(new ItemStack((Item)this, 1, 32767), 0.4f);
        this.setResearchSuitability((ISpeciesRoot)TreeManager.treeRoot);
        this.setResearchSuitability((ISpeciesRoot)ButterflyManager.butterflyRoot);
        this.setResearchSuitability(AlleleManager.alleleRegistry.getSpeciesRoot("rootFlowers"));
    }
    
    @SideOnly(Side.CLIENT)
    public int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        final EnumHoneyComb honeyComb = this.get(stack);
        return honeyComb.getSpriteColour(tintIndex);
    }
    
    public static boolean isInvalidComb(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return true;
        }
        if (stack.func_77973_b() != ModuleCore.comb) {
            return false;
        }
        final EnumHoneyComb honeyComb = EnumHoneyComb.get(stack);
        return !honeyComb.isActive();
    }
    
    public enum VanillaComb
    {
        HONEY, 
        COCOA, 
        SIMMERING, 
        STRINGY, 
        FROZEN, 
        DRIPPING, 
        SILKY, 
        PARCHED, 
        MYSTERIOUS, 
        IRRADIATED, 
        POWDERY, 
        REDDENED, 
        DARKENED, 
        OMEGA, 
        WHEATEN, 
        MOSSY, 
        QUARTZ;
        
        public ItemStack get() {
            return new ItemStack(Mods.Forestry.item("bee_combs"), 1, this.ordinal());
        }
    }
}

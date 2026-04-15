// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.compat;

import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.ISpeciesRoot;
import forestry.core.genetics.Genome;
import forestry.api.apiculture.BeeManager;
import net.minecraft.item.ItemStack;
import forestry.core.utils.JeiUtil;
import mezz.jei.api.IModRegistry;
import forestry.apiculture.items.ItemRegistryApiculture;
import net.minecraft.item.Item;
import com.google.common.base.Preconditions;
import forestry.apiculture.ModuleApiculture;
import forestry.modules.ModuleHelper;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class ApicultureJeiPlugin implements IModPlugin
{
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
        if (!ModuleHelper.isEnabled("apiculture")) {
            return;
        }
        final ItemRegistryApiculture items = ModuleApiculture.getItems();
        Preconditions.checkNotNull((Object)items);
        final ISubtypeRegistry.ISubtypeInterpreter beeSubtypeInterpreter = itemStack -> {
            final IAlleleSpecies species = Genome.getSpeciesDirectly(BeeManager.beeRoot, itemStack);
            return (species == null) ? "" : species.getUID();
        };
        subtypeRegistry.registerSubtypeInterpreter((Item)items.beeDroneGE, beeSubtypeInterpreter);
        subtypeRegistry.registerSubtypeInterpreter((Item)items.beePrincessGE, beeSubtypeInterpreter);
        subtypeRegistry.registerSubtypeInterpreter((Item)items.beeQueenGE, beeSubtypeInterpreter);
    }
    
    public void register(final IModRegistry registry) {
        if (!ModuleHelper.isEnabled("apiculture")) {
            return;
        }
        final ItemRegistryApiculture items = ModuleApiculture.getItems();
        Preconditions.checkNotNull((Object)items);
        JeiUtil.addDescription(registry, "frames", items.frameImpregnated, items.frameProven, items.frameUntreated);
        JeiUtil.addDescription(registry, "apiarist.suit", (Item)items.apiaristBoots, (Item)items.apiaristChest, (Item)items.apiaristHat, (Item)items.apiaristLegs);
        JeiUtil.addDescription(registry, items.habitatLocator, items.scoop, items.imprinter);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei;

import forestry.api.genetics.ISpeciesRoot;
import binnie.genetics.api.IItemChargeable;
import binnie.genetics.integration.jei.incubator.IncubatorRecipeWrapper;
import binnie.genetics.machine.incubator.IIncubatorRecipe;
import binnie.genetics.integration.jei.database.DatabaseRecipeMaker;
import binnie.genetics.integration.jei.genepool.GenepoolRecipeMaker;
import binnie.genetics.integration.jei.inoculator.InoculatorRecipeMaker;
import binnie.genetics.integration.jei.sequencer.SequencerRecipeMaker;
import binnie.genetics.integration.jei.polymeriser.PolymeriserRecipeMaker;
import binnie.genetics.integration.jei.isolator.IsolatorRecipeMaker;
import binnie.genetics.integration.jei.incubator.LarvaeIncubatorRecipeMaker;
import java.util.Collection;
import binnie.genetics.machine.incubator.Incubator;
import net.minecraft.item.ItemStack;
import binnie.genetics.machine.AdvGeneticMachine;
import binnie.genetics.machine.GeneticMachine;
import binnie.genetics.machine.LaboratoryMachine;
import mezz.jei.api.IModRegistry;
import binnie.genetics.integration.jei.database.DatabaseRecipeCategory;
import binnie.genetics.integration.jei.genepool.GenepoolRecipeCategory;
import binnie.genetics.integration.jei.inoculator.SplicerRecipeCategory;
import binnie.genetics.integration.jei.inoculator.InoculatorRecipeCategory;
import binnie.genetics.integration.jei.sequencer.SequencerRecipeCategory;
import binnie.genetics.integration.jei.polymeriser.PolymeriserRecipeCategory;
import binnie.genetics.integration.jei.isolator.IsolatorRecipeCategory;
import binnie.genetics.integration.jei.incubator.LarvaeIncubatorRecipeCategory;
import binnie.genetics.integration.jei.incubator.IncubatorRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import java.util.Iterator;
import java.util.List;
import java.util.Arrays;
import binnie.genetics.modules.ModuleCore;
import net.minecraft.item.Item;
import forestry.api.core.ForestryAPI;
import mezz.jei.api.ISubtypeRegistry;
import binnie.core.integration.jei.Drawables;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class GeneticsJeiPlugin implements IModPlugin
{
    public static IJeiHelpers jeiHelpers;
    public static IGuiHelper guiHelper;
    public static Drawables drawables;
    
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
        if (!ForestryAPI.moduleManager.isModuleEnabled("genetics", "genetics.core")) {
            return;
        }
        final List<Item> chargeables = Arrays.asList(ModuleCore.itemSequencer, ModuleCore.itemSerum, ModuleCore.itemSerumArray);
        final ChargeableSubtypeInterpreter chargeableSubtypeInterpreter = new ChargeableSubtypeInterpreter();
        for (final Item chargeable : chargeables) {
            subtypeRegistry.registerSubtypeInterpreter(chargeable, (ISubtypeRegistry.ISubtypeInterpreter)chargeableSubtypeInterpreter);
        }
    }
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        if (!ForestryAPI.moduleManager.isModuleEnabled("genetics", "genetics.machines")) {
            return;
        }
        GeneticsJeiPlugin.jeiHelpers = registry.getJeiHelpers();
        GeneticsJeiPlugin.guiHelper = GeneticsJeiPlugin.jeiHelpers.getGuiHelper();
        GeneticsJeiPlugin.drawables = Drawables.getDrawables(GeneticsJeiPlugin.guiHelper);
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new IncubatorRecipeCategory(), (IRecipeCategory)new LarvaeIncubatorRecipeCategory(), (IRecipeCategory)new IsolatorRecipeCategory(), (IRecipeCategory)new PolymeriserRecipeCategory(), (IRecipeCategory)new SequencerRecipeCategory(), (IRecipeCategory)new InoculatorRecipeCategory(), (IRecipeCategory)new SplicerRecipeCategory(), (IRecipeCategory)new GenepoolRecipeCategory(), (IRecipeCategory)new DatabaseRecipeCategory() });
    }
    
    public void register(final IModRegistry registry) {
        if (!ForestryAPI.moduleManager.isModuleEnabled("genetics", "genetics.machines")) {
            return;
        }
        registry.addRecipeCatalyst((Object)LaboratoryMachine.Incubator.get(1), new String[] { "binnie.genetics.incubator", "binnie.genetics.incubator.bees" });
        registry.addRecipeCatalyst((Object)GeneticMachine.Isolator.get(1), new String[] { "binnie.genetics.isolator" });
        registry.addRecipeCatalyst((Object)GeneticMachine.Polymeriser.get(1), new String[] { "binnie.genetics.polymeriser" });
        registry.addRecipeCatalyst((Object)GeneticMachine.Sequencer.get(1), new String[] { "binnie.genetics.sequencer" });
        registry.addRecipeCatalyst((Object)GeneticMachine.Inoculator.get(1), new String[] { "binnie.genetics.inoculator" });
        registry.addRecipeCatalyst((Object)AdvGeneticMachine.Splicer.get(1), new String[] { "binnie.genetics.splicer" });
        registry.addRecipeCatalyst((Object)LaboratoryMachine.Genepool.get(1), new String[] { "binnie.genetics.genepool" });
        registry.addRecipeCatalyst((Object)new ItemStack((Item)ModuleCore.database), new String[] { "binnie.genetics.database" });
        registry.addRecipeCatalyst((Object)new ItemStack((Item)ModuleCore.database, 1, 1), new String[] { "binnie.genetics.database" });
        registry.addRecipes((Collection)Incubator.getRecipes(), "binnie.genetics.incubator");
        registry.addRecipes((Collection)LarvaeIncubatorRecipeMaker.create(Incubator.getLarvaeRecipe()), "binnie.genetics.incubator");
        registry.addRecipes((Collection)IsolatorRecipeMaker.create(), "binnie.genetics.isolator");
        registry.addRecipes((Collection)PolymeriserRecipeMaker.create(), "binnie.genetics.polymeriser");
        registry.addRecipes((Collection)SequencerRecipeMaker.create(), "binnie.genetics.sequencer");
        registry.addRecipes((Collection)InoculatorRecipeMaker.create(), "binnie.genetics.inoculator");
        registry.addRecipes((Collection)GenepoolRecipeMaker.create(), "binnie.genetics.genepool");
        registry.addRecipes((Collection)DatabaseRecipeMaker.create(), "binnie.genetics.database");
        registry.handleRecipes((Class)IIncubatorRecipe.class, IncubatorRecipeWrapper::new, "binnie.genetics.incubator");
    }
    
    private static class ChargeableSubtypeInterpreter implements ISubtypeRegistry.ISubtypeInterpreter
    {
        public String apply(final ItemStack itemStack) {
            final Item item = itemStack.func_77973_b();
            if (item instanceof IItemChargeable) {
                final IItemChargeable itemChargeable = (IItemChargeable)item;
                final boolean fullyCharged = itemChargeable.getCharges(itemStack) == itemChargeable.getMaxCharges(itemStack);
                final String info = fullyCharged ? "charged" : "uncharged";
                final ISpeciesRoot root = itemChargeable.getSpeciesRoot(itemStack);
                if (root != null) {
                    return info + ':' + root.getUID();
                }
            }
            return "";
        }
    }
}

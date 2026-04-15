// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import net.minecraft.block.Block;
import forestry.api.farming.IFarmRegistry;
import net.minecraft.block.properties.IProperty;
import forestry.farming.logic.farmables.FarmableAgingCrop;
import forestry.farming.logic.farmables.FarmableRusticSapling;
import net.minecraft.item.ItemStack;
import forestry.farming.logic.farmables.FarmableRusticGrape;
import forestry.api.farming.IFarmable;
import forestry.core.fluids.Fluids;
import forestry.api.recipes.RecipeManagers;
import forestry.api.core.ForestryAPI;
import net.minecraft.block.properties.PropertyInteger;
import com.google.common.collect.ImmutableList;
import forestry.api.modules.ForestryModule;

@ForestryModule(containerID = "forestry_compat", moduleID = "rustic", name = "rustic", author = "Nedelosk", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.rustic.description")
public class PluginRustic extends CompatPlugin
{
    public PluginRustic() {
        super("Rustic", "rustic");
    }
    
    @Override
    public void registerRecipes() {
        final ImmutableList<String> fruits = (ImmutableList<String>)ImmutableList.of((Object)"tomato", (Object)"chili_pepper");
        final ImmutableList<String> crops = (ImmutableList<String>)ImmutableList.of((Object)"tomato", (Object)"chili");
        final PropertyInteger cropAge = PropertyInteger.func_177719_a("age", 0, 3);
        final int seedAmount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.seed");
        final int juiceAmount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.apple");
        final IFarmRegistry farmRegistry = ForestryAPI.farmRegistry;
        final ItemStack grapes = this.getItemStack("grapes");
        final ItemStack grapeSeeds = this.getItemStack("grape_stem");
        final Block grapeLeaves = this.getBlock("grape_leaves");
        if (grapeSeeds != null) {
            RecipeManagers.squeezerManager.addRecipe(10, grapeSeeds, Fluids.SEED_OIL.getFluid(seedAmount));
        }
        if (grapes != null) {
            RecipeManagers.squeezerManager.addRecipe(10, grapes, Fluids.JUICE.getFluid(juiceAmount / 12));
        }
        if (grapeLeaves != null) {
            farmRegistry.registerFarmables("farmOrchard", new FarmableRusticGrape(grapeLeaves));
        }
        final ItemStack sapling = this.getItemStack("sapling");
        final ItemStack ironBerries = this.getItemStack("ironberries");
        final ItemStack olives = this.getItemStack("olives");
        if (sapling != null && ironBerries != null && olives != null) {
            farmRegistry.registerFarmables("farmArboreal", new FarmableRusticSapling(sapling.func_77973_b(), new ItemStack[] { ironBerries, olives }));
        }
        for (int i = 0; i < fruits.size(); ++i) {
            final String fruitName = (String)fruits.get(i);
            final ItemStack seeds = this.getItemStack(fruitName + "_seeds");
            final Block block = this.getBlock((String)crops.get(i) + "_crop");
            final ItemStack fruit = this.getItemStack(fruitName);
            if (seeds != null) {
                RecipeManagers.squeezerManager.addRecipe(10, seeds, Fluids.SEED_OIL.getFluid(seedAmount));
            }
            if (fruit != null) {
                RecipeManagers.squeezerManager.addRecipe(10, fruit, Fluids.JUICE.getFluid(juiceAmount / 25));
            }
            if (seeds != null && block != null) {
                farmRegistry.registerFarmables("farmOrchard", new FarmableAgingCrop(seeds, block, fruit, (IProperty<Integer>)cropAge, 3, 2));
            }
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import forestry.api.farming.IFarmRegistry;
import net.minecraft.block.properties.IProperty;
import forestry.farming.logic.farmables.FarmableAgingCrop;
import net.minecraft.block.BlockCrops;
import forestry.api.farming.IFarmable;
import forestry.core.fluids.Fluids;
import forestry.api.recipes.RecipeManagers;
import forestry.api.core.ForestryAPI;
import com.google.common.collect.ImmutableList;
import forestry.api.modules.ForestryModule;

@ForestryModule(containerID = "forestry_compat", moduleID = "roots", name = "Roots", author = "Nedelosk", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.roots.description")
public class PluginRoots extends CompatPlugin
{
    public PluginRoots() {
        super("Roots", "roots");
    }
    
    @Override
    public void registerRecipes() {
        final ImmutableList<String> crops = (ImmutableList<String>)ImmutableList.of((Object)"moonglow", (Object)"terra_moss", (Object)"aubergine");
        final ImmutableList<String> seeds = (ImmutableList<String>)ImmutableList.of((Object)"moontinged_seed", (Object)"terra_moss_spore", (Object)"aubergine_seeds");
        final ImmutableList<String> fruits = (ImmutableList<String>)ImmutableList.of((Object)"moonglow_leaf", (Object)"terra_moss_ball", (Object)"aubergine_item");
        final IFarmRegistry farmRegistry = ForestryAPI.farmRegistry;
        final int seedAmount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.seed");
        final int juiceAmount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.apple") / 25;
        for (int i = 0; i < fruits.size(); ++i) {
            final ItemStack seed = this.getItemStack((String)seeds.get(i));
            final Block block = this.getBlock((String)crops.get(i));
            final ItemStack fruit = this.getItemStack((String)fruits.get(i));
            if (seed != null && i != 1) {
                RecipeManagers.squeezerManager.addRecipe(10, seed, Fluids.SEED_OIL.getFluid(seedAmount));
            }
            if (fruit != null && i == 2) {
                RecipeManagers.squeezerManager.addRecipe(10, fruit, Fluids.JUICE.getFluid(juiceAmount));
            }
            if (seed != null && block != null) {
                farmRegistry.registerFarmables("farmCrops", new FarmableAgingCrop(seed, block, fruit, (IProperty<Integer>)BlockCrops.field_176488_a, 7, 0));
            }
        }
    }
}

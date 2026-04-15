// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import net.minecraft.block.Block;
import forestry.api.farming.IFarmable;
import net.minecraft.block.properties.IProperty;
import forestry.farming.logic.farmables.FarmableAgingCrop;
import net.minecraft.block.BlockCrops;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.Fluid;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import forestry.api.recipes.RecipeManagers;
import java.util.Arrays;
import net.minecraft.item.Item;
import forestry.core.fluids.Fluids;
import forestry.api.core.ForestryAPI;
import forestry.modules.ModuleHelper;
import forestry.api.modules.ForestryModule;

@ForestryModule(containerID = "forestry_compat", moduleID = "actuallyadditions", name = "Actually Additions", author = "Ellpeck", url = "http://ellpeck.de/actadd", unlocalizedDescription = "for.module.actuallyadditions.description")
public class PluginActuallyAdditions extends CompatPlugin
{
    private static final String ACT_ADD = "actuallyadditions";
    
    public PluginActuallyAdditions() {
        super("Actually Additions", "actuallyadditions");
    }
    
    @Override
    public void registerRecipes() {
        final Item canolaSeed = this.getItem("item_canola_seed");
        final Item flaxSeed = this.getItem("item_flax_seed");
        final Item riceSeed = this.getItem("item_rice_seed");
        final Item coffeeSeed = this.getItem("item_coffee_seed");
        if (ModuleHelper.isEnabled("farming")) {
            this.registerSeedPlant(canolaSeed, "block_canola");
            this.registerSeedPlant(flaxSeed, "block_flax");
            this.registerSeedPlant(riceSeed, "block_rice");
            this.registerSeedPlant(coffeeSeed, "block_coffee");
        }
        final int amount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.seed");
        final FluidStack seedFluid = Fluids.SEED_OIL.getFluid(amount);
        if (seedFluid != null) {
            for (final Item seed : Arrays.asList(canolaSeed, flaxSeed, riceSeed, coffeeSeed)) {
                if (seed != null) {
                    RecipeManagers.squeezerManager.addRecipe(10, new ItemStack(seed), seedFluid);
                }
            }
        }
        final Fluid canolaOil = this.getFluid("canolaoil");
        if (canolaOil != null) {
            final Item misc = this.getItem("item_misc");
            if (misc != null) {
                final ItemStack canola = new ItemStack(misc, 1, 13);
                RecipeManagers.squeezerManager.addRecipe(15, canola, new FluidStack(canolaOil, 80));
            }
            final Fluid oil = this.getFluid("refinedcanolaoil");
            if (oil != null) {
                RecipeManagers.stillManager.addRecipe(200, new FluidStack(canolaOil, 5), new FluidStack(oil, 5));
            }
        }
    }
    
    private void registerSeedPlant(@Nullable final Item seedItem, final String blockName) {
        if (seedItem != null) {
            final Block plantBlock = this.getBlock(blockName);
            if (plantBlock != null) {
                final FarmableAgingCrop crop = new FarmableAgingCrop(new ItemStack(seedItem), plantBlock, (IProperty<Integer>)BlockCrops.field_176488_a, 7, 0);
                ForestryAPI.farmRegistry.registerFarmables("farmCrops", crop);
            }
        }
    }
}

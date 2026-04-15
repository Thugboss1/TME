// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.properties.PropertyInteger;
import forestry.api.farming.IFarmRegistry;
import forestry.core.fluids.Fluids;
import forestry.api.recipes.RecipeManagers;
import forestry.farming.logic.farmables.FarmableDoubleCrop;
import forestry.api.farming.IFarmable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockCrops;
import net.minecraft.block.properties.PropertyBool;
import forestry.api.core.ForestryAPI;
import forestry.api.modules.ForestryModule;

@ForestryModule(containerID = "forestry_compat", moduleID = "betterwithmods", name = "Better With Mods", author = "Nedelosk", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.betterwithmods.description")
public class PluginBetterWithMods extends CompatPlugin
{
    public PluginBetterWithMods() {
        super("Better With Mods", "betterwithmods");
    }
    
    @Override
    public void registerRecipes() {
        final IFarmRegistry farmRegistry = ForestryAPI.farmRegistry;
        final int seedAmount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.seed");
        final PropertyBool TOP = PropertyBool.func_177716_a("top");
        final PropertyInteger AGE = BlockCrops.field_176488_a;
        final ItemStack hempSeed = this.getItemStack("hemp");
        final Block hempCrop = this.getBlock("hemp");
        if (hempSeed != null && hempCrop != null) {
            final IBlockState defaultState = hempCrop.func_176223_P();
            final IBlockState planted = defaultState.func_177226_a((IProperty)AGE, (Comparable)0).func_177226_a((IProperty)TOP, (Comparable)false);
            final IBlockState mature = defaultState.func_177226_a((IProperty)AGE, (Comparable)7).func_177226_a((IProperty)TOP, (Comparable)false);
            final IBlockState topMature = defaultState.func_177226_a((IProperty)AGE, (Comparable)7).func_177226_a((IProperty)TOP, (Comparable)true);
            farmRegistry.registerFarmables("farmCrops", new FarmableDoubleCrop(hempSeed, planted, mature, topMature, true));
            RecipeManagers.squeezerManager.addRecipe(10, hempSeed, Fluids.SEED_OIL.getFluid(seedAmount));
        }
    }
}

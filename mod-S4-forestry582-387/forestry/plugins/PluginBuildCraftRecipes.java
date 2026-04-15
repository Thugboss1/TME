// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import net.minecraftforge.fml.common.Optional;
import buildcraft.api.mj.MjAPI;
import forestry.core.fluids.Fluids;
import buildcraft.api.recipes.BuildcraftRecipeRegistry;
import forestry.core.utils.ModUtil;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry_compat", moduleID = "buildcraft.recipes", name = "BuildCraft 6 Recipes", author = "SirSengir", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.buildcraft6.description")
public class PluginBuildCraftRecipes extends BlankForestryModule
{
    @Override
    public boolean isAvailable() {
        return ModUtil.isModLoaded("buildcraftlib", "[7.99.17,8.0)");
    }
    
    @Override
    public String getFailMessage() {
        return "Compatible BuildCraftAPI|recipes version not found";
    }
    
    @Optional.Method(modid = "buildcraftlib")
    @Override
    public void registerRecipes() {
        BuildcraftRecipeRegistry.refineryRecipes.addDistillationRecipe(Fluids.BIOMASS.getFluid(10), Fluids.BIO_ETHANOL.getFluid(0), Fluids.BIO_ETHANOL.getFluid(3), 20L * MjAPI.MJ);
    }
}

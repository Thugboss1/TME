// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import forestry.core.utils.Log;
import forestry.core.recipes.RecipeUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import forestry.core.ModuleCore;
import forestry.core.utils.ModUtil;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry_compat", moduleID = "buildcraft.transport", name = "BuildCraft 6 Transport", author = "mezz", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.buildcraft6.description")
public class PluginBuildCraftTransport extends BlankForestryModule
{
    private static final String BCT = "buildcrafttransport";
    
    @Override
    public boolean isAvailable() {
        return ModUtil.isModLoaded("buildcrafttransport");
    }
    
    @Override
    public String getFailMessage() {
        return "buildcrafttransport not found";
    }
    
    @Override
    public void registerRecipes() {
        final Item beeswax = ModuleCore.getItems().beeswax;
        final Item pipeWaterproof = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation("buildcrafttransport", "waterproof"));
        if (pipeWaterproof != null) {
            RecipeUtil.addShapelessRecipe("pipe_waterproof", new ItemStack(pipeWaterproof), beeswax);
        }
        else {
            Log.warning("No BuildCraft pipe waterproof found.", new Object[0]);
        }
    }
}

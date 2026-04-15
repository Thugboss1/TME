// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.charcoal.jei;

import forestry.api.arboriculture.ICharcoalManager;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import forestry.arboriculture.ModuleCharcoal;
import java.util.Collection;
import forestry.arboriculture.charcoal.CharcoalPileWall;
import forestry.api.arboriculture.TreeManager;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.recipe.IRecipeCategory;
import net.minecraft.util.ResourceLocation;
import forestry.api.core.ForestryAPI;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class CharcoalJeiPlugin implements IModPlugin
{
    public static final String RECIPE_UID = "forestry.charcoal.pile";
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        if (!ForestryAPI.enabledModules.contains(new ResourceLocation("forestry", "charcoal"))) {
            return;
        }
        final IGuiHelper guiHelper = registry.getJeiHelpers().getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new CharcoalPileWallCategory(guiHelper) });
    }
    
    public void register(final IModRegistry registry) {
        final ICharcoalManager charcoalManager = TreeManager.charcoalManager;
        if (!ForestryAPI.enabledModules.contains(new ResourceLocation("forestry", "charcoal")) || charcoalManager == null) {
            return;
        }
        registry.handleRecipes((Class)CharcoalPileWall.class, CharcoalPileWallWrapper::new, "forestry.charcoal.pile");
        registry.addRecipes((Collection)charcoalManager.getWalls(), "forestry.charcoal.pile");
        registry.addRecipeCatalyst((Object)new ItemStack((Block)ModuleCharcoal.getBlocks().woodPile), new String[] { "forestry.charcoal.pile" });
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.compat;

import net.minecraft.nbt.NBTTagCompound;
import forestry.farming.models.EnumFarmBlockTexture;
import net.minecraft.item.ItemStack;
import forestry.farming.blocks.BlockRegistryFarming;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import forestry.farming.ModuleFarming;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import forestry.core.circuits.EnumCircuitBoardType;
import forestry.core.ModuleCore;
import java.util.Collection;
import forestry.modules.ModuleHelper;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class FarmingJeiPlugin implements IModPlugin
{
    public void register(final IModRegistry registry) {
        if (!ModuleHelper.isEnabled("farming")) {
            return;
        }
        registry.addRecipes((Collection)FarmingInfoRecipeMaker.getRecipes(), "forestry.farming");
        registry.addRecipeCatalyst((Object)ModuleCore.getItems().circuitboards.get(EnumCircuitBoardType.INTRICATE), new String[] { "forestry.farming" });
    }
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        if (!ModuleHelper.isEnabled("farming")) {
            return;
        }
        final IGuiHelper guiHelper = registry.getJeiHelpers().getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new FarmingInfoRecipeCategory(guiHelper) });
    }
    
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
        if (!ModuleHelper.isEnabled("farming")) {
            return;
        }
        final BlockRegistryFarming blocks = ModuleFarming.getBlocks();
        final Item farmBlock = Item.func_150898_a((Block)blocks.farm);
        subtypeRegistry.registerSubtypeInterpreter(farmBlock, itemStack -> {
            final NBTTagCompound nbt = itemStack.func_77978_p();
            final EnumFarmBlockTexture texture = EnumFarmBlockTexture.getFromCompound(nbt);
            return itemStack.func_77952_i() + "." + texture.getUid();
        });
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.dynamo.numismatic;

import javax.annotation.Nonnull;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import cofh.core.inventory.ComparableItemStack;
import cofh.thermalexpansion.util.managers.dynamo.NumismaticManager;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import cofh.thermalexpansion.block.dynamo.BlockDynamo;
import cofh.thermalexpansion.item.ItemAugment;
import java.util.Collection;
import mezz.jei.api.IModRegistry;

public class NumismaticFuelCategoryGem extends NumismaticFuelCategory
{
    public static void initialize(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipes((Collection)getRecipes(guiHelper), "thermalexpansion.numismatic_gem");
        registry.addRecipeCatalyst((Object)ItemAugment.dynamoNumismaticGem, new String[] { "thermalexpansion.numismatic_gem" });
        registry.addRecipeCatalyst((Object)BlockDynamo.dynamoNumismatic, new String[] { "thermalexpansion.numismatic_gem" });
    }
    
    public static List<NumismaticFuelWrapper> getRecipes(final IGuiHelper guiHelper) {
        final List<NumismaticFuelWrapper> recipes = new ArrayList<NumismaticFuelWrapper>();
        for (final ComparableItemStack fuel : NumismaticManager.getGemFuels()) {
            final ItemStack fuelStack = fuel.toItemStack();
            recipes.add(new NumismaticFuelWrapper(guiHelper, fuelStack, NumismaticManager.getGemFuelEnergy(fuelStack), "thermalexpansion.numismatic_gem"));
        }
        return recipes;
    }
    
    public NumismaticFuelCategoryGem(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.localizedName = StringHelper.localize("item.thermalexpansion.augment.dynamoNumismaticGem.name");
    }
    
    @Nonnull
    @Override
    public String getUid() {
        return "thermalexpansion.numismatic_gem";
    }
}

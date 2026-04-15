// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import forestry.core.blocks.BlockRegistryCore;
import forestry.core.items.ItemRegistryCore;
import java.util.Iterator;
import java.util.List;
import mezz.jei.api.ingredients.IIngredientBlacklist;
import mezz.jei.api.IJeiHelpers;
import net.minecraft.block.Block;
import forestry.core.utils.JeiUtil;
import net.minecraft.item.Item;
import forestry.core.ModuleCore;
import net.minecraft.item.ItemStack;
import forestry.modules.ModuleManager;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class ForestryJeiPlugin implements IModPlugin
{
    public void register(final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IIngredientBlacklist ingredientBlacklist = jeiHelpers.getIngredientBlacklist();
        final List<ItemStack> hiddenItems = ModuleManager.getInternalHandler().getHiddenItems();
        for (final ItemStack hiddenItem : hiddenItems) {
            ingredientBlacklist.addIngredientToBlacklist((Object)hiddenItem);
        }
        final ItemRegistryCore items = ModuleCore.getItems();
        JeiUtil.addDescription(registry, items.solderingIron, items.circuitboards, items.tubes, items.pipette, items.kitPickaxe, items.kitShovel, items.fertilizerCompound);
        final BlockRegistryCore blocks = ModuleCore.getBlocks();
        JeiUtil.addDescription(registry, blocks.analyzer, blocks.bogEarth, blocks.escritoire, blocks.humus);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import net.minecraft.init.Items;
import net.minecraft.block.Block;
import java.util.List;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import net.minecraft.item.Item;
import mezz.jei.api.IModRegistry;

public class JeiUtil
{
    public static void addDescription(final IModRegistry registry, final String itemKey, final Item... items) {
        final List<ItemStack> itemStacks = new ArrayList<ItemStack>();
        for (final Item item : items) {
            itemStacks.add(new ItemStack(item, 1, 32767));
        }
        registry.addIngredientInfo((List)itemStacks, (Class)ItemStack.class, new String[] { "for.jei.description." + itemKey });
    }
    
    public static void addDescription(final IModRegistry registry, final Block... blocks) {
        for (final Block block : blocks) {
            final Item item = Item.func_150898_a(block);
            if (item != Items.field_190931_a) {
                addDescription(registry, item);
            }
            else {
                Log.error("No item for block {}", block);
            }
        }
    }
    
    public static void addDescription(final IModRegistry registry, final Item... items) {
        for (final Item item : items) {
            addDescription(registry, item);
        }
    }
    
    public static void addDescription(final IModRegistry registry, final Item item) {
        final String resourcePath = item.getRegistryName().func_110623_a();
        addDescription(registry, item, resourcePath);
    }
    
    public static void addDescription(final IModRegistry registry, final Item item, final String itemKey) {
        final ItemStack itemStack = new ItemStack(item, 1, 32767);
        registry.addIngredientInfo((Object)itemStack, (Class)ItemStack.class, new String[] { "for.jei.description." + itemKey });
    }
}

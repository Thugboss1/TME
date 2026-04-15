// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.common.items.ItemSpeedloader;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.crafting.CraftingHelper;
import blusunrize.immersiveengineering.api.tool.BulletHandler;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraftforge.oredict.ShapedOreRecipe;

public class RecipeSpeeloader extends ShapedOreRecipe
{
    public RecipeSpeeloader() {
        super((ResourceLocation)null, new ItemStack((Item)IEContent.itemSpeedloader), CraftingHelper.parseShaped(new Object[] { "BBB", "BSB", "BBB", 'S', IEContent.itemSpeedloader, 'B', BulletHandler.getBulletStack("casull") }));
    }
    
    public ItemStack func_77572_b(final InventoryCrafting matrix) {
        final ItemStack speedloader = matrix.func_70301_a(4);
        if (!speedloader.func_190926_b() && speedloader.func_77973_b() instanceof ItemSpeedloader && ((ItemSpeedloader)speedloader.func_77973_b()).isEmpty(speedloader)) {
            final ItemStack out = speedloader.func_77946_l();
            final NonNullList<ItemStack> fill = (NonNullList<ItemStack>)NonNullList.func_191197_a(8, (Object)ItemStack.field_190927_a);
            for (int i = 0; i < 8; ++i) {
                final int j = (i >= 4) ? (i + 1) : i;
                fill.set(i, (Object)Utils.copyStackWithAmount(matrix.func_70301_a(j), 1));
            }
            ((ItemSpeedloader)out.func_77973_b()).setContainedItems(out, fill);
            return out;
        }
        return ItemStack.field_190927_a;
    }
}

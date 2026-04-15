// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.client.page;

import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.item.Item;
import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockArcFurnace;
import net.minecraft.item.ItemStack;
import flaxbeard.immersivepetroleum.common.IPContent;
import com.google.common.collect.ArrayListMultimap;
import blusunrize.lib.manual.ManualInstance;
import blusunrize.lib.manual.ManualPages;

public class ManualPageSchematicCrafting extends ManualPages.Crafting
{
    public ManualPageSchematicCrafting(final ManualInstance manual, final String text, final Object stack) {
        super(manual, text, new Object[] { stack });
        final ArrayListMultimap<Object, ManualPages.PositionedItemStack[]> recipes = (ArrayListMultimap<Object, ManualPages.PositionedItemStack[]>)ArrayListMultimap.create();
        final int xBase = 15;
        final ItemStack schematic = new ItemStack(IPContent.itemProjector);
        ItemNBTHelper.setString(schematic, "multiblock", MultiblockArcFurnace.instance.getUniqueName());
        final ManualPages.PositionedItemStack[] pIngredients = new ManualPages.PositionedItemStack[10];
        for (int hh = 0; hh < 3; ++hh) {
            for (int ww = 0; ww < 3; ++ww) {
                pIngredients[hh * 3 + ww] = new ManualPages.PositionedItemStack((Object)null, xBase + ww * 18, hh * 18);
            }
        }
        pIngredients[0] = new ManualPages.PositionedItemStack((Object)new ItemStack((Item)IEContent.itemTool, 1, 3), xBase, 0);
        pIngredients[1] = new ManualPages.PositionedItemStack((Object)new ItemStack(IPContent.itemProjector, 1, 0), xBase + 18, 0);
        pIngredients[9] = new ManualPages.PositionedItemStack((Object)schematic, xBase + 54 + 18, 19);
        recipes.put(stack, (Object)pIngredients);
        ReflectionHelper.setPrivateValue((Class)ManualPages.Crafting.class, (Object)this, (Object)recipes, 1);
        ReflectionHelper.setPrivateValue((Class)ManualPages.Crafting.class, (Object)this, (Object)new int[] { 54 }, 3);
    }
    
    public void recalculateCraftingRecipes() {
    }
}

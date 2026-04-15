// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.morphtool.proxy;

import vazkii.morphtool.MorphingHandler;
import net.minecraftforge.common.MinecraftForge;
import vazkii.arl.recipe.RecipeHandler;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import vazkii.morphtool.ModItems;

public class CommonProxy
{
    public void preInit() {
        ModItems.init();
        RecipeHandler.addShapedRecipe(new ItemStack(ModItems.tool), new Object[] { " GB", " IR", "I  ", 'G', new ItemStack(Items.field_151100_aR, 1, EnumDyeColor.GREEN.func_176767_b()), 'B', new ItemStack(Items.field_151100_aR, 1, EnumDyeColor.BLUE.func_176767_b()), 'R', new ItemStack(Items.field_151100_aR, 1, EnumDyeColor.RED.func_176767_b()), 'I', new ItemStack(Items.field_151042_j) });
        MinecraftForge.EVENT_BUS.register((Object)MorphingHandler.INSTANCE);
    }
    
    public void updateEquippedItem() {
    }
}

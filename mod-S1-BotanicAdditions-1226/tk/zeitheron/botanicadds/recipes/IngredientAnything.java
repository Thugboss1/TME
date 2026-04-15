// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.recipes;

import net.minecraft.item.Item;
import java.util.Collection;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

public class IngredientAnything extends Ingredient
{
    ItemStack[] items;
    
    public IngredientAnything() {
        super(new ItemStack[0]);
    }
    
    public boolean apply(final ItemStack p_apply_1_) {
        return true;
    }
    
    public ItemStack[] func_193365_a() {
        if (this.items == null) {
            this.items = (ItemStack[])index().toArray((Object[])new ItemStack[0]);
        }
        return this.items;
    }
    
    public static NonNullList<ItemStack> index() {
        final NonNullList<ItemStack> items = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        ForgeRegistries.ITEMS.forEach(item -> {
            final NonNullList<ItemStack> sb = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            try {
                item.func_150895_a(CreativeTabs.field_78027_g, (NonNullList)sb);
            }
            catch (final Throwable t2) {}
            items.addAll((Collection)sb);
            return;
        });
        return items;
    }
}

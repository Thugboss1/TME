// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Comparator;
import it.unimi.dsi.fastutil.ints.IntComparators;
import net.minecraft.client.util.RecipeItemHelper;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import javax.annotation.Nonnull;
import java.util.Iterator;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.oredict.OreDictionary;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.Ingredient;

public class IngredientMultiOre extends Ingredient
{
    private NonNullList<ItemStack>[] ores;
    private IntList itemIds;
    private ItemStack[] array;
    
    public IngredientMultiOre(final String... ores) {
        super(0);
        this.itemIds = null;
        this.array = null;
        this.ores = (NonNullList<ItemStack>[])new NonNullList[ores.length];
        for (int i = 0; i < ores.length; ++i) {
            this.ores[i] = (NonNullList<ItemStack>)OreDictionary.getOres(ores[i]);
        }
    }
    
    private int totalSize() {
        int i = 0;
        for (final NonNullList<ItemStack> list : this.ores) {
            i += list.size();
        }
        return i;
    }
    
    @Nonnull
    public ItemStack[] func_193365_a() {
        if (this.array == null || this.array.length != this.totalSize()) {
            final NonNullList<ItemStack> lst = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            for (final NonNullList<ItemStack> list : this.ores) {
                for (final ItemStack stack : list) {
                    if (stack.func_77960_j() == 32767) {
                        stack.func_77973_b().func_150895_a(CreativeTabs.field_78027_g, (NonNullList)lst);
                    }
                    else {
                        lst.add((Object)stack);
                    }
                }
            }
            this.array = (ItemStack[])lst.toArray((Object[])new ItemStack[lst.size()]);
        }
        return this.array;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public IntList func_194139_b() {
        if (this.itemIds == null || this.itemIds.size() != this.totalSize()) {
            this.itemIds = (IntList)new IntArrayList(this.totalSize());
            for (final NonNullList<ItemStack> list : this.ores) {
                for (final ItemStack stack : list) {
                    if (stack.func_77960_j() == 32767) {
                        final NonNullList<ItemStack> lst = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                        stack.func_77973_b().func_150895_a(CreativeTabs.field_78027_g, (NonNullList)lst);
                        for (final ItemStack item : lst) {
                            this.itemIds.add(RecipeItemHelper.func_194113_b(item));
                        }
                    }
                    else {
                        this.itemIds.add(RecipeItemHelper.func_194113_b(stack));
                    }
                }
            }
            this.itemIds.sort((Comparator)IntComparators.NATURAL_COMPARATOR);
        }
        return this.itemIds;
    }
    
    public boolean apply(@Nullable final ItemStack input) {
        if (input == null) {
            return false;
        }
        for (final NonNullList<ItemStack> list : this.ores) {
            for (final ItemStack stack : list) {
                if (OreDictionary.itemMatches(stack, input, false)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    protected void invalidate() {
        this.itemIds = null;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.recipe;

import javax.annotation.Nullable;
import java.util.Comparator;
import it.unimi.dsi.fastutil.ints.IntComparators;
import net.minecraft.client.util.RecipeItemHelper;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import javax.annotation.Nonnull;
import java.util.Iterator;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.oredict.OreDictionary;
import java.util.function.Predicate;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.Ingredient;

public class BlacklistOreIngredient extends Ingredient
{
    private NonNullList<ItemStack> ores;
    private IntList itemIds;
    private ItemStack[] array;
    private Predicate<ItemStack> predicate;
    private int lastSizeA;
    private int lastSizeL;
    
    public BlacklistOreIngredient(final String ore, final Predicate<ItemStack> predicate) {
        super(0);
        this.itemIds = null;
        this.array = null;
        this.lastSizeA = -1;
        this.lastSizeL = -1;
        this.ores = (NonNullList<ItemStack>)OreDictionary.getOres(ore);
        this.predicate = predicate.negate();
    }
    
    @Nonnull
    public ItemStack[] func_193365_a() {
        if (this.array == null || this.lastSizeA != this.ores.size()) {
            final NonNullList<ItemStack> lst = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            for (final ItemStack itemstack : this.ores) {
                if (itemstack.func_77960_j() == 32767) {
                    final NonNullList<ItemStack> newList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                    itemstack.func_77973_b().func_150895_a(CreativeTabs.field_78027_g, (NonNullList)newList);
                    for (final ItemStack stack : newList) {
                        if (this.predicate.test(stack)) {
                            lst.add((Object)stack);
                        }
                    }
                }
                else {
                    if (!this.predicate.test(itemstack)) {
                        continue;
                    }
                    lst.add((Object)itemstack);
                }
            }
            this.array = (ItemStack[])lst.toArray((Object[])new ItemStack[0]);
            this.lastSizeA = this.ores.size();
        }
        return this.array;
    }
    
    @Nonnull
    public IntList func_194139_b() {
        if (this.itemIds == null || this.lastSizeL != this.ores.size()) {
            this.itemIds = (IntList)new IntArrayList(this.ores.size());
            for (final ItemStack itemstack : this.ores) {
                if (itemstack.func_77960_j() == 32767) {
                    final NonNullList<ItemStack> lst = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                    itemstack.func_77973_b().func_150895_a(CreativeTabs.field_78027_g, (NonNullList)lst);
                    for (final ItemStack item : lst) {
                        if (this.predicate.test(item)) {
                            this.itemIds.add(RecipeItemHelper.func_194113_b(item));
                        }
                    }
                }
                else {
                    if (!this.predicate.test(itemstack)) {
                        continue;
                    }
                    this.itemIds.add(RecipeItemHelper.func_194113_b(itemstack));
                }
            }
            this.itemIds.sort((Comparator)IntComparators.NATURAL_COMPARATOR);
            this.lastSizeL = this.ores.size();
        }
        return this.itemIds;
    }
    
    public boolean apply(@Nullable final ItemStack input) {
        if (input == null || !this.predicate.test(input)) {
            return false;
        }
        for (final ItemStack target : this.ores) {
            if (OreDictionary.itemMatches(target, input, false)) {
                return true;
            }
        }
        return false;
    }
    
    protected void invalidate() {
        this.itemIds = null;
        this.array = null;
    }
    
    public boolean isSimple() {
        return true;
    }
}

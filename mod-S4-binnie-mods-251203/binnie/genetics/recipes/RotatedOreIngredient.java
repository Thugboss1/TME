// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.recipes;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Comparator;
import it.unimi.dsi.fastutil.ints.IntComparators;
import net.minecraft.client.util.RecipeItemHelper;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.List;
import java.util.Collections;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.oredict.OreDictionary;
import javax.annotation.Nullable;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.Ingredient;

class RotatedOreIngredient extends Ingredient
{
    private final NonNullList<ItemStack> ores;
    private final int offset;
    @Nullable
    private IntList itemIds;
    @Nullable
    private ItemStack[] array;
    
    public RotatedOreIngredient(final String ore, final int offset) {
        super(0);
        this.ores = (NonNullList<ItemStack>)OreDictionary.getOres(ore);
        this.offset = offset;
    }
    
    @Nonnull
    public ItemStack[] func_193365_a() {
        if (this.array == null || this.array.length != this.ores.size()) {
            final NonNullList<ItemStack> lst = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            for (final ItemStack itemstack : this.ores) {
                if (itemstack.func_77960_j() == 32767) {
                    itemstack.func_77973_b().func_150895_a(CreativeTabs.field_78027_g, (NonNullList)lst);
                }
                else {
                    lst.add((Object)itemstack);
                }
            }
            Collections.rotate((List<?>)lst, this.offset);
            this.array = (ItemStack[])lst.toArray((Object[])new ItemStack[0]);
        }
        return this.array;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public IntList func_194139_b() {
        if (this.itemIds == null || this.itemIds.size() != this.ores.size()) {
            this.itemIds = (IntList)new IntArrayList(this.ores.size());
            for (final ItemStack itemstack : this.ores) {
                if (itemstack.func_77960_j() == 32767) {
                    final NonNullList<ItemStack> lst = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                    itemstack.func_77973_b().func_150895_a(CreativeTabs.field_78027_g, (NonNullList)lst);
                    for (final ItemStack item : lst) {
                        this.itemIds.add(RecipeItemHelper.func_194113_b(item));
                    }
                }
                else {
                    this.itemIds.add(RecipeItemHelper.func_194113_b(itemstack));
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
        for (final ItemStack target : this.ores) {
            if (OreDictionary.itemMatches(target, input, false)) {
                return true;
            }
        }
        return false;
    }
    
    protected void invalidate() {
        this.itemIds = null;
    }
}

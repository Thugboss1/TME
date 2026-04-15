// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.recipe;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Comparator;
import it.unimi.dsi.fastutil.ints.IntComparators;
import net.minecraft.client.util.RecipeItemHelper;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import javax.annotation.Nullable;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.item.ItemStack;
import ic2.api.recipe.IRecipeInput;
import net.minecraft.item.crafting.Ingredient;

public abstract class RecipeInputBase extends Ingredient implements IRecipeInput
{
    private ItemStack[] items;
    private IntList list;
    
    protected RecipeInputBase() {
        super(0);
    }
    
    public int getAmount() {
        return 1;
    }
    
    public Ingredient getIngredient() {
        return this;
    }
    
    public ItemStack[] func_193365_a() {
        if (this.items == null) {
            this.items = this.getInputs().toArray(new ItemStack[0]);
        }
        return this.items;
    }
    
    public boolean apply(@Nullable final ItemStack item) {
        return this.matches(item);
    }
    
    @SideOnly(Side.CLIENT)
    public IntList func_194139_b() {
        if (this.list == null) {
            final ItemStack[] items = this.func_193365_a();
            this.list = (IntList)new IntArrayList(items.length);
            for (final ItemStack itemstack : items) {
                this.list.add(RecipeItemHelper.func_194113_b(itemstack));
            }
            this.list.sort((Comparator)IntComparators.NATURAL_COMPARATOR);
        }
        return this.list;
    }
    
    public void invalidate() {
        this.items = null;
        this.list = null;
    }
}

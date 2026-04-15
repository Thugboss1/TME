// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.item;

import java.util.function.ToIntFunction;
import net.minecraft.client.util.RecipeItemHelper;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import javax.annotation.Nullable;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.IntList;
import crafttweaker.api.item.IIngredient;
import mcp.MethodsReturnNonnullByDefault;
import net.minecraft.item.crafting.Ingredient;

@MethodsReturnNonnullByDefault
public class VanillaIngredient extends Ingredient
{
    private IIngredient ingredient;
    private IntList stacks;
    
    public VanillaIngredient(@Nonnull final IIngredient ingredient) {
        super(new ItemStack[0]);
        this.stacks = null;
        this.ingredient = ingredient;
    }
    
    public ItemStack[] func_193365_a() {
        return CraftTweakerMC.getItemStacks(this.ingredient.getItemArray());
    }
    
    public boolean apply(@Nullable final ItemStack itemStack) {
        return this.ingredient.matches(CraftTweakerMC.getIItemStackForMatching(itemStack));
    }
    
    public IntList func_194139_b() {
        if (this.stacks != null) {
            return this.stacks;
        }
        final IntList list = (IntList)new IntArrayList();
        if (this.ingredient != null) {
            final NonNullList<ItemStack> itemStacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            for (final ItemStack stack : CraftTweakerMC.getItemStacks(this.ingredient.getItemArray())) {
                stack.func_77973_b().func_150895_a(CreativeTabs.field_78027_g, (NonNullList)itemStacks);
            }
            itemStacks.stream().mapToInt(RecipeItemHelper::func_194113_b).forEach(list::add);
        }
        return this.stacks = list;
    }
    
    protected void invalidate() {
        this.stacks = null;
    }
    
    public boolean isSimple() {
        return false;
    }
    
    public boolean test(@Nullable final ItemStack input) {
        return this.apply(input);
    }
    
    public IIngredient getIngredient() {
        return this.ingredient;
    }
}

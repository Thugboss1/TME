// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.recipe;

import java.util.Collection;
import com.google.common.collect.ImmutableList;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import java.util.LinkedList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.crafting.IRecipe;
import java.util.List;

public class MultiRecipe extends ModRecipe
{
    private List<IRecipe> subRecipes;
    private ThreadLocal<IRecipe> matched;
    
    public MultiRecipe(final ResourceLocation res) {
        super(res);
        this.subRecipes = new LinkedList<IRecipe>();
        this.matched = new ThreadLocal<IRecipe>();
    }
    
    public void addRecipe(final IRecipe recipe) {
        this.subRecipes.add(recipe);
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting inv, @Nonnull final World worldIn) {
        this.matched.set(null);
        for (final IRecipe recipe : this.subRecipes) {
            if (recipe.func_77569_a(inv, worldIn)) {
                this.matched.set(recipe);
                return true;
            }
        }
        return false;
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting inv) {
        final IRecipe match = this.matched.get();
        if (match == null) {
            return ItemStack.field_190927_a;
        }
        return match.func_77572_b(inv);
    }
    
    public boolean func_194133_a(final int width, final int height) {
        for (final IRecipe recipe : this.subRecipes) {
            if (recipe.func_194133_a(width, height)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean func_192399_d() {
        return true;
    }
    
    @Nonnull
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    public ImmutableList<IRecipe> getRecipes() {
        return (ImmutableList<IRecipe>)ImmutableList.copyOf((Collection)this.subRecipes);
    }
}

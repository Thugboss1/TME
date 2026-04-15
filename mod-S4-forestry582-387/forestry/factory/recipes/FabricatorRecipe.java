// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes;

import com.google.common.base.Preconditions;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import forestry.api.recipes.IFabricatorRecipe;

public class FabricatorRecipe implements IFabricatorRecipe
{
    private final ItemStack plan;
    private final FluidStack molten;
    private final NonNullList<NonNullList<ItemStack>> ingredients;
    private final NonNullList<String> oreDicts;
    private final ItemStack result;
    private final int width;
    private final int height;
    
    public FabricatorRecipe(final ItemStack plan, final FluidStack molten, final ItemStack result, final NonNullList<NonNullList<ItemStack>> ingredients, final NonNullList<String> oreDicts, final int width, final int height) {
        Preconditions.checkNotNull((Object)plan);
        Preconditions.checkNotNull((Object)molten);
        Preconditions.checkNotNull((Object)result);
        Preconditions.checkArgument(!result.func_190926_b());
        Preconditions.checkNotNull((Object)ingredients);
        Preconditions.checkNotNull((Object)oreDicts);
        Preconditions.checkArgument(width > 0);
        Preconditions.checkArgument(height > 0);
        this.plan = plan;
        this.molten = molten;
        this.result = result;
        this.ingredients = ingredients;
        this.oreDicts = oreDicts;
        this.width = width;
        this.height = height;
    }
    
    @Override
    public NonNullList<NonNullList<ItemStack>> getIngredients() {
        return this.ingredients;
    }
    
    @Override
    public NonNullList<String> getOreDicts() {
        return this.oreDicts;
    }
    
    @Override
    public int getWidth() {
        return this.width;
    }
    
    @Override
    public int getHeight() {
        return this.height;
    }
    
    @Override
    public ItemStack getPlan() {
        return this.plan;
    }
    
    @Override
    public FluidStack getLiquid() {
        return this.molten;
    }
    
    @Override
    public ItemStack getRecipeOutput() {
        return this.result;
    }
}

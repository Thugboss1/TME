// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes;

import com.google.common.base.Preconditions;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import forestry.api.recipes.IFabricatorSmeltingRecipe;

public class FabricatorSmeltingRecipe implements IFabricatorSmeltingRecipe
{
    private final ItemStack resource;
    private final FluidStack product;
    private final int meltingPoint;
    
    public FabricatorSmeltingRecipe(final ItemStack resource, final FluidStack molten, final int meltingPoint) {
        Preconditions.checkNotNull((Object)resource);
        Preconditions.checkArgument(!resource.func_190926_b());
        Preconditions.checkNotNull((Object)molten);
        this.resource = resource;
        this.product = molten;
        this.meltingPoint = meltingPoint;
    }
    
    @Override
    public ItemStack getResource() {
        return this.resource;
    }
    
    @Override
    public FluidStack getProduct() {
        return this.product;
    }
    
    @Override
    public int getMeltingPoint() {
        return this.meltingPoint;
    }
}

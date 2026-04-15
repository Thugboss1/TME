// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.crafting;

import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import cofh.core.util.helpers.ItemHelper;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import javax.annotation.Nonnull;
import net.minecraft.util.JsonUtils;
import net.minecraft.item.crafting.Ingredient;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IIngredientFactory;

public class FluidIngredientFactory implements IIngredientFactory
{
    @Nonnull
    public Ingredient parse(final JsonContext context, final JsonObject json) {
        final String fluidName = JsonUtils.func_151200_h(json, "fluid");
        return new FluidIngredient(fluidName);
    }
    
    public static class FluidIngredient extends Ingredient
    {
        private FluidStack fluid;
        
        public FluidIngredient(final String fluidName) {
            super(new ItemStack[] { FluidUtil.getFilledBucket(new FluidStack(FluidRegistry.getFluid(fluidName), 1000)) });
            this.fluid = FluidRegistry.getFluidStack(fluidName, 1000);
        }
        
        public boolean apply(@Nullable final ItemStack input) {
            if (input == null || input.func_190926_b()) {
                return false;
            }
            final IFluidHandlerItem handler = (input.func_190916_E() > 1) ? FluidUtil.getFluidHandler(ItemHelper.cloneStack(input, 1)) : FluidUtil.getFluidHandler(input);
            return handler != null && this.fluid.isFluidStackIdentical(handler.drain(1000, false));
        }
        
        public boolean isSimple() {
            return false;
        }
    }
}

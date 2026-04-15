// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.smeltery;

import net.minecraft.init.Blocks;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import slimeknights.mantle.util.RecipeMatch;
import net.minecraft.item.ItemStack;
import java.util.List;

@Deprecated
public class OreCastingRecipe extends CastingRecipe
{
    protected final List<ItemStack> outputs;
    
    public OreCastingRecipe(final List<ItemStack> ore, final RecipeMatch cast, final Fluid fluid, final int amount) {
        this(ore, cast, new FluidStack(fluid, amount), CastingRecipe.calcCooldownTime(fluid, amount), false, false);
    }
    
    public OreCastingRecipe(final String ore, final RecipeMatch cast, final Fluid fluid, final int amount) {
        this((List<ItemStack>)OreDictionary.getOres(ore), cast, new FluidStack(fluid, amount), CastingRecipe.calcCooldownTime(fluid, amount), false, false);
    }
    
    public OreCastingRecipe(final String ore, final RecipeMatch cast, final FluidStack fluid, final int time, final boolean consumesCast, final boolean switchOutputs) {
        this((List<ItemStack>)OreDictionary.getOres(ore), cast, fluid, time, consumesCast, switchOutputs);
    }
    
    public OreCastingRecipe(final List<ItemStack> ore, final RecipeMatch cast, final FluidStack fluid, final int time, final boolean consumesCast, final boolean switchOutputs) {
        super(new ItemStack(Blocks.field_150347_e), cast, fluid, time, consumesCast, switchOutputs);
        this.outputs = ore;
    }
    
    @Override
    public boolean matches(final ItemStack cast, final Fluid fluid) {
        return !this.outputs.isEmpty() && super.matches(cast, fluid);
    }
    
    @Override
    public ItemStack getResult(final ItemStack cast, final Fluid fluid) {
        return this.getResult().func_77946_l();
    }
    
    @Override
    public ItemStack getResult() {
        if (this.outputs.isEmpty()) {
            return ItemStack.field_190927_a;
        }
        return this.outputs.get(0);
    }
}

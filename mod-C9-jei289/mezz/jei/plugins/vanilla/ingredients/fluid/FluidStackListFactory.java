// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.ingredients.fluid;

import net.minecraft.block.Block;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import java.util.ArrayList;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;

public final class FluidStackListFactory
{
    private FluidStackListFactory() {
    }
    
    public static List<FluidStack> create() {
        final List<FluidStack> fluidStacks = new ArrayList<FluidStack>();
        final Map<String, Fluid> registeredFluids = FluidRegistry.getRegisteredFluids();
        for (final Fluid fluid : registeredFluids.values()) {
            final Block fluidBlock = fluid.getBlock();
            if (Item.func_150898_a(fluidBlock) == Items.field_190931_a) {
                final FluidStack fluidStack = new FluidStack(fluid, 1000);
                fluidStacks.add(fluidStack);
            }
        }
        return fluidStacks;
    }
}

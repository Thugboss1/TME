// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.incubator;

import net.minecraft.item.ItemStack;
import binnie.core.machines.MachineUtil;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;

public interface IIncubatorRecipe
{
    boolean isInputLiquid(@Nullable final FluidStack p0);
    
    boolean isInputLiquidSufficient(@Nullable final FluidStack p0);
    
    void doTask(final MachineUtil p0);
    
    float getChance();
    
    float getLossChance();
    
    boolean roomForOutput(final MachineUtil p0);
    
    FluidStack getInput();
    
    @Nullable
    FluidStack getOutput();
    
    ItemStack getInputStack();
    
    ItemStack getExpectedOutput();
}

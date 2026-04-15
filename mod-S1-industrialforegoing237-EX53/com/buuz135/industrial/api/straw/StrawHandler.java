// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.straw;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fluids.FluidStack;
import mcp.MethodsReturnNonnullByDefault;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraftforge.registries.IForgeRegistryEntry;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public abstract class StrawHandler extends IForgeRegistryEntry.Impl<StrawHandler>
{
    public abstract boolean validFluid(final FluidStack p0);
    
    public abstract void onDrink(final World p0, final BlockPos p1, final FluidStack p2, final EntityPlayer p3, final boolean p4);
    
    public int getPriority() {
        return 0;
    }
}

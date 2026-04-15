// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.nbt.converters;

import net.bdew.lib.nbt.Type$;
import scala.Option$;
import scala.Option;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;
import net.bdew.lib.nbt.ConvertedType;

public final class TFluidStack$ extends ConvertedType<FluidStack, NBTTagCompound>
{
    public static final TFluidStack$ MODULE$;
    
    static {
        new TFluidStack$();
    }
    
    @Override
    public NBTTagCompound encode(final FluidStack v) {
        return v.writeToNBT(new NBTTagCompound());
    }
    
    @Override
    public Option<FluidStack> decode(final NBTTagCompound v) {
        return (Option<FluidStack>)Option$.MODULE$.apply((Object)FluidStack.loadFluidStackFromNBT(v));
    }
    
    private TFluidStack$() {
        super(Type$.MODULE$.TCompound());
        MODULE$ = this;
    }
}

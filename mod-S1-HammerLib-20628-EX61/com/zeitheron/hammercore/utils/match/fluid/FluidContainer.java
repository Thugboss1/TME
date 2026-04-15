// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.match.fluid;

import java.util.Iterator;
import java.util.List;
import com.zeitheron.hammercore.fluiddict.FluidDictionary;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

public class FluidContainer
{
    private final String fluid;
    private final int count;
    private final String nbt;
    private final String fluiddictNames;
    private final String mod;
    private final byte type;
    
    private FluidContainer(final FluidStack stack) {
        this.fluid = FluidRegistry.getFluidName(stack);
        this.count = stack.amount;
        this.nbt = stack.tag + "";
        String ods = "";
        final List<String> fluiddicts = FluidDictionary.getNamesByFluidId(FluidDictionary.getFluidId(stack));
        for (final String i : fluiddicts) {
            ods = ods + i + ";";
        }
        if (ods.endsWith(";")) {
            ods = ods.substring(0, ods.length() - 1);
        }
        this.fluiddictNames = ods;
        this.mod = stack.getFluid().getBlock().delegate.name().func_110624_b();
        this.type = 0;
    }
    
    private FluidContainer(final String fluiddict) {
        this.fluiddictNames = fluiddict;
        this.fluid = null;
        this.count = 0;
        this.nbt = null;
        this.mod = null;
        this.type = 1;
    }
    
    public int getCount() {
        return this.count;
    }
    
    public Object getFluid() {
        return (this.fluid != null) ? FluidRegistry.getFluid(this.fluid) : this.fluiddictNames.split(";");
    }
    
    public static boolean fluiddictMatches(final String a, final String b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        for (final String as : a.split(";")) {
            if (b.contains(as)) {
                return true;
            }
        }
        return false;
    }
    
    public byte getType() {
        return this.type;
    }
    
    private static boolean fluidsMatch(final String a, final String b) {
        return a == b || (a != null && b != null && a.equals(b));
    }
    
    public boolean matches(final FluidContainer other, final FluidMatchParams params) {
        final boolean modOK = !params.useMod || (this.mod != null && other.mod != null && other.mod.equals(this.mod));
        final boolean nbtOK = !params.useNBT || (this.nbt != null && other.nbt != null && other.nbt.equals(this.nbt));
        final boolean itmOK = fluidsMatch(this.fluid, other.fluid);
        final boolean ctnOK = !params.useCount || this.count == other.count;
        final boolean ordOK = params.useFluiddict && fluiddictMatches(this.fluiddictNames, other.fluiddictNames);
        return ordOK || (modOK && nbtOK && itmOK && ctnOK);
    }
    
    public boolean matches(final FluidStack stack, final FluidMatchParams params) {
        return this.matches(new FluidContainer(stack), params);
    }
}

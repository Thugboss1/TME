// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.nbt.converters;

import net.bdew.lib.nbt.Type$;
import scala.None$;
import scala.Option$;
import net.minecraftforge.fluids.FluidRegistry;
import scala.Option;
import net.minecraftforge.fluids.Fluid;
import net.bdew.lib.nbt.ConvertedType;

public final class TFluid$ extends ConvertedType<Fluid, String>
{
    public static final TFluid$ MODULE$;
    
    static {
        new TFluid$();
    }
    
    @Override
    public String encode(final Fluid v) {
        return v.getName();
    }
    
    @Override
    public Option<Fluid> decode(final String v) {
        return (Option<Fluid>)(FluidRegistry.isFluidRegistered(v) ? Option$.MODULE$.apply((Object)FluidRegistry.getFluid(v)) : None$.MODULE$);
    }
    
    private TFluid$() {
        super(Type$.MODULE$.TString());
        MODULE$ = this;
    }
}

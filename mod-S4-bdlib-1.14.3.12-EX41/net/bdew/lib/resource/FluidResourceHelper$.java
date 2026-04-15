// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.resource;

import scala.None$;
import scala.Function1;
import net.minecraftforge.fluids.FluidRegistry;
import scala.Option$;
import scala.Option;
import net.minecraft.nbt.NBTTagCompound;

public final class FluidResourceHelper$ extends ResourceHelper<FluidResource>
{
    public static final FluidResourceHelper$ MODULE$;
    
    static {
        new FluidResourceHelper$();
    }
    
    @Override
    public Option<FluidResource> loadFromNBT(final NBTTagCompound tag) {
        Object o;
        if (tag.func_74764_b("fluid")) {
            final String fName = tag.func_74779_i("fluid");
            o = Option$.MODULE$.apply((Object)FluidRegistry.getFluid(fName)).map((Function1)FluidResource$.MODULE$);
        }
        else {
            o = None$.MODULE$;
        }
        return (Option<FluidResource>)o;
    }
    
    @Override
    public void saveToNBT(final NBTTagCompound tag, final FluidResource r) {
        tag.func_74778_a("fluid", r.fluid().getName());
    }
    
    private FluidResourceHelper$() {
        super("fluid");
        MODULE$ = this;
    }
}

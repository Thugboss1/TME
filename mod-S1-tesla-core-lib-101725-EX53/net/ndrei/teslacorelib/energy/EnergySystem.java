// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.energy;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ndrei.teslacorelib.energy.systems.MJSystem;
import net.ndrei.teslacorelib.energy.systems.RFSystem;
import net.ndrei.teslacorelib.energy.systems.MekanismSystem;
import net.ndrei.teslacorelib.energy.systems.TeslaSystem;
import net.ndrei.teslacorelib.energy.systems.ForgeEnergySystem;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r" }, d2 = { "Lnet/ndrei/teslacorelib/energy/EnergySystem;", "", "system", "Lnet/ndrei/teslacorelib/energy/IEnergySystem;", "(Ljava/lang/String;ILnet/ndrei/teslacorelib/energy/IEnergySystem;)V", "getSystem", "()Lnet/ndrei/teslacorelib/energy/IEnergySystem;", "FORGE", "TESLA", "MEKANISM", "RF", "MJOULES", "Companion", "tesla-core-lib" })
public enum EnergySystem
{
    FORGE((IEnergySystem)ForgeEnergySystem.INSTANCE), 
    TESLA((IEnergySystem)TeslaSystem.INSTANCE), 
    MEKANISM((IEnergySystem)MekanismSystem.INSTANCE), 
    RF((IEnergySystem)RFSystem.INSTANCE), 
    MJOULES((IEnergySystem)MJSystem.INSTANCE);
    
    @NotNull
    private final IEnergySystem system;
    public static final Companion Companion;
    
    static {
        Companion = new Companion(null);
    }
    
    @NotNull
    public final IEnergySystem getSystem() {
        return this.system;
    }
    
    protected EnergySystem(final IEnergySystem system) {
        Intrinsics.checkParameterIsNotNull((Object)system, "system");
        super($enum_name_or_ordinal$0, $enum_name_or_ordinal$1);
        this.system = system;
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b" }, d2 = { "Lnet/ndrei/teslacorelib/energy/EnergySystem$Companion;", "", "()V", "ORDERED", "", "Lnet/ndrei/teslacorelib/energy/EnergySystem;", "getORDERED", "()[Lnet/ndrei/teslacorelib/energy/EnergySystem;", "tesla-core-lib" })
    public static final class Companion
    {
        @NotNull
        public final EnergySystem[] getORDERED() {
            return new EnergySystem[] { EnergySystem.FORGE, EnergySystem.TESLA, EnergySystem.RF, EnergySystem.MJOULES, EnergySystem.MEKANISM };
        }
        
        private Companion() {
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.power;

import net.minecraftforge.common.capabilities.CapabilityInject;
import scala.runtime.BoxedUnit;
import net.bdew.gendustry.config.Tuning$;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.common.capabilities.Capability;

public final class ForgePower$
{
    public static final ForgePower$ MODULE$;
    private Capability<IEnergyStorage> CAP;
    private float ratio;
    private volatile boolean bitmap$0;
    
    static {
        new ForgePower$();
    }
    
    private float ratio$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.ratio = Tuning$.MODULE$.getSection("Power").getFloat("Forge_MJ_Ratio");
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.ratio;
        }
    }
    
    public Capability<IEnergyStorage> CAP() {
        return this.CAP;
    }
    
    @CapabilityInject(IEnergyStorage.class)
    public void CAP_$eq(final Capability<IEnergyStorage> x$1) {
        this.CAP = x$1;
    }
    
    public float ratio() {
        return this.bitmap$0 ? this.ratio : this.ratio$lzycompute();
    }
    
    private ForgePower$() {
        MODULE$ = this;
        this.CAP = null;
    }
}

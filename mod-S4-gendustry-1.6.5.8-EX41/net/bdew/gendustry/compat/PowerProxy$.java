// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.compat;

import scala.collection.Seq;
import scala.Predef$;
import net.bdew.gendustry.Gendustry$;
import net.bdew.lib.Misc$;
import scala.runtime.BoxedUnit;
import net.bdew.gendustry.config.Tuning$;

public final class PowerProxy$
{
    public static final PowerProxy$ MODULE$;
    private final String IC2_MOD_ID;
    private final String TE_MOD_ID;
    private final String TESLA_MOD_ID;
    private boolean EUEnabled;
    private boolean RFEnabled;
    private boolean TeslaEnabled;
    private boolean ForgeEnabled;
    private boolean haveIC2;
    private boolean haveTE;
    private boolean haveTesla;
    private volatile byte bitmap$0;
    
    static {
        new PowerProxy$();
    }
    
    private boolean EUEnabled$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.EUEnabled = Tuning$.MODULE$.getSection("Power").getSection("EU").getBoolean("Enabled");
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.EUEnabled;
        }
    }
    
    private boolean RFEnabled$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x2) == 0) {
                this.RFEnabled = Tuning$.MODULE$.getSection("Power").getSection("RF").getBoolean("Enabled");
                this.bitmap$0 |= 0x2;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.RFEnabled;
        }
    }
    
    private boolean TeslaEnabled$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x4) == 0) {
                this.TeslaEnabled = Tuning$.MODULE$.getSection("Power").getSection("Tesla").getBoolean("Enabled");
                this.bitmap$0 |= 0x4;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.TeslaEnabled;
        }
    }
    
    private boolean ForgeEnabled$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x8) == 0) {
                this.ForgeEnabled = Tuning$.MODULE$.getSection("Power").getSection("Forge").getBoolean("Enabled");
                this.bitmap$0 |= 0x8;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.ForgeEnabled;
        }
    }
    
    private boolean haveIC2$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x10) == 0) {
                this.haveIC2 = Misc$.MODULE$.haveModVersion("ic2");
                this.bitmap$0 |= 0x10;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.haveIC2;
        }
    }
    
    private boolean haveTE$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x20) == 0) {
                this.haveTE = Misc$.MODULE$.haveModVersion("redstoneflux");
                this.bitmap$0 |= 0x20;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.haveTE;
        }
    }
    
    private boolean haveTesla$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x40) == 0) {
                this.haveTesla = Misc$.MODULE$.haveModVersion("tesla");
                this.bitmap$0 |= 0x40;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.haveTesla;
        }
    }
    
    public final String IC2_MOD_ID() {
        return "ic2";
    }
    
    public final String TE_MOD_ID() {
        return "redstoneflux";
    }
    
    public final String TESLA_MOD_ID() {
        return "tesla";
    }
    
    public boolean EUEnabled() {
        return ((byte)(this.bitmap$0 & 0x1) == 0) ? this.EUEnabled$lzycompute() : this.EUEnabled;
    }
    
    public boolean RFEnabled() {
        return ((byte)(this.bitmap$0 & 0x2) == 0) ? this.RFEnabled$lzycompute() : this.RFEnabled;
    }
    
    public boolean TeslaEnabled() {
        return ((byte)(this.bitmap$0 & 0x4) == 0) ? this.TeslaEnabled$lzycompute() : this.TeslaEnabled;
    }
    
    public boolean ForgeEnabled() {
        return ((byte)(this.bitmap$0 & 0x8) == 0) ? this.ForgeEnabled$lzycompute() : this.ForgeEnabled;
    }
    
    public boolean haveIC2() {
        return ((byte)(this.bitmap$0 & 0x10) == 0) ? this.haveIC2$lzycompute() : this.haveIC2;
    }
    
    public boolean haveTE() {
        return ((byte)(this.bitmap$0 & 0x20) == 0) ? this.haveTE$lzycompute() : this.haveTE;
    }
    
    public boolean haveTesla() {
        return ((byte)(this.bitmap$0 & 0x40) == 0) ? this.haveTesla$lzycompute() : this.haveTesla;
    }
    
    public void logModVersions() {
        Gendustry$.MODULE$.logInfo("IC2 Version: %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { Misc$.MODULE$.getModVersionString("ic2") }));
        Gendustry$.MODULE$.logInfo("RF API Version: %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { Misc$.MODULE$.getModVersionString("redstoneflux") }));
        Gendustry$.MODULE$.logInfo("Tesla Version: %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { Misc$.MODULE$.getModVersionString("tesla") }));
    }
    
    private PowerProxy$() {
        MODULE$ = this;
    }
}

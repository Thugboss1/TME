// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.power;

import scala.Function1;
import net.bdew.lib.capabilities.CapabilityProviderItem;
import net.bdew.lib.power.ItemPoweredBase;
import net.bdew.lib.capabilities.CapabilityProvider;
import net.bdew.lib.power.TilePoweredBase;
import net.minecraftforge.common.capabilities.CapabilityInject;
import scala.runtime.BoxedUnit;
import net.bdew.gendustry.config.Tuning$;
import net.darkhax.tesla.api.ITeslaHolder;
import net.darkhax.tesla.api.ITeslaConsumer;
import net.minecraftforge.common.capabilities.Capability;

public final class Tesla$
{
    public static final Tesla$ MODULE$;
    private Capability<ITeslaConsumer> CONSUMER;
    private Capability<ITeslaHolder> HOLDER;
    private float ratio;
    private volatile boolean bitmap$0;
    
    static {
        new Tesla$();
    }
    
    private float ratio$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.ratio = Tuning$.MODULE$.getSection("Power").getFloat("T_MJ_Ratio");
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.ratio;
        }
    }
    
    public Capability<ITeslaConsumer> CONSUMER() {
        return this.CONSUMER;
    }
    
    @CapabilityInject(ITeslaConsumer.class)
    public void CONSUMER_$eq(final Capability<ITeslaConsumer> x$1) {
        this.CONSUMER = x$1;
    }
    
    public Capability<ITeslaHolder> HOLDER() {
        return this.HOLDER;
    }
    
    @CapabilityInject(ITeslaHolder.class)
    public void HOLDER_$eq(final Capability<ITeslaHolder> x$1) {
        this.HOLDER = x$1;
    }
    
    public float ratio() {
        return this.bitmap$0 ? this.ratio : this.ratio$lzycompute();
    }
    
    public void injectTesla(final TilePoweredBase tile) {
        final TeslaConsumerTile cap = new TeslaConsumerTile(tile);
        ((CapabilityProvider)tile).addCapability((Capability)this.CONSUMER(), (Object)cap);
        ((CapabilityProvider)tile).addCapability((Capability)this.HOLDER(), (Object)cap);
    }
    
    public void injectTesla(final ItemPoweredBase item) {
        ((CapabilityProviderItem)item).addCapability((Capability)this.CONSUMER(), (Function1)new Tesla$$anonfun$injectTesla.Tesla$$anonfun$injectTesla$1(item));
        ((CapabilityProviderItem)item).addCapability((Capability)this.HOLDER(), (Function1)new Tesla$$anonfun$injectTesla.Tesla$$anonfun$injectTesla$2(item));
    }
    
    private Tesla$() {
        MODULE$ = this;
        this.CONSUMER = null;
        this.HOLDER = null;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom;

import scala.Function1;
import scala.collection.immutable.List$;
import scala.runtime.BoxedUnit;
import forestry.api.apiculture.FlowerManager;
import forestry.api.genetics.IFlowerRegistry;
import net.bdew.gendustry.config.loader.CSFlowerAllele;
import scala.collection.immutable.List;

public final class CustomFlowerAlleles$
{
    public static final CustomFlowerAlleles$ MODULE$;
    private List<CSFlowerAllele> definitions;
    private IFlowerRegistry flowerRegistry;
    private volatile boolean bitmap$0;
    
    static {
        new CustomFlowerAlleles$();
    }
    
    private IFlowerRegistry flowerRegistry$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.flowerRegistry = FlowerManager.flowerRegistry;
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.flowerRegistry;
        }
    }
    
    public List<CSFlowerAllele> definitions() {
        return this.definitions;
    }
    
    public void definitions_$eq(final List<CSFlowerAllele> x$1) {
        this.definitions = x$1;
    }
    
    public IFlowerRegistry flowerRegistry() {
        return this.bitmap$0 ? this.flowerRegistry : this.flowerRegistry$lzycompute();
    }
    
    public void addDefinition(final CSFlowerAllele definition) {
        this.definitions_$eq((List<CSFlowerAllele>)this.definitions().$plus$colon((Object)definition, List$.MODULE$.canBuildFrom()));
    }
    
    public void registerAlleles() {
        this.definitions().withFilter((Function1)new CustomFlowerAlleles$$anonfun$registerAlleles.CustomFlowerAlleles$$anonfun$registerAlleles$1()).foreach((Function1)new CustomFlowerAlleles$$anonfun$registerAlleles.CustomFlowerAlleles$$anonfun$registerAlleles$2());
        this.definitions_$eq((List<CSFlowerAllele>)List$.MODULE$.empty());
    }
    
    private CustomFlowerAlleles$() {
        MODULE$ = this;
        this.definitions = (List<CSFlowerAllele>)List$.MODULE$.empty();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.forestry;

import scala.runtime.BoxedUnit;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;

public final class ForestryItems$
{
    public static final ForestryItems$ MODULE$;
    private Item honeydew;
    private Item canEmpty;
    private volatile byte bitmap$0;
    
    static {
        new ForestryItems$();
    }
    
    private Item honeydew$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.honeydew = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("forestry", "honeydew"));
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.honeydew;
        }
    }
    
    private Item canEmpty$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x2) == 0) {
                this.canEmpty = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("forestry", "can"));
                this.bitmap$0 |= 0x2;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.canEmpty;
        }
    }
    
    public Item honeydew() {
        return ((byte)(this.bitmap$0 & 0x1) == 0) ? this.honeydew$lzycompute() : this.honeydew;
    }
    
    public Item canEmpty() {
        return ((byte)(this.bitmap$0 & 0x2) == 0) ? this.canEmpty$lzycompute() : this.canEmpty;
    }
    
    private ForestryItems$() {
        MODULE$ = this;
    }
}

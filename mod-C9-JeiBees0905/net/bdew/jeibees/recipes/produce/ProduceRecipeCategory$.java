// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees.recipes.produce;

import scala.collection.Seq;
import scala.Predef$;
import scala.collection.immutable.List$;
import scala.collection.immutable.List;
import net.bdew.jeibees.gui.Slot;

public final class ProduceRecipeCategory$
{
    public static final ProduceRecipeCategory$ MODULE$;
    private final Slot inputSlot;
    private final List<Slot> produceSlots;
    private final List<Slot> specialtySlots;
    
    static {
        new ProduceRecipeCategory$();
    }
    
    public Slot inputSlot() {
        return this.inputSlot;
    }
    
    public List<Slot> produceSlots() {
        return this.produceSlots;
    }
    
    public List<Slot> specialtySlots() {
        return this.specialtySlots;
    }
    
    private ProduceRecipeCategory$() {
        MODULE$ = this;
        this.inputSlot = new Slot(18, 15, true);
        this.produceSlots = (List<Slot>)List$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Slot[] { new Slot(92, 4, false), new Slot(114, 4, false), new Slot(136, 4, false) }));
        this.specialtySlots = (List<Slot>)List$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Slot[] { new Slot(92, 32, false), new Slot(114, 32, false), new Slot(136, 32, false) }));
    }
}

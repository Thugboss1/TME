// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees.recipes.mutation;

import scala.collection.Seq;
import scala.runtime.BoxesRunTime;
import scala.Predef;
import scala.Tuple2;
import scala.Predef$;
import net.bdew.jeibees.gui.Slot;
import scala.collection.immutable.Map;

public final class MutationRecipeCategory$
{
    public static final MutationRecipeCategory$ MODULE$;
    private final Map<Object, Slot> slots;
    
    static {
        new MutationRecipeCategory$();
    }
    
    public Map<Object, Slot> slots() {
        return this.slots;
    }
    
    private MutationRecipeCategory$() {
        MODULE$ = this;
        this.slots = (Map<Object, Slot>)Predef$.MODULE$.Map().apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Tuple2[] { Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)BoxesRunTime.boxToInteger(0)), (Object)new Slot(18, 15, true)), Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)BoxesRunTime.boxToInteger(1)), (Object)new Slot(71, 15, true)), Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)BoxesRunTime.boxToInteger(2)), (Object)new Slot(125, 15, false)) }));
    }
}

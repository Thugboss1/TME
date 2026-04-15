// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees.gui;

import scala.Function1;
import scala.collection.TraversableLike;
import scala.collection.Seq;
import scala.collection.immutable.List$;
import scala.Predef$;
import scala.collection.immutable.List;
import scala.runtime.BoxedUnit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;

public final class LabelHelper$
{
    public static final LabelHelper$ MODULE$;
    private FontRenderer fontRenderer;
    private volatile boolean bitmap$0;
    
    static {
        new LabelHelper$();
    }
    
    private FontRenderer fontRenderer$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.fontRenderer = Minecraft.func_71410_x().field_71466_p;
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.fontRenderer;
        }
    }
    
    public FontRenderer fontRenderer() {
        return this.bitmap$0 ? this.fontRenderer : this.fontRenderer$lzycompute();
    }
    
    public List<String> splitIfNeeded(final String string, final String separator) {
        return (List<String>)(string.contains(separator) ? Predef$.MODULE$.refArrayOps((Object[])string.split(separator)).toList() : List$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new String[] { string })));
    }
    
    public List<Label> multiline(final int x, final int y, final List<String> text, final int color, final boolean shadow, final List<String> toolTip) {
        return (List<Label>)((TraversableLike)text.zipWithIndex(List$.MODULE$.canBuildFrom())).withFilter((Function1)new LabelHelper$$anonfun$multiline.LabelHelper$$anonfun$multiline$1()).map((Function1)new LabelHelper$$anonfun$multiline.LabelHelper$$anonfun$multiline$2(x, y, color, shadow, (List)toolTip), List$.MODULE$.canBuildFrom());
    }
    
    public boolean multiline$default$5() {
        return false;
    }
    
    public List<String> multiline$default$6() {
        return (List<String>)List$.MODULE$.empty();
    }
    
    public List<LabelCentered> multilineCentered(final int x, final int y, final List<String> text, final int color, final boolean shadow, final List<String> toolTip) {
        return (List<LabelCentered>)((TraversableLike)text.zipWithIndex(List$.MODULE$.canBuildFrom())).withFilter((Function1)new LabelHelper$$anonfun$multilineCentered.LabelHelper$$anonfun$multilineCentered$1()).map((Function1)new LabelHelper$$anonfun$multilineCentered.LabelHelper$$anonfun$multilineCentered$2(x, y, color, shadow, (List)toolTip), List$.MODULE$.canBuildFrom());
    }
    
    public boolean multilineCentered$default$5() {
        return false;
    }
    
    public List<String> multilineCentered$default$6() {
        return (List<String>)List$.MODULE$.empty();
    }
    
    private LabelHelper$() {
        MODULE$ = this;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees.misc;

import scala.collection.mutable.Buffer$;
import scala.collection.TraversableLike;
import scala.collection.mutable.Buffer;
import scala.Function1;
import scala.collection.immutable.List$;
import scala.collection.Seq;
import scala.collection.JavaConverters$;
import scala.collection.immutable.List;
import scala.Predef$;
import scala.reflect.ClassTag;
import mezz.jei.api.ingredients.IIngredients;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005\rd\u0001B\u0001\u0003\u0001-\u00111#\u0012=uK:$W\rZ%oOJ,G-[3oiNT!a\u0001\u0003\u0002\t5L7o\u0019\u0006\u0003\u000b\u0019\tqA[3jE\u0016,7O\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011C\u0001\u0001\r!\ti\u0001#D\u0001\u000f\u0015\u0005y\u0011!B:dC2\f\u0017BA\t\u000f\u0005\u0019\te.\u001f*fM\"A1\u0003\u0001B\u0001B\u0003%A#\u0001\u0003cCN,\u0007CA\u000b\u001f\u001b\u00051\"BA\f\u0019\u0003-Ign\u001a:fI&,g\u000e^:\u000b\u0005eQ\u0012aA1qS*\u00111\u0004H\u0001\u0004U\u0016L'\"A\u000f\u0002\t5,'P_\u0005\u0003?Y\u0011A\"S%oOJ,G-[3oiNDQ!\t\u0001\u0005\u0002\t\na\u0001P5oSRtDCA\u0012&!\t!\u0003!D\u0001\u0003\u0011\u0015\u0019\u0002\u00051\u0001\u0015\u0011\u00159\u0003\u0001\"\u0003)\u0003\r\u0019Gn]\u000b\u0003SM\"\"A\u000b\u001f\u0011\u0007-r\u0013G\u0004\u0002\u000eY%\u0011QFD\u0001\u0007!J,G-\u001a4\n\u0005=\u0002$!B\"mCN\u001c(BA\u0017\u000f!\t\u00114\u0007\u0004\u0001\u0005\u000bQ2#\u0019A\u001b\u0003\u0003Q\u000b\"AN\u001d\u0011\u000559\u0014B\u0001\u001d\u000f\u0005\u001dqu\u000e\u001e5j]\u001e\u0004\"!\u0004\u001e\n\u0005mr!aA!os\"9QHJA\u0001\u0002\bq\u0014AC3wS\u0012,gnY3%cA\u0019qHQ\u0019\u000e\u0003\u0001S!!\u0011\b\u0002\u000fI,g\r\\3di&\u00111\t\u0011\u0002\t\u00072\f7o\u001d+bO\")Q\t\u0001C\u0001\r\u0006A1/\u001a;J]B,H/\u0006\u0002H!R\u0011\u0001*\u0015\u000b\u0003\u00132\u0003\"!\u0004&\n\u0005-s!\u0001B+oSRDq!\u0014#\u0002\u0002\u0003\u000fa*\u0001\u0006fm&$WM\\2fII\u00022a\u0010\"P!\t\u0011\u0004\u000bB\u00035\t\n\u0007Q\u0007C\u0003S\t\u0002\u0007q*A\u0001w\u0011\u0015!\u0006\u0001\"\u0001V\u0003%\u0019X\r^%oaV$8/\u0006\u0002W9R\u0011q+\u0018\u000b\u0003\u0013bCq!W*\u0002\u0002\u0003\u000f!,\u0001\u0006fm&$WM\\2fIM\u00022a\u0010\"\\!\t\u0011D\fB\u00035'\n\u0007Q\u0007C\u0003S'\u0002\u0007a\fE\u0002`Ons!\u0001Y3\u000f\u0005\u0005$W\"\u00012\u000b\u0005\rT\u0011A\u0002\u001fs_>$h(C\u0001\u0010\u0013\t1g\"A\u0004qC\u000e\\\u0017mZ3\n\u0005!L'\u0001\u0002'jgRT!A\u001a\b\t\u000b-\u0004A\u0011\u00017\u0002\u001bM,G/\u00138qkRd\u0015n\u001d;t+\ti7\u000f\u0006\u0002oiR\u0011\u0011j\u001c\u0005\ba*\f\t\u0011q\u0001r\u0003))g/\u001b3f]\u000e,G\u0005\u000e\t\u0004\u007f\t\u0013\bC\u0001\u001at\t\u0015!$N1\u00016\u0011\u0015\u0011&\u000e1\u0001v!\ryvM\u001e\t\u0004?\u001e\u0014\b\"\u0002=\u0001\t\u0003I\u0018!C:fi>+H\u000f];u+\rQ\u0018\u0011\u0001\u000b\u0004w\u0006\rACA%}\u0011\u001dix/!AA\u0004y\f!\"\u001a<jI\u0016t7-\u001a\u00136!\ry$i \t\u0004e\u0005\u0005A!\u0002\u001bx\u0005\u0004)\u0004\"\u0002*x\u0001\u0004y\bbBA\u0004\u0001\u0011\u0005\u0011\u0011B\u0001\u000bg\u0016$x*\u001e;qkR\u001cX\u0003BA\u0006\u0003/!B!!\u0004\u0002\u001aQ\u0019\u0011*a\u0004\t\u0015\u0005E\u0011QAA\u0001\u0002\b\t\u0019\"\u0001\u0006fm&$WM\\2fIY\u0002Ba\u0010\"\u0002\u0016A\u0019!'a\u0006\u0005\rQ\n)A1\u00016\u0011\u001d\u0011\u0016Q\u0001a\u0001\u00037\u0001BaX4\u0002\u0016!9\u0011q\u0004\u0001\u0005\u0002\u0005\u0005\u0012!C4fi&s\u0007/\u001e;t+\u0011\t\u0019#!\u000f\u0015\t\u0005\u0015\u00121\b\t\u0007\u0003O\t\t$!\u000e\u000e\u0005\u0005%\"\u0002BA\u0016\u0003[\tq!\\;uC\ndWMC\u0002\u000209\t!bY8mY\u0016\u001cG/[8o\u0013\u0011\t\u0019$!\u000b\u0003\r\t+hMZ3s!\u0019\t9#!\r\u00028A\u0019!'!\u000f\u0005\rQ\niB1\u00016\u0011)\ti$!\b\u0002\u0002\u0003\u000f\u0011qH\u0001\u000bKZLG-\u001a8dK\u0012:\u0004\u0003B C\u0003oAq!a\u0011\u0001\t\u0003\t)%\u0001\u0006hKR|U\u000f\u001e9viN,B!a\u0012\u0002\\Q!\u0011\u0011JA/!\u0019\t9#!\r\u0002LA1\u0011QJA,\u00033j!!a\u0014\u000b\t\u0005E\u00131K\u0001\u0005kRLGN\u0003\u0002\u0002V\u0005!!.\u0019<b\u0013\rA\u0017q\n\t\u0004e\u0005mCA\u0002\u001b\u0002B\t\u0007Q\u0007\u0003\u0006\u0002`\u0005\u0005\u0013\u0011!a\u0002\u0003C\n!\"\u001a<jI\u0016t7-\u001a\u00139!\u0011y$)!\u0017")
public class ExtendedIngredients
{
    private final IIngredients base;
    
    private <T> Class<T> cls(final ClassTag<T> evidence$1) {
        return ((ClassTag)Predef$.MODULE$.implicitly((Object)evidence$1)).runtimeClass();
    }
    
    public <T> void setInput(final T v, final ClassTag<T> evidence$2) {
        this.base.setInput((Class)this.cls((scala.reflect.ClassTag<Object>)evidence$2), (Object)v);
    }
    
    public <T> void setInputs(final List<T> v, final ClassTag<T> evidence$3) {
        this.base.setInputs((Class)this.cls((scala.reflect.ClassTag<Object>)evidence$3), (java.util.List)JavaConverters$.MODULE$.seqAsJavaListConverter((Seq)v).asJava());
    }
    
    public <T> void setInputLists(final List<List<T>> v, final ClassTag<T> evidence$4) {
        this.base.setInputLists((Class)this.cls((scala.reflect.ClassTag<Object>)evidence$4), (java.util.List)JavaConverters$.MODULE$.seqAsJavaListConverter((Seq)v.map((Function1)new ExtendedIngredients$$anonfun$setInputLists.ExtendedIngredients$$anonfun$setInputLists$1(this), List$.MODULE$.canBuildFrom())).asJava());
    }
    
    public <T> void setOutput(final T v, final ClassTag<T> evidence$5) {
        this.base.setOutput((Class)this.cls((scala.reflect.ClassTag<Object>)evidence$5), (Object)v);
    }
    
    public <T> void setOutputs(final List<T> v, final ClassTag<T> evidence$6) {
        this.base.setOutputs((Class)this.cls((scala.reflect.ClassTag<Object>)evidence$6), (java.util.List)JavaConverters$.MODULE$.seqAsJavaListConverter((Seq)v).asJava());
    }
    
    public <T> Buffer<Buffer<T>> getInputs(final ClassTag<T> evidence$7) {
        return (Buffer<Buffer<T>>)((TraversableLike)JavaConverters$.MODULE$.asScalaBufferConverter(this.base.getInputs((Class)this.cls((scala.reflect.ClassTag<Object>)evidence$7))).asScala()).map((Function1)new ExtendedIngredients$$anonfun$getInputs.ExtendedIngredients$$anonfun$getInputs$1(this), Buffer$.MODULE$.canBuildFrom());
    }
    
    public <T> Buffer<java.util.List<T>> getOutputs(final ClassTag<T> evidence$8) {
        return (Buffer<java.util.List<T>>)JavaConverters$.MODULE$.asScalaBufferConverter(this.base.getOutputs((Class)this.cls((scala.reflect.ClassTag<Object>)evidence$8))).asScala();
    }
    
    public ExtendedIngredients(final IIngredients base) {
        this.base = base;
    }
}

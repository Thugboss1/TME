// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rich;

import net.minecraft.block.properties.IProperty;
import scala.Tuple2;
import scala.collection.Traversable;
import net.minecraft.block.state.IBlockState;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u00055a\u0001B\u0001\u0003\u0005-\u0011aBU5dQ\ncwnY6Ti\u0006$XM\u0003\u0002\u0004\t\u0005!!/[2i\u0015\t)a!A\u0002mS\nT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001M\u0011\u0001\u0001\u0004\t\u0003\u001bAi\u0011A\u0004\u0006\u0002\u001f\u0005)1oY1mC&\u0011\u0011C\u0004\u0002\u0007\u0003:Lh+\u00197\t\u0011M\u0001!Q1A\u0005\u0002Q\t\u0011A^\u000b\u0002+A\u0011a#H\u0007\u0002/)\u0011\u0001$G\u0001\u0006gR\fG/\u001a\u0006\u00035m\tQA\u00197pG.T!\u0001\b\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018B\u0001\u0010\u0018\u0005-I%\t\\8dWN#\u0018\r^3\t\u0011\u0001\u0002!\u0011!Q\u0001\nU\t!A\u001e\u0011\t\u000b\t\u0002A\u0011A\u0012\u0002\rqJg.\u001b;?)\t!c\u0005\u0005\u0002&\u00015\t!\u0001C\u0003\u0014C\u0001\u0007Q\u0003C\u0003)\u0001\u0011\u0005\u0011&\u0001\bxSRD\u0007K]8qKJ$\u0018.Z:\u0016\u0005)\"ECA\u000b,\u0011\u0015as\u00051\u0001.\u0003\u00111\u0018\r\\:\u0011\u000792\u0014H\u0004\u00020i9\u0011\u0001gM\u0007\u0002c)\u0011!GC\u0001\u0007yI|w\u000e\u001e \n\u0003=I!!\u000e\b\u0002\u000fA\f7m[1hK&\u0011q\u0007\u000f\u0002\f)J\fg/\u001a:tC\ndWM\u0003\u00026\u001dA!QB\u000f\u001fC\u0013\tYdB\u0001\u0004UkBdWM\r\t\u0004{\u0001\u0013U\"\u0001 \u000b\u0005}J\u0012A\u00039s_B,'\u000f^5fg&\u0011\u0011I\u0010\u0002\n\u0013B\u0013x\u000e]3sif\u0004\"a\u0011#\r\u0001\u0011)Qi\nb\u0001\r\n\tA+\u0005\u0002H\u0015B\u0011Q\u0002S\u0005\u0003\u0013:\u0011qAT8uQ&tw\rE\u0002L!\nk\u0011\u0001\u0014\u0006\u0003\u001b:\u000bA\u0001\\1oO*\tq*\u0001\u0003kCZ\f\u0017BA)M\u0005)\u0019u.\u001c9be\u0006\u0014G.\u001a\u0005\b'\u0002\t\t\u0011\"\u0011U\u0003!A\u0017m\u001d5D_\u0012,G#A+\u0011\u000551\u0016BA,\u000f\u0005\rIe\u000e\u001e\u0005\b3\u0002\t\t\u0011\"\u0011[\u0003\u0019)\u0017/^1mgR\u00111L\u0018\t\u0003\u001bqK!!\u0018\b\u0003\u000f\t{w\u000e\\3b]\"9q\fWA\u0001\u0002\u0004\u0001\u0017a\u0001=%cA\u0011Q\"Y\u0005\u0003E:\u00111!\u00118z\u000f\u001d!'!!A\t\u0002\u0015\faBU5dQ\ncwnY6Ti\u0006$X\r\u0005\u0002&M\u001a9\u0011AAA\u0001\u0012\u000397C\u00014i!\ti\u0011.\u0003\u0002k\u001d\t1\u0011I\\=SK\u001aDQA\t4\u0005\u00021$\u0012!\u001a\u0005\u0006]\u001a$)a\\\u0001\u0019o&$\b\u000e\u0015:pa\u0016\u0014H/[3tI\u0015DH/\u001a8tS>tWC\u00019x)\t\t(\u0010\u0006\u0002\u0016e\")A&\u001ca\u0001gB\u0019aF\u000e;\u0011\t5QTO\u001e\t\u0004{\u00013\bCA\"x\t\u0015)UN1\u0001y#\t9\u0015\u0010E\u0002L!ZDQa_7A\u0002\u0011\nQ\u0001\n;iSNDq! 4\u0002\u0002\u0013\u0015a0\u0001\niCND7i\u001c3fI\u0015DH/\u001a8tS>tGC\u0001+\u0000\u0011\u0015YH\u00101\u0001%\u0011%\t\u0019AZA\u0001\n\u000b\t)!\u0001\tfcV\fGn\u001d\u0013fqR,gn]5p]R!\u0011qAA\u0006)\rY\u0016\u0011\u0002\u0005\t?\u0006\u0005\u0011\u0011!a\u0001A\"110!\u0001A\u0002\u0011\u0002")
public final class RichBlockState
{
    private final IBlockState v;
    
    public static boolean equals$extension(final IBlockState $this, final Object x$1) {
        return RichBlockState$.MODULE$.equals$extension($this, x$1);
    }
    
    public static int hashCode$extension(final IBlockState $this) {
        return RichBlockState$.MODULE$.hashCode$extension($this);
    }
    
    public static <T extends Comparable<T>> IBlockState withProperties$extension(final IBlockState $this, final Traversable<Tuple2<IProperty<T>, T>> vals) {
        return RichBlockState$.MODULE$.withProperties$extension($this, (scala.collection.Traversable<scala.Tuple2<net.minecraft.block.properties.IProperty<Comparable>, Comparable>>)vals);
    }
    
    public IBlockState v() {
        return this.v;
    }
    
    public <T extends Comparable<T>> IBlockState withProperties(final Traversable<Tuple2<IProperty<T>, T>> vals) {
        return RichBlockState$.MODULE$.withProperties$extension(this.v(), (scala.collection.Traversable<scala.Tuple2<net.minecraft.block.properties.IProperty<Comparable>, Comparable>>)vals);
    }
    
    @Override
    public int hashCode() {
        return RichBlockState$.MODULE$.hashCode$extension(this.v());
    }
    
    @Override
    public boolean equals(final Object x$1) {
        return RichBlockState$.MODULE$.equals$extension(this.v(), x$1);
    }
    
    public RichBlockState(final IBlockState v) {
        this.v = v;
    }
}

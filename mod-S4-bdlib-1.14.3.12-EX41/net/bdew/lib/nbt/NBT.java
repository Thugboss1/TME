// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.nbt;

import net.minecraft.nbt.NBTBase;
import scala.Tuple2;
import scala.collection.Seq;
import scala.runtime.BoxedUnit;
import net.minecraft.nbt.NBTTagCompound;
import scala.Function1;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005ur!B\u0001\u0003\u0011\u0003Y\u0011a\u0001(C)*\u00111\u0001B\u0001\u0004]\n$(BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001\u0001\u0005\u0002\r\u001b5\t!AB\u0003\u000f\u0005!\u0005qBA\u0002O\u0005R\u001b\"!\u0004\t\u0011\u0005E!R\"\u0001\n\u000b\u0003M\tQa]2bY\u0006L!!\u0006\n\u0003\r\u0005s\u0017PU3g\u0011\u00159R\u0002\"\u0001\u0019\u0003\u0019a\u0014N\\5u}Q\t1B\u0002\u0003\u001b\u001b\tY\"!\u0004(C)N+'/[1mSj,Gm\u0005\u0002\u001a9A\u0011\u0011#H\u0005\u0003=I\u0011a!\u00118z-\u0006d\u0007\u0002\u0003\u0011\u001a\u0005\u000b\u0007I\u0011A\u0011\u0002\u000bY\fG.^3\u0016\u0003\t\u0002\"aI\u0014\u000e\u0003\u0011R!aA\u0013\u000b\u0005\u0019B\u0011!C7j]\u0016\u001c'/\u00194u\u0013\tACEA\u0004O\u0005R\u0013\u0015m]3\t\u0011)J\"\u0011!Q\u0001\n\t\naA^1mk\u0016\u0004\u0003\"B\f\u001a\t\u0003aCCA\u00170!\tq\u0013$D\u0001\u000e\u0011\u0015\u00013\u00061\u0001#\u0011\u001d\t\u0014$!A\u0005BI\n\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002gA\u0011\u0011\u0003N\u0005\u0003kI\u00111!\u00138u\u0011\u001d9\u0014$!A\u0005Ba\na!Z9vC2\u001cHCA\u001d=!\t\t\"(\u0003\u0002<%\t9!i\\8mK\u0006t\u0007bB\u001f7\u0003\u0003\u0005\rAP\u0001\u0004q\u0012\n\u0004CA\t@\u0013\t\u0001%CA\u0002B]f<QAQ\u0007\t\u0002\r\u000bQB\u0014\"U'\u0016\u0014\u0018.\u00197ju\u0016$\u0007C\u0001\u0018E\r\u0015QR\u0002#\u0001F'\t!\u0005\u0003C\u0003\u0018\t\u0012\u0005q\tF\u0001D\u0011\u0015IE\tb\u0001K\u0003U\u0019XM]5bY&TXM\u00142u!JLW.\u001b;jm\u0016,\"a\u0013+\u0015\u00051SFCA\u0017N\u0011\u001dq\u0005*!AA\u0004=\u000b!\"\u001a<jI\u0016t7-\u001a\u00132!\ra\u0001KU\u0005\u0003#\n\u0011A\u0001V=qKB\u00111\u000b\u0016\u0007\u0001\t\u0015)\u0006J1\u0001W\u0005\u0005!\u0016CA,?!\t\t\u0002,\u0003\u0002Z%\t9aj\u001c;iS:<\u0007\"B.I\u0001\u0004\u0011\u0016!\u0001<\t\u000bu#E1\u00010\u0002!M,'/[1mSj,gJ\u0019;MSN$XCA0f)\t\u0001g\r\u0006\u0002.C\"9!\rXA\u0001\u0002\b\u0019\u0017AC3wS\u0012,gnY3%eA\u0019A\u0002\u00153\u0011\u0005M+G!B+]\u0005\u00041\u0006\"B.]\u0001\u00049\u0007c\u00015qI:\u0011\u0011N\u001c\b\u0003U6l\u0011a\u001b\u0006\u0003Y*\ta\u0001\u0010:p_Rt\u0014\"A\n\n\u0005=\u0014\u0012a\u00029bG.\fw-Z\u0005\u0003cJ\u00141\u0002\u0016:bm\u0016\u00148/\u00192mK*\u0011qN\u0005\u0005\bi\u0012\u000b\t\u0011\"\u0002v\u0003IA\u0017m\u001d5D_\u0012,G%\u001a=uK:\u001c\u0018n\u001c8\u0015\u0005I2\b\"B<t\u0001\u0004i\u0013!\u0002\u0013uQ&\u001c\bbB=E\u0003\u0003%)A_\u0001\u0011KF,\u0018\r\\:%Kb$XM\\:j_:$\"a_?\u0015\u0005eb\bbB\u001fy\u0003\u0003\u0005\rA\u0010\u0005\u0006ob\u0004\r!\f\u0005\u0007\u007f6!\t!!\u0001\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\t\u0005\r\u0011\u0011\u0002\t\u0004G\u0005\u0015\u0011bAA\u0004I\tqaJ\u0011+UC\u001e\u001cu.\u001c9pk:$\u0007bBA\u0006}\u0002\u0007\u0011QB\u0001\u0006a\u0006L'o\u001d\t\u0006#\u0005=\u00111C\u0005\u0004\u0003#\u0011\"A\u0003\u001fsKB,\u0017\r^3e}A1\u0011#!\u0006\u0002\u001a5J1!a\u0006\u0013\u0005\u0019!V\u000f\u001d7feA!\u00111DA\u0011\u001d\r\t\u0012QD\u0005\u0004\u0003?\u0011\u0012A\u0002)sK\u0012,g-\u0003\u0003\u0002$\u0005\u0015\"AB*ue&twMC\u0002\u0002 IAq!!\u000b\u000e\t\u0003\tY#\u0001\u0003ge>lG\u0003BA\u0002\u0003[A\u0001\"a\f\u0002(\u0001\u0007\u0011\u0011G\u0001\u0002MB9\u0011#a\r\u0002\u0004\u0005]\u0012bAA\u001b%\tIa)\u001e8di&|g.\r\t\u0004#\u0005e\u0012bAA\u001e%\t!QK\\5u\u0001")
public final class NBT
{
    public static NBTTagCompound from(final Function1<NBTTagCompound, BoxedUnit> f) {
        return NBT$.MODULE$.from(f);
    }
    
    public static NBTTagCompound apply(final Seq<Tuple2<String, NBTBase>> pairs) {
        return NBT$.MODULE$.apply(pairs);
    }
    
    public static final class NBTSerialized
    {
        private final NBTBase value;
        
        public NBTBase value() {
            return this.value;
        }
        
        @Override
        public int hashCode() {
            return NBT$NBTSerialized$.MODULE$.hashCode$extension(this.value());
        }
        
        @Override
        public boolean equals(final Object x$1) {
            return NBT$NBTSerialized$.MODULE$.equals$extension(this.value(), x$1);
        }
        
        public NBTSerialized(final NBTBase value) {
            this.value = value;
        }
    }
}

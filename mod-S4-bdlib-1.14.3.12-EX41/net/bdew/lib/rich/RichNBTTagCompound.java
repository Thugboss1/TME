// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rich;

import scala.collection.Iterable;
import net.minecraft.item.ItemStack;
import scala.Some;
import scala.Option;
import scala.Function0;
import net.bdew.lib.nbt.Type;
import net.minecraft.nbt.NBTTagCompound;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\t\u0015a\u0001B\u0001\u0003\u0005-\u0011!CU5dQ:\u0013E\u000bV1h\u0007>l\u0007o\\;oI*\u00111\u0001B\u0001\u0005e&\u001c\u0007N\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\n\u0003\u00011\u0001\"!\u0004\t\u000e\u00039Q\u0011aD\u0001\u0006g\u000e\fG.Y\u0005\u0003#9\u0011a!\u00118z-\u0006d\u0007\u0002C\n\u0001\u0005\u000b\u0007I\u0011\u0001\u000b\u0002\u0007Q\fw-F\u0001\u0016!\t12$D\u0001\u0018\u0015\tA\u0012$A\u0002oERT!A\u0007\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018B\u0001\u000f\u0018\u00059q%\t\u0016+bO\u000e{W\u000e]8v]\u0012D\u0001B\b\u0001\u0003\u0002\u0003\u0006I!F\u0001\u0005i\u0006<\u0007\u0005C\u0003!\u0001\u0011\u0005\u0011%\u0001\u0004=S:LGO\u0010\u000b\u0003E\u0011\u0002\"a\t\u0001\u000e\u0003\tAQaE\u0010A\u0002UAQA\n\u0001\u0005\u0002\u001d\nqaZ3u\u0019&\u001cH/\u0006\u0002)qQ\u0011\u0011\u0006\u0013\u000b\u0003U\u0005\u00032aK\u001a7\u001d\ta\u0013G\u0004\u0002.a5\taF\u0003\u00020\u0015\u00051AH]8pizJ\u0011aD\u0005\u0003e9\tq\u0001]1dW\u0006<W-\u0003\u00025k\tA\u0011\n^3sC\ndWM\u0003\u00023\u001dA\u0011q\u0007\u000f\u0007\u0001\t\u0015ITE1\u0001;\u0005\u0005!\u0016CA\u001e?!\tiA(\u0003\u0002>\u001d\t9aj\u001c;iS:<\u0007CA\u0007@\u0013\t\u0001eBA\u0002B]fDqAQ\u0013\u0002\u0002\u0003\u000f1)\u0001\u0006fm&$WM\\2fIE\u00022\u0001\u0012$7\u001b\u0005)%B\u0001\r\u0005\u0013\t9UI\u0001\u0003UsB,\u0007\"B%&\u0001\u0004Q\u0015\u0001\u00028b[\u0016\u0004\"a\u0013(\u000f\u00055a\u0015BA'\u000f\u0003\u0019\u0001&/\u001a3fM&\u0011q\n\u0015\u0002\u0007'R\u0014\u0018N\\4\u000b\u00055s\u0001\"\u0002*\u0001\t\u0003\u0019\u0016aB:fi2K7\u000f^\u000b\u0003)v#2!\u00160`)\t1\u0016\f\u0005\u0002\u000e/&\u0011\u0001L\u0004\u0002\u0005+:LG\u000fC\u0004[#\u0006\u0005\t9A.\u0002\u0015\u00154\u0018\u000eZ3oG\u0016$#\u0007E\u0002E\rr\u0003\"aN/\u0005\u000be\n&\u0019\u0001\u001e\t\u000b%\u000b\u0006\u0019\u0001&\t\u000b\u0001\f\u0006\u0019A1\u0002\u0003Y\u00042aK\u001a]\u0011\u0015\u0019\u0007\u0001\"\u0001e\u0003-!x.\u0013;f[N#\u0018mY6\u0016\u0003\u0015\u00042!\u00044i\u0013\t9gB\u0001\u0003T_6,\u0007CA5m\u001b\u0005Q'BA6\u001a\u0003\u0011IG/Z7\n\u00055T'!C%uK6\u001cF/Y2l\u0011\u0015y\u0007\u0001\"\u0001q\u0003\r9W\r^\u000b\u0003c^$\"A]>\u0015\u0005MD\bcA\u0007um&\u0011QO\u0004\u0002\u0007\u001fB$\u0018n\u001c8\u0011\u0005]:H!B\u001do\u0005\u0004Q\u0004bB=o\u0003\u0003\u0005\u001dA_\u0001\u000bKZLG-\u001a8dK\u0012\u001a\u0004c\u0001#Gm\")\u0011J\u001ca\u0001\u0015\")q\u000e\u0001C\u0001{V\u0019a0a\u0001\u0015\u000b}\fY!!\u0004\u0015\t\u0005\u0005\u0011Q\u0001\t\u0004o\u0005\rA!B\u001d}\u0005\u0004Q\u0004\"CA\u0004y\u0006\u0005\t9AA\u0005\u0003))g/\u001b3f]\u000e,G\u0005\u000e\t\u0005\t\u001a\u000b\t\u0001C\u0003Jy\u0002\u0007!\n\u0003\u0005\u0002\u0010q$\t\u0019AA\t\u0003\u001d!WMZ1vYR\u0004R!DA\n\u0003\u0003I1!!\u0006\u000f\u0005!a$-\u001f8b[\u0016t\u0004bBA\r\u0001\u0011\u0005\u00111D\u0001\u0004g\u0016$X\u0003BA\u000f\u0003S!b!a\b\u0002,\u00055Bc\u0001,\u0002\"!Q\u00111EA\f\u0003\u0003\u0005\u001d!!\n\u0002\u0015\u00154\u0018\u000eZ3oG\u0016$S\u0007\u0005\u0003E\r\u0006\u001d\u0002cA\u001c\u0002*\u00111\u0011(a\u0006C\u0002iBa!SA\f\u0001\u0004Q\u0005\u0002CA\u0018\u0003/\u0001\r!a\n\u0002\u000bY\fG.^3\t\u0013\u0005M\u0002!!A\u0005B\u0005U\u0012\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0005\u0005]\u0002cA\u0007\u0002:%\u0019\u00111\b\b\u0003\u0007%sG\u000fC\u0005\u0002@\u0001\t\t\u0011\"\u0011\u0002B\u00051Q-];bYN$B!a\u0011\u0002JA\u0019Q\"!\u0012\n\u0007\u0005\u001dcBA\u0004C_>dW-\u00198\t\u0013\u0005-\u0013QHA\u0001\u0002\u0004q\u0014a\u0001=%c\u001dI\u0011q\n\u0002\u0002\u0002#\u0005\u0011\u0011K\u0001\u0013%&\u001c\u0007N\u0014\"U)\u0006<7i\\7q_VtG\rE\u0002$\u0003'2\u0001\"\u0001\u0002\u0002\u0002#\u0005\u0011QK\n\u0005\u0003'\n9\u0006E\u0002\u000e\u00033J1!a\u0017\u000f\u0005\u0019\te.\u001f*fM\"9\u0001%a\u0015\u0005\u0002\u0005}CCAA)\u0011!\t\u0019'a\u0015\u0005\u0006\u0005\u0015\u0014!E4fi2K7\u000f\u001e\u0013fqR,gn]5p]V!\u0011qMA9)\u0011\tI'!\u001f\u0015\t\u0005-\u0014q\u000f\u000b\u0005\u0003[\n\u0019\b\u0005\u0003,g\u0005=\u0004cA\u001c\u0002r\u00111\u0011(!\u0019C\u0002iB\u0011BQA1\u0003\u0003\u0005\u001d!!\u001e\u0011\t\u00113\u0015q\u000e\u0005\u0007\u0013\u0006\u0005\u0004\u0019\u0001&\t\u000f\u0005m\u0014\u0011\ra\u0001E\u0005)A\u0005\u001e5jg\"A\u0011qPA*\t\u000b\t\t)A\ttKRd\u0015n\u001d;%Kb$XM\\:j_:,B!a!\u0002\u0010R!\u0011QQAL)\u0019\t9)!%\u0002\u0014R\u0019a+!#\t\u0013i\u000bi(!AA\u0004\u0005-\u0005\u0003\u0002#G\u0003\u001b\u00032aNAH\t\u0019I\u0014Q\u0010b\u0001u!1\u0011*! A\u0002)Cq\u0001YA?\u0001\u0004\t)\n\u0005\u0003,g\u00055\u0005bBA>\u0003{\u0002\rA\t\u0005\t\u00037\u000b\u0019\u0006\"\u0002\u0002\u001e\u0006)Bo\\%uK6\u001cF/Y2lI\u0015DH/\u001a8tS>tGcA3\u0002 \"9\u00111PAM\u0001\u0004\u0011\u0003\u0002CAR\u0003'\")!!*\u0002\u001d\u001d,G\u000fJ3yi\u0016t7/[8oaU!\u0011qUAY)\u0011\tI+!/\u0015\t\u0005-\u0016q\u0017\u000b\u0005\u0003[\u000b\u0019\f\u0005\u0003\u000ei\u0006=\u0006cA\u001c\u00022\u00121\u0011(!)C\u0002iB\u0011\"_AQ\u0003\u0003\u0005\u001d!!.\u0011\t\u00113\u0015q\u0016\u0005\u0007\u0013\u0006\u0005\u0006\u0019\u0001&\t\u000f\u0005m\u0014\u0011\u0015a\u0001E!A\u0011QXA*\t\u000b\ty,\u0001\bhKR$S\r\u001f;f]NLwN\\\u0019\u0016\t\u0005\u0005\u0017\u0011\u001a\u000b\u0005\u0003\u0007\f)\u000e\u0006\u0004\u0002F\u0006=\u0017\u0011\u001b\u000b\u0005\u0003\u000f\fY\rE\u00028\u0003\u0013$a!OA^\u0005\u0004Q\u0004BCA\u0004\u0003w\u000b\t\u0011q\u0001\u0002NB!AIRAd\u0011\u0019I\u00151\u0018a\u0001\u0015\"I\u0011qBA^\t\u0003\u0007\u00111\u001b\t\u0006\u001b\u0005M\u0011q\u0019\u0005\b\u0003w\nY\f1\u0001#\u0011!\tI.a\u0015\u0005\u0006\u0005m\u0017!D:fi\u0012*\u0007\u0010^3og&|g.\u0006\u0003\u0002^\u0006%H\u0003BAp\u0003_$b!!9\u0002l\u00065Hc\u0001,\u0002d\"Q\u00111EAl\u0003\u0003\u0005\u001d!!:\u0011\t\u00113\u0015q\u001d\t\u0004o\u0005%HAB\u001d\u0002X\n\u0007!\b\u0003\u0004J\u0003/\u0004\rA\u0013\u0005\t\u0003_\t9\u000e1\u0001\u0002h\"9\u00111PAl\u0001\u0004\u0011\u0003BCAz\u0003'\n\t\u0011\"\u0002\u0002v\u0006\u0011\u0002.Y:i\u0007>$W\rJ3yi\u0016t7/[8o)\u0011\t)$a>\t\u000f\u0005m\u0014\u0011\u001fa\u0001E!Q\u00111`A*\u0003\u0003%)!!@\u0002!\u0015\fX/\u00197tI\u0015DH/\u001a8tS>tG\u0003BA\u0000\u0005\u0007!B!a\u0011\u0003\u0002!I\u00111JA}\u0003\u0003\u0005\rA\u0010\u0005\b\u0003w\nI\u00101\u0001#\u0001")
public final class RichNBTTagCompound
{
    private final NBTTagCompound tag;
    
    public static boolean equals$extension(final NBTTagCompound $this, final Object x$1) {
        return RichNBTTagCompound$.MODULE$.equals$extension($this, x$1);
    }
    
    public static int hashCode$extension(final NBTTagCompound $this) {
        return RichNBTTagCompound$.MODULE$.hashCode$extension($this);
    }
    
    public static <T> void set$extension(final NBTTagCompound $this, final String name, final T value, final Type<T> evidence$5) {
        RichNBTTagCompound$.MODULE$.set$extension($this, name, value, evidence$5);
    }
    
    public static <T> T get$extension1(final NBTTagCompound $this, final String name, final Function0<T> default1, final Type<T> evidence$4) {
        return RichNBTTagCompound$.MODULE$.get$extension1($this, name, default1, evidence$4);
    }
    
    public static <T> Option<T> get$extension0(final NBTTagCompound $this, final String name, final Type<T> evidence$3) {
        return RichNBTTagCompound$.MODULE$.get$extension0($this, name, evidence$3);
    }
    
    public static Some<ItemStack> toItemStack$extension(final NBTTagCompound $this) {
        return RichNBTTagCompound$.MODULE$.toItemStack$extension($this);
    }
    
    public static <T> void setList$extension(final NBTTagCompound $this, final String name, final Iterable<T> v, final Type<T> evidence$2) {
        RichNBTTagCompound$.MODULE$.setList$extension($this, name, v, evidence$2);
    }
    
    public static <T> Iterable<T> getList$extension(final NBTTagCompound $this, final String name, final Type<T> evidence$1) {
        return RichNBTTagCompound$.MODULE$.getList$extension($this, name, evidence$1);
    }
    
    public NBTTagCompound tag() {
        return this.tag;
    }
    
    public <T> Iterable<T> getList(final String name, final Type<T> evidence$1) {
        return RichNBTTagCompound$.MODULE$.getList$extension(this.tag(), name, evidence$1);
    }
    
    public <T> void setList(final String name, final Iterable<T> v, final Type<T> evidence$2) {
        RichNBTTagCompound$.MODULE$.setList$extension(this.tag(), name, v, evidence$2);
    }
    
    public Some<ItemStack> toItemStack() {
        return RichNBTTagCompound$.MODULE$.toItemStack$extension(this.tag());
    }
    
    public <T> Option<T> get(final String name, final Type<T> evidence$3) {
        return RichNBTTagCompound$.MODULE$.get$extension0(this.tag(), name, evidence$3);
    }
    
    public <T> T get(final String name, final Function0<T> default, final Type<T> evidence$4) {
        return RichNBTTagCompound$.MODULE$.get$extension1(this.tag(), name, default, evidence$4);
    }
    
    public <T> void set(final String name, final T value, final Type<T> evidence$5) {
        RichNBTTagCompound$.MODULE$.set$extension(this.tag(), name, value, evidence$5);
    }
    
    @Override
    public int hashCode() {
        return RichNBTTagCompound$.MODULE$.hashCode$extension(this.tag());
    }
    
    @Override
    public boolean equals(final Object x$1) {
        return RichNBTTagCompound$.MODULE$.equals$extension(this.tag(), x$1);
    }
    
    public RichNBTTagCompound(final NBTTagCompound tag) {
        this.tag = tag;
    }
}

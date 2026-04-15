// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.network;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import net.minecraft.nbt.NBTTagCompound;
import scala.reflect.ScalaSignature;
import scala.Serializable;

@ScalaSignature(bytes = "\u0006\u0001-4A!\u0001\u0002\u0001\u0017\t9bJ\u0011+UC\u001e\u001cu.\u001c9pk:$7+\u001a:jC2L'0\u001a\u0006\u0003\u0007\u0011\tqA\\3uo>\u00148N\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\n\u0004\u00011\u0011\u0002CA\u0007\u0011\u001b\u0005q!\"A\b\u0002\u000bM\u001c\u0017\r\\1\n\u0005Eq!AB!osJ+g\r\u0005\u0002\u000e'%\u0011AC\u0004\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\t-\u0001\u0011\t\u0019!C\u0001/\u0005\u0019A/Y4\u0016\u0003a\u0001\"!\u0007\u0010\u000e\u0003iQ!a\u0007\u000f\u0002\u00079\u0014GO\u0003\u0002\u001e\u0011\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003?i\u0011aB\u0014\"U)\u0006<7i\\7q_VtG\r\u0003\u0005\"\u0001\t\u0005\r\u0011\"\u0001#\u0003\u001d!\u0018mZ0%KF$\"a\t\u0014\u0011\u00055!\u0013BA\u0013\u000f\u0005\u0011)f.\u001b;\t\u000f\u001d\u0002\u0013\u0011!a\u00011\u0005\u0019\u0001\u0010J\u0019\t\u0011%\u0002!\u0011!Q!\na\tA\u0001^1hA!)1\u0006\u0001C\u0001Y\u00051A(\u001b8jiz\"\"!L\u0018\u0011\u00059\u0002Q\"\u0001\u0002\t\u000fYQ\u0003\u0013!a\u00011!)\u0011\u0007\u0001C\u0005e\u0005YqO]5uK>\u0013'.Z2u)\t\u00193\u0007C\u00035a\u0001\u0007Q'A\u0002pkR\u0004\"AN\u001e\u000e\u0003]R!\u0001O\u001d\u0002\u0005%|'\"\u0001\u001e\u0002\t)\fg/Y\u0005\u0003y]\u0012!c\u00142kK\u000e$x*\u001e;qkR\u001cFO]3b[\")a\b\u0001C\u0005\u007f\u0005Q!/Z1e\u001f\nTWm\u0019;\u0015\u0005\r\u0002\u0005\"B!>\u0001\u0004\u0011\u0015AA5o!\t14)\u0003\u0002Eo\t\trJ\u00196fGRLe\u000e];u'R\u0014X-Y7\b\u000b\u0019\u0013\u0001\u0012A$\u0002/9\u0013E\u000bV1h\u0007>l\u0007o\\;oIN+'/[1mSj,\u0007C\u0001\u0018I\r\u0015\t!\u0001#\u0001J'\rAEB\u0005\u0005\u0006W!#\ta\u0013\u000b\u0002\u000f\")Q\n\u0013C\u0002\u001d\u0006Y1/\u001a:3G>tG/\u001a8u)\tAr\nC\u0003Q\u0019\u0002\u0007Q&A\u0001w\u0011\u0015\u0011\u0006\nb\u0001T\u0003-\u0019wN\u001c;f]R\u00144/\u001a:\u0015\u00055\"\u0006\"\u0002)R\u0001\u0004A\u0002b\u0002,I#\u0003%\taV\u0001\u001cI1,7o]5oSR$sM]3bi\u0016\u0014H\u0005Z3gCVdG\u000fJ\u0019\u0016\u0003aS#\u0001G-,\u0003i\u0003\"a\u00171\u000e\u0003qS!!\u00180\u0002\u0013Ut7\r[3dW\u0016$'BA0\u000f\u0003)\tgN\\8uCRLwN\\\u0005\u0003Cr\u0013\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001d\u0019\u0007*!A\u0005\n\u0011\f1B]3bIJ+7o\u001c7wKR\tQ\r\u0005\u0002gS6\tqM\u0003\u0002is\u0005!A.\u00198h\u0013\tQwM\u0001\u0004PE*,7\r\u001e")
public class NBTTagCompoundSerialize implements Serializable
{
    private NBTTagCompound tag;
    
    public static NBTTagCompound $lessinit$greater$default$1() {
        return NBTTagCompoundSerialize$.MODULE$.$lessinit$greater$default$1();
    }
    
    public static NBTTagCompoundSerialize content2ser(final NBTTagCompound v) {
        return NBTTagCompoundSerialize$.MODULE$.content2ser(v);
    }
    
    public static NBTTagCompound ser2content(final NBTTagCompoundSerialize v) {
        return NBTTagCompoundSerialize$.MODULE$.ser2content(v);
    }
    
    public NBTTagCompound tag() {
        return this.tag;
    }
    
    public void tag_$eq(final NBTTagCompound x$1) {
        this.tag = x$1;
    }
    
    private void writeObject(final ObjectOutputStream out) {
        out.writeObject(NBTHelper$.MODULE$.toBytes(this.tag()));
    }
    
    private void readObject(final ObjectInputStream in) {
        this.tag_$eq(NBTHelper$.MODULE$.fromBytes((byte[])in.readObject(), NBTHelper$.MODULE$.fromBytes$default$2()));
    }
    
    public NBTTagCompoundSerialize(final NBTTagCompound tag) {
        this.tag = tag;
    }
}

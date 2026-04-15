// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.property;

import java.util.Collection;
import scala.reflect.ScalaSignature;
import net.minecraft.block.properties.IProperty;

@ScalaSignature(bytes = "\u0006\u0001a3Q!\u0001\u0002\u0002\u0002-\u0011abU5na2,\u0007K]8qKJ$\u0018P\u0003\u0002\u0004\t\u0005A\u0001O]8qKJ$\u0018P\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\u000b\u0003\u0019\u0005\u001a2\u0001A\u0007\u0016!\tq1#D\u0001\u0010\u0015\t\u0001\u0012#\u0001\u0003mC:<'\"\u0001\n\u0002\t)\fg/Y\u0005\u0003)=\u0011aa\u00142kK\u000e$\bc\u0001\f\u001e?5\tqC\u0003\u0002\u00193\u0005Q\u0001O]8qKJ$\u0018.Z:\u000b\u0005iY\u0012!\u00022m_\u000e\\'B\u0001\u000f\t\u0003%i\u0017N\\3de\u00064G/\u0003\u0002\u001f/\tI\u0011\n\u0015:pa\u0016\u0014H/\u001f\t\u0003A\u0005b\u0001\u0001B\u0003#\u0001\t\u00071EA\u0001U#\t!#\u0006\u0005\u0002&Q5\taEC\u0001(\u0003\u0015\u00198-\u00197b\u0013\tIcEA\u0004O_RD\u0017N\\4\u0011\u00079Ys$\u0003\u0002-\u001f\tQ1i\\7qCJ\f'\r\\3\t\u00119\u0002!Q1A\u0005\u0002=\nAA\\1nKV\t\u0001\u0007\u0005\u00022i9\u0011QEM\u0005\u0003g\u0019\na\u0001\u0015:fI\u00164\u0017BA\u001b7\u0005\u0019\u0019FO]5oO*\u00111G\n\u0005\tq\u0001\u0011\t\u0011)A\u0005a\u0005)a.Y7fA!A!\b\u0001B\u0001B\u0003%1(A\u0002dYN\u00042!\r\u001f \u0013\tidGA\u0003DY\u0006\u001c8\u000fC\u0003@\u0001\u0011\u0005\u0001)\u0001\u0004=S:LGO\u0010\u000b\u0004\u0003\u000e#\u0005c\u0001\"\u0001?5\t!\u0001C\u0003/}\u0001\u0007\u0001\u0007C\u0003;}\u0001\u00071\bC\u0003G\u0001\u0011\u0005s)A\u0007hKR4\u0016\r\\;f\u00072\f7o\u001d\u000b\u0002w!)\u0011\n\u0001C!\u0015\u00069q-\u001a;OC6,G#\u0001\u0019\t\u000b%\u0003a\u0011\t'\u0015\u0005Aj\u0005\"\u0002(L\u0001\u0004y\u0012!\u0002<bYV,\u0007\"\u0002)\u0001\r\u0003\n\u0016\u0001E4fi\u0006cGn\\<fIZ\u000bG.^3t)\u0005\u0011\u0006cA*W?5\tAK\u0003\u0002V#\u0005!Q\u000f^5m\u0013\t9FK\u0001\u0006D_2dWm\u0019;j_:\u0004")
public abstract class SimpleProperty<T extends Comparable<T>> implements IProperty<T>
{
    private final String name;
    private final Class<T> cls;
    
    public String name() {
        return this.name;
    }
    
    public Class<T> func_177699_b() {
        return this.cls;
    }
    
    public String func_177701_a() {
        return this.name();
    }
    
    public abstract String func_177702_a(final T p0);
    
    public abstract Collection<T> func_177700_c();
    
    public SimpleProperty(final String name, final Class<T> cls) {
        this.name = name;
        this.cls = cls;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

public final class NullDefaultValue extends AnnotationDefaultValue
{
    public static final NullDefaultValue INSTANCE;
    
    private NullDefaultValue() {
        super(null);
    }
    
    static {
        INSTANCE = new NullDefaultValue();
    }
}

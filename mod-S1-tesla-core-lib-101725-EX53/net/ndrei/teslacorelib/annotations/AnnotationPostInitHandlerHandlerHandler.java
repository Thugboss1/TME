// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.annotations;

import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.jvm.functions.Function3;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003" }, d2 = { "Lnet/ndrei/teslacorelib/annotations/AnnotationPostInitHandlerHandlerHandler;", "Lnet/ndrei/teslacorelib/annotations/BaseAnnotationHandler;", "()V", "tesla-core-lib" })
public final class AnnotationPostInitHandlerHandlerHandler extends BaseAnnotationHandler<BaseAnnotationHandler<?>>
{
    public static final AnnotationPostInitHandlerHandlerHandler INSTANCE;
    
    private AnnotationPostInitHandlerHandlerHandler() {
        super((Function3)AnnotationPostInitHandlerHandlerHandler$1.INSTANCE, new KClass[] { Reflection.getOrCreateKotlinClass((Class)AnnotationPostInitHandler.class) });
    }
    
    static {
        INSTANCE = new AnnotationPostInitHandlerHandlerHandler();
    }
}

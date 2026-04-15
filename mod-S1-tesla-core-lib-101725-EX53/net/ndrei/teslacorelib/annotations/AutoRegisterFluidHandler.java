// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.annotations;

import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.jvm.functions.Function3;
import kotlin.Metadata;
import net.minecraftforge.fluids.Fluid;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004" }, d2 = { "Lnet/ndrei/teslacorelib/annotations/AutoRegisterFluidHandler;", "Lnet/ndrei/teslacorelib/annotations/BaseAnnotationHandler;", "Lnet/minecraftforge/fluids/Fluid;", "()V", "tesla-core-lib" })
public final class AutoRegisterFluidHandler extends BaseAnnotationHandler<Fluid>
{
    public static final AutoRegisterFluidHandler INSTANCE;
    
    private AutoRegisterFluidHandler() {
        super((Function3)AutoRegisterFluidHandler$1.INSTANCE, new KClass[] { Reflection.getOrCreateKotlinClass((Class)AutoRegisterFluid.class) });
    }
    
    static {
        INSTANCE = new AutoRegisterFluidHandler();
    }
}

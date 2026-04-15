// 
// Decompiled by Procyon v0.6.0
// 

package net.shadowfacts.forgelin;

import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.ModContainer;
import org.jetbrains.annotations.Nullable;
import java.lang.reflect.Method;
import net.minecraftforge.fml.common.FMLModContainer;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Field;
import org.apache.logging.log4j.Logger;
import kotlin.Metadata;
import net.minecraftforge.fml.common.ILanguageAdapter;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J.\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J&\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0016J$\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00192\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u001b\u001a\u00020\u0007H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e" }, d2 = { "Lnet/shadowfacts/forgelin/KotlinAdapter;", "Lnet/minecraftforge/fml/common/ILanguageAdapter;", "()V", "log", "Lorg/apache/logging/log4j/Logger;", "kotlin.jvm.PlatformType", "getNewInstance", "", "container", "Lnet/minecraftforge/fml/common/FMLModContainer;", "objectClass", "Ljava/lang/Class;", "classLoader", "Ljava/lang/ClassLoader;", "factoryMarkedAnnotation", "Ljava/lang/reflect/Method;", "setInternalProxies", "", "mod", "Lnet/minecraftforge/fml/common/ModContainer;", "side", "Lnet/minecraftforge/fml/relauncher/Side;", "loader", "setProxy", "target", "Ljava/lang/reflect/Field;", "proxyTarget", "proxy", "supportsStatics", "", "Forgelin" })
public final class KotlinAdapter implements ILanguageAdapter
{
    private final Logger log;
    
    public boolean supportsStatics() {
        return false;
    }
    
    public void setProxy(@NotNull final Field target, @NotNull final Class<?> proxyTarget, @NotNull final Object proxy) {
        Intrinsics.checkParameterIsNotNull(target, "target");
        Intrinsics.checkParameterIsNotNull(proxyTarget, "proxyTarget");
        Intrinsics.checkParameterIsNotNull(proxy, "proxy");
        final Logger log = this.log;
        final StringBuilder append = new StringBuilder().append("Setting proxy: ");
        final Class<?> declaringClass = target.getDeclaringClass();
        Intrinsics.checkExpressionValueIsNotNull(declaringClass, "target.declaringClass");
        log.debug(append.append(declaringClass.getSimpleName()).append('.').append(target.getName()).append(" -> ").append(proxy).toString());
        target.set(JvmClassMappingKt.getKotlinClass(proxyTarget).getObjectInstance(), proxy);
    }
    
    @NotNull
    public Object getNewInstance(@NotNull final FMLModContainer container, @NotNull final Class<?> objectClass, @NotNull final ClassLoader classLoader, @Nullable final Method factoryMarkedAnnotation) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(objectClass, "objectClass");
        Intrinsics.checkParameterIsNotNull(classLoader, "classLoader");
        this.log.debug("FML has asked for " + objectClass.getSimpleName() + " to be constructed");
        Object o;
        if ((o = JvmClassMappingKt.getKotlinClass(objectClass).getObjectInstance()) == null) {
            Intrinsics.checkExpressionValueIsNotNull(o = objectClass.newInstance(), "objectClass.newInstance()");
        }
        return o;
    }
    
    public void setInternalProxies(@Nullable final ModContainer mod, @Nullable final Side side, @Nullable final ClassLoader loader) {
    }
    
    public KotlinAdapter() {
        this.log = LogManager.getLogger("KotlinAdapter");
    }
}

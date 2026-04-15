// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.KCallableImpl;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.AccessibleObject;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import kotlin.reflect.KMutableProperty;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KCallable;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\",\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0000\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0002\u0010\u0004\"\u0004\b\u0005\u0010\u0006¨\u0006\u0007" }, d2 = { "value", "", "isAccessible", "Lkotlin/reflect/KCallable;", "(Lkotlin/reflect/KCallable;)Z", "setAccessible", "(Lkotlin/reflect/KCallable;Z)V", "kotlin-reflection" })
@JvmName(name = "KCallablesJvm")
public final class KCallablesJvm
{
    public static final boolean isAccessible(@NotNull final KCallable<?> $this$isAccessible) {
        Intrinsics.checkParameterIsNotNull($this$isAccessible, "$this$isAccessible");
        boolean b;
        if ($this$isAccessible instanceof KMutableProperty) {
            final Field javaField = ReflectJvmMapping.getJavaField((KProperty<?>)$this$isAccessible);
            if (javaField == null || javaField.isAccessible()) {
                final Method javaGetter = ReflectJvmMapping.getJavaGetter((KProperty<?>)$this$isAccessible);
                if (javaGetter == null || javaGetter.isAccessible()) {
                    final Method javaSetter = ReflectJvmMapping.getJavaSetter((KMutableProperty<?>)$this$isAccessible);
                    if (javaSetter == null || javaSetter.isAccessible()) {
                        b = true;
                        return b;
                    }
                }
            }
            b = false;
        }
        else if ($this$isAccessible instanceof KProperty) {
            final Field javaField2 = ReflectJvmMapping.getJavaField((KProperty<?>)$this$isAccessible);
            if (javaField2 == null || javaField2.isAccessible()) {
                final Method javaGetter2 = ReflectJvmMapping.getJavaGetter((KProperty<?>)$this$isAccessible);
                if (javaGetter2 == null || javaGetter2.isAccessible()) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        else if ($this$isAccessible instanceof KProperty.Getter) {
            final Field javaField3 = ReflectJvmMapping.getJavaField(((KProperty.Accessor)(KProperty.Getter)$this$isAccessible).getProperty());
            if (javaField3 == null || javaField3.isAccessible()) {
                final Method javaMethod = ReflectJvmMapping.getJavaMethod((KFunction<?>)$this$isAccessible);
                if (javaMethod == null || javaMethod.isAccessible()) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        else if ($this$isAccessible instanceof KMutableProperty.Setter) {
            final Field javaField4 = ReflectJvmMapping.getJavaField(((KProperty.Accessor)(KMutableProperty.Setter)$this$isAccessible).getProperty());
            if (javaField4 == null || javaField4.isAccessible()) {
                final Method javaMethod2 = ReflectJvmMapping.getJavaMethod((KFunction<?>)$this$isAccessible);
                if (javaMethod2 == null || javaMethod2.isAccessible()) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        else {
            if (!($this$isAccessible instanceof KFunction)) {
                throw new UnsupportedOperationException("Unknown callable: " + $this$isAccessible + " (" + ((KProperty<?>)$this$isAccessible).getClass() + ')');
            }
            final Method javaMethod3 = ReflectJvmMapping.getJavaMethod((KFunction<?>)$this$isAccessible);
            if (javaMethod3 == null || javaMethod3.isAccessible()) {
                final KCallableImpl<?> kCallableImpl = UtilKt.asKCallableImpl($this$isAccessible);
                Member member = null;
                Object o = null;
                Label_0330: {
                    if (kCallableImpl != null) {
                        final Caller defaultCaller = kCallableImpl.getDefaultCaller();
                        if (defaultCaller != null) {
                            o = (member = defaultCaller.getMember());
                            break Label_0330;
                        }
                    }
                    o = (member = null);
                }
                if (!(member instanceof AccessibleObject)) {
                    o = null;
                }
                final AccessibleObject accessibleObject = (AccessibleObject)o;
                if (accessibleObject == null || accessibleObject.isAccessible()) {
                    final Constructor<Object> javaConstructor = ReflectJvmMapping.getJavaConstructor((KFunction<?>)$this$isAccessible);
                    if (javaConstructor == null || javaConstructor.isAccessible()) {
                        b = true;
                        return b;
                    }
                }
            }
            b = false;
        }
        return b;
    }
    
    public static final void setAccessible(@NotNull final KCallable<?> $this$isAccessible, final boolean value) {
        Intrinsics.checkParameterIsNotNull($this$isAccessible, "$this$isAccessible");
        if ($this$isAccessible instanceof KMutableProperty) {
            final Field javaField = ReflectJvmMapping.getJavaField((KProperty<?>)$this$isAccessible);
            if (javaField != null) {
                javaField.setAccessible(value);
            }
            final Method javaGetter = ReflectJvmMapping.getJavaGetter((KProperty<?>)$this$isAccessible);
            if (javaGetter != null) {
                javaGetter.setAccessible(value);
            }
            final Method javaSetter = ReflectJvmMapping.getJavaSetter((KMutableProperty<?>)$this$isAccessible);
            if (javaSetter != null) {
                javaSetter.setAccessible(value);
            }
        }
        else if ($this$isAccessible instanceof KProperty) {
            final Field javaField2 = ReflectJvmMapping.getJavaField((KProperty<?>)$this$isAccessible);
            if (javaField2 != null) {
                javaField2.setAccessible(value);
            }
            final Method javaGetter2 = ReflectJvmMapping.getJavaGetter((KProperty<?>)$this$isAccessible);
            if (javaGetter2 != null) {
                javaGetter2.setAccessible(value);
            }
        }
        else if ($this$isAccessible instanceof KProperty.Getter) {
            final Field javaField3 = ReflectJvmMapping.getJavaField(((KProperty.Accessor)(KProperty.Getter)$this$isAccessible).getProperty());
            if (javaField3 != null) {
                javaField3.setAccessible(value);
            }
            final Method javaMethod = ReflectJvmMapping.getJavaMethod((KFunction<?>)$this$isAccessible);
            if (javaMethod != null) {
                javaMethod.setAccessible(value);
            }
        }
        else if ($this$isAccessible instanceof KMutableProperty.Setter) {
            final Field javaField4 = ReflectJvmMapping.getJavaField(((KProperty.Accessor)(KMutableProperty.Setter)$this$isAccessible).getProperty());
            if (javaField4 != null) {
                javaField4.setAccessible(value);
            }
            final Method javaMethod2 = ReflectJvmMapping.getJavaMethod((KFunction<?>)$this$isAccessible);
            if (javaMethod2 != null) {
                javaMethod2.setAccessible(value);
            }
        }
        else {
            if (!($this$isAccessible instanceof KFunction)) {
                throw new UnsupportedOperationException("Unknown callable: " + $this$isAccessible + " (" + ((KProperty<?>)$this$isAccessible).getClass() + ')');
            }
            final Method javaMethod3 = ReflectJvmMapping.getJavaMethod((KFunction<?>)$this$isAccessible);
            if (javaMethod3 != null) {
                javaMethod3.setAccessible(value);
            }
            final KCallableImpl<?> kCallableImpl = UtilKt.asKCallableImpl($this$isAccessible);
            Member member = null;
            Object o = null;
            Label_0280: {
                if (kCallableImpl != null) {
                    final Caller defaultCaller = kCallableImpl.getDefaultCaller();
                    if (defaultCaller != null) {
                        o = (member = defaultCaller.getMember());
                        break Label_0280;
                    }
                }
                o = (member = null);
            }
            if (!(member instanceof AccessibleObject)) {
                o = null;
            }
            final AccessibleObject accessibleObject = (AccessibleObject)o;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(true);
            }
            final Constructor<Object> javaConstructor = ReflectJvmMapping.getJavaConstructor((KFunction<?>)$this$isAccessible);
            if (javaConstructor != null) {
                javaConstructor.setAccessible(value);
            }
        }
    }
}

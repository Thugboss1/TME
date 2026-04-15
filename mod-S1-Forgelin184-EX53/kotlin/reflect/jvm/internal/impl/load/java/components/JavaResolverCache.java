// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.components;

import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface JavaResolverCache
{
    public static final JavaResolverCache EMPTY = new JavaResolverCache() {
        @Nullable
        @Override
        public ClassDescriptor getClassResolvedFromSource(@NotNull final FqName fqName) {
            if (fqName == null) {
                $$$reportNull$$$0(0);
            }
            return null;
        }
        
        @Override
        public void recordMethod(@NotNull final JavaMethod method, @NotNull final SimpleFunctionDescriptor descriptor) {
            if (method == null) {
                $$$reportNull$$$0(1);
            }
            if (descriptor == null) {
                $$$reportNull$$$0(2);
            }
        }
        
        @Override
        public void recordConstructor(@NotNull final JavaElement element, @NotNull final ConstructorDescriptor descriptor) {
            if (element == null) {
                $$$reportNull$$$0(3);
            }
            if (descriptor == null) {
                $$$reportNull$$$0(4);
            }
        }
        
        @Override
        public void recordField(@NotNull final JavaField field, @NotNull final PropertyDescriptor descriptor) {
            if (field == null) {
                $$$reportNull$$$0(5);
            }
            if (descriptor == null) {
                $$$reportNull$$$0(6);
            }
        }
        
        @Override
        public void recordClass(@NotNull final JavaClass javaClass, @NotNull final ClassDescriptor descriptor) {
            if (javaClass == null) {
                $$$reportNull$$$0(7);
            }
            if (descriptor == null) {
                $$$reportNull$$$0(8);
            }
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] array = new Object[3];
            switch (n) {
                default: {
                    array[0] = "fqName";
                    break;
                }
                case 1: {
                    array[0] = "method";
                    break;
                }
                case 2:
                case 4:
                case 6:
                case 8: {
                    array[0] = "descriptor";
                    break;
                }
                case 3: {
                    array[0] = "element";
                    break;
                }
                case 5: {
                    array[0] = "field";
                    break;
                }
                case 7: {
                    array[0] = "javaClass";
                    break;
                }
            }
            array[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
            switch (n) {
                default: {
                    array[2] = "getClassResolvedFromSource";
                    break;
                }
                case 1:
                case 2: {
                    array[2] = "recordMethod";
                    break;
                }
                case 3:
                case 4: {
                    array[2] = "recordConstructor";
                    break;
                }
                case 5:
                case 6: {
                    array[2] = "recordField";
                    break;
                }
                case 7:
                case 8: {
                    array[2] = "recordClass";
                    break;
                }
            }
            throw new IllegalArgumentException(String.format(s, array));
        }
    };
    
    @Nullable
    ClassDescriptor getClassResolvedFromSource(@NotNull final FqName p0);
    
    void recordMethod(@NotNull final JavaMethod p0, @NotNull final SimpleFunctionDescriptor p1);
    
    void recordConstructor(@NotNull final JavaElement p0, @NotNull final ConstructorDescriptor p1);
    
    void recordField(@NotNull final JavaField p0, @NotNull final PropertyDescriptor p1);
    
    void recordClass(@NotNull final JavaClass p0, @NotNull final ClassDescriptor p1);
}

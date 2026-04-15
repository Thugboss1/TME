// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.components;

import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.structure.ReflectJavaElement;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b" }, d2 = { "Lkotlin/reflect/jvm/internal/components/RuntimeSourceElementFactory;", "Lkotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElementFactory;", "()V", "source", "Lkotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElement;", "javaElement", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;", "RuntimeSourceElement", "descriptors.runtime" })
public final class RuntimeSourceElementFactory implements JavaSourceElementFactory
{
    public static final RuntimeSourceElementFactory INSTANCE;
    
    @NotNull
    @Override
    public JavaSourceElement source(@NotNull final JavaElement javaElement) {
        Intrinsics.checkParameterIsNotNull(javaElement, "javaElement");
        return new RuntimeSourceElement((ReflectJavaElement)javaElement);
    }
    
    private RuntimeSourceElementFactory() {
    }
    
    static {
        INSTANCE = new RuntimeSourceElementFactory();
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b" }, d2 = { "Lkotlin/reflect/jvm/internal/components/RuntimeSourceElementFactory$RuntimeSourceElement;", "Lkotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElement;", "javaElement", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaElement;", "(Lkotlin/reflect/jvm/internal/structure/ReflectJavaElement;)V", "getJavaElement", "()Lkotlin/reflect/jvm/internal/structure/ReflectJavaElement;", "getContainingFile", "Lkotlin/reflect/jvm/internal/impl/descriptors/SourceFile;", "toString", "", "descriptors.runtime" })
    public static final class RuntimeSourceElement implements JavaSourceElement
    {
        @NotNull
        private final ReflectJavaElement javaElement;
        
        @NotNull
        @Override
        public String toString() {
            return this.getClass().getName() + ": " + this.getJavaElement().toString();
        }
        
        @NotNull
        @Override
        public SourceFile getContainingFile() {
            final SourceFile no_SOURCE_FILE = SourceFile.NO_SOURCE_FILE;
            Intrinsics.checkExpressionValueIsNotNull(no_SOURCE_FILE, "SourceFile.NO_SOURCE_FILE");
            return no_SOURCE_FILE;
        }
        
        @NotNull
        @Override
        public ReflectJavaElement getJavaElement() {
            return this.javaElement;
        }
        
        public RuntimeSourceElement(@NotNull final ReflectJavaElement javaElement) {
            Intrinsics.checkParameterIsNotNull(javaElement, "javaElement");
            this.javaElement = javaElement;
        }
    }
}

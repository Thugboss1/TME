// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.KotlinMetadataFinder;

public interface KotlinClassFinder extends KotlinMetadataFinder
{
    @Nullable
    Result findKotlinClassOrContent(@NotNull final ClassId p0);
    
    @Nullable
    Result findKotlinClassOrContent(@NotNull final JavaClass p0);
    
    public abstract static class Result
    {
        @Nullable
        public final KotlinJvmBinaryClass toKotlinJvmBinaryClass() {
            Result result = this;
            if (!(this instanceof KotlinClass)) {
                result = null;
            }
            final KotlinClass kotlinClass = (KotlinClass)result;
            return (kotlinClass != null) ? kotlinClass.getKotlinJvmBinaryClass() : null;
        }
        
        private Result() {
        }
        
        public static final class KotlinClass extends Result
        {
            @NotNull
            private final KotlinJvmBinaryClass kotlinJvmBinaryClass;
            
            @NotNull
            public final KotlinJvmBinaryClass getKotlinJvmBinaryClass() {
                return this.kotlinJvmBinaryClass;
            }
            
            public KotlinClass(@NotNull final KotlinJvmBinaryClass kotlinJvmBinaryClass) {
                Intrinsics.checkParameterIsNotNull(kotlinJvmBinaryClass, "kotlinJvmBinaryClass");
                super(null);
                this.kotlinJvmBinaryClass = kotlinJvmBinaryClass;
            }
            
            @NotNull
            @Override
            public String toString() {
                return "KotlinClass(kotlinJvmBinaryClass=" + this.kotlinJvmBinaryClass + ")";
            }
            
            @Override
            public int hashCode() {
                final KotlinJvmBinaryClass kotlinJvmBinaryClass = this.kotlinJvmBinaryClass;
                return (kotlinJvmBinaryClass != null) ? kotlinJvmBinaryClass.hashCode() : 0;
            }
            
            @Override
            public boolean equals(@Nullable final Object o) {
                return this == o || (o instanceof KotlinClass && Intrinsics.areEqual(this.kotlinJvmBinaryClass, ((KotlinClass)o).kotlinJvmBinaryClass));
            }
        }
        
        public static final class ClassFileContent extends Result
        {
            @NotNull
            private final byte[] content;
            
            @NotNull
            public final byte[] getContent() {
                return this.content;
            }
            
            @NotNull
            @Override
            public String toString() {
                return "ClassFileContent(content=" + Arrays.toString(this.content) + ")";
            }
            
            @Override
            public int hashCode() {
                final byte[] content = this.content;
                return (content != null) ? Arrays.hashCode(content) : 0;
            }
            
            @Override
            public boolean equals(@Nullable final Object o) {
                return this == o || (o instanceof ClassFileContent && Intrinsics.areEqual(this.content, ((ClassFileContent)o).content));
            }
        }
    }
}

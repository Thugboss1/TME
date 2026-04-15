// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import org.jetbrains.annotations.NotNull;

public interface JavaClassFinder
{
    @Nullable
    JavaClass findClass(@NotNull final Request p0);
    
    @Nullable
    JavaPackage findPackage(@NotNull final FqName p0);
    
    @Nullable
    Set<String> knownClassNamesInPackage(@NotNull final FqName p0);
    
    public static final class Request
    {
        @NotNull
        private final ClassId classId;
        @Nullable
        private final byte[] previouslyFoundClassFileContent;
        @Nullable
        private final JavaClass outerClass;
        
        @NotNull
        public final ClassId getClassId() {
            return this.classId;
        }
        
        public Request(@NotNull final ClassId classId, @Nullable final byte[] previouslyFoundClassFileContent, @Nullable final JavaClass outerClass) {
            Intrinsics.checkParameterIsNotNull(classId, "classId");
            this.classId = classId;
            this.previouslyFoundClassFileContent = previouslyFoundClassFileContent;
            this.outerClass = outerClass;
        }
        
        @NotNull
        @Override
        public String toString() {
            return "Request(classId=" + this.classId + ", previouslyFoundClassFileContent=" + Arrays.toString(this.previouslyFoundClassFileContent) + ", outerClass=" + this.outerClass + ")";
        }
        
        @Override
        public int hashCode() {
            final ClassId classId = this.classId;
            final int n = ((classId != null) ? classId.hashCode() : 0) * 31;
            final byte[] previouslyFoundClassFileContent = this.previouslyFoundClassFileContent;
            final int n2 = (n + ((previouslyFoundClassFileContent != null) ? Arrays.hashCode(previouslyFoundClassFileContent) : 0)) * 31;
            final JavaClass outerClass = this.outerClass;
            return n2 + ((outerClass != null) ? outerClass.hashCode() : 0);
        }
        
        @Override
        public boolean equals(@Nullable final Object o) {
            if (this != o) {
                if (o instanceof Request) {
                    final Request request = (Request)o;
                    if (Intrinsics.areEqual(this.classId, request.classId) && Intrinsics.areEqual(this.previouslyFoundClassFileContent, request.previouslyFoundClassFileContent) && Intrinsics.areEqual(this.outerClass, request.outerClass)) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
    }
}

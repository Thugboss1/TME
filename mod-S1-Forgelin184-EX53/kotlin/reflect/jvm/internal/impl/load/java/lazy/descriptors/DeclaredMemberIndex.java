// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;

public interface DeclaredMemberIndex
{
    @NotNull
    Collection<JavaMethod> findMethodsByName(@NotNull final Name p0);
    
    @NotNull
    Set<Name> getMethodNames();
    
    @Nullable
    JavaField findFieldByName(@NotNull final Name p0);
    
    @NotNull
    Set<Name> getFieldNames();
    
    public static final class Empty implements DeclaredMemberIndex
    {
        public static final Empty INSTANCE;
        
        @NotNull
        @Override
        public List<JavaMethod> findMethodsByName(@NotNull final Name name) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            return CollectionsKt__CollectionsKt.emptyList();
        }
        
        @NotNull
        @Override
        public Set<Name> getMethodNames() {
            return SetsKt__SetsKt.emptySet();
        }
        
        @Nullable
        @Override
        public JavaField findFieldByName(@NotNull final Name name) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            return null;
        }
        
        @NotNull
        @Override
        public Set<Name> getFieldNames() {
            return SetsKt__SetsKt.emptySet();
        }
        
        private Empty() {
        }
        
        static {
            INSTANCE = new Empty();
        }
    }
}

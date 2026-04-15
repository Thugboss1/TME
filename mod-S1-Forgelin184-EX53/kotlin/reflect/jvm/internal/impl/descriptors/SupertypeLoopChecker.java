// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

public interface SupertypeLoopChecker
{
    @NotNull
    Collection<KotlinType> findLoopsInSupertypesAndDisconnect(@NotNull final TypeConstructor p0, @NotNull final Collection<? extends KotlinType> p1, @NotNull final Function1<? super TypeConstructor, ? extends Iterable<? extends KotlinType>> p2, @NotNull final Function1<? super KotlinType, Unit> p3);
    
    public static final class EMPTY implements SupertypeLoopChecker
    {
        public static final EMPTY INSTANCE;
        
        @NotNull
        @Override
        public Collection<KotlinType> findLoopsInSupertypesAndDisconnect(@NotNull final TypeConstructor currentTypeConstructor, @NotNull final Collection<? extends KotlinType> superTypes, @NotNull final Function1<? super TypeConstructor, ? extends Iterable<? extends KotlinType>> neighbors, @NotNull final Function1<? super KotlinType, Unit> reportLoop) {
            Intrinsics.checkParameterIsNotNull(currentTypeConstructor, "currentTypeConstructor");
            Intrinsics.checkParameterIsNotNull(superTypes, "superTypes");
            Intrinsics.checkParameterIsNotNull(neighbors, "neighbors");
            Intrinsics.checkParameterIsNotNull(reportLoop, "reportLoop");
            return (Collection<KotlinType>)superTypes;
        }
        
        private EMPTY() {
        }
        
        static {
            INSTANCE = new EMPTY();
        }
    }
}

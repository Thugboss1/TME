// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;

public final class LazyScopeAdapter extends AbstractScopeAdapter
{
    private final NotNullLazyValue<MemberScope> scope;
    
    @NotNull
    @Override
    protected MemberScope getWorkerScope() {
        return this.scope.invoke();
    }
    
    public LazyScopeAdapter(@NotNull final NotNullLazyValue<? extends MemberScope> scope) {
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        this.scope = (NotNullLazyValue<MemberScope>)scope;
    }
}

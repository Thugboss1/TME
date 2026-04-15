// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.core;

import java.util.Set;
import javax.annotation.Nullable;

public interface IErrorStateRegistry
{
    void registerErrorState(final IErrorState p0);
    
    void addAlias(final IErrorState p0, final String p1);
    
    @Nullable
    IErrorState getErrorState(final short p0);
    
    IErrorState getErrorState(final String p0);
    
    Set<IErrorState> getErrorStates();
    
    IErrorLogic createErrorLogic();
}

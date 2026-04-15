// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.errors;

import forestry.api.core.IErrorState;
import com.google.common.collect.ImmutableSet;
import forestry.api.core.IErrorSource;

public class FakeErrorSource implements IErrorSource
{
    public static final FakeErrorSource instance;
    
    private FakeErrorSource() {
    }
    
    @Override
    public ImmutableSet<IErrorState> getErrorStates() {
        return (ImmutableSet<IErrorState>)ImmutableSet.of();
    }
    
    static {
        instance = new FakeErrorSource();
    }
}

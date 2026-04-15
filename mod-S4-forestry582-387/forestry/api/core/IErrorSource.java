// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.core;

import com.google.common.collect.ImmutableSet;

public interface IErrorSource
{
    ImmutableSet<IErrorState> getErrorStates();
}

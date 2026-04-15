// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.util;

import javax.annotation.Nullable;

public interface ISearchable
{
    void updateSearchQuery(@Nullable final String p0);
    
    boolean matchesQuery();
}

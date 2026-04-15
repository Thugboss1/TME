// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.export;

import javax.annotation.Nonnull;

interface Checker<T>
{
    @Nonnull
    CheckType isEqual(@Nonnull final T p0);
}

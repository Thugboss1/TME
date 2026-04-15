// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util;

import javax.annotation.Nullable;
import net.minecraft.world.World;

public interface IWorldCallable<T>
{
    @Nullable
    T call(@Nullable final World p0) throws Exception;
}

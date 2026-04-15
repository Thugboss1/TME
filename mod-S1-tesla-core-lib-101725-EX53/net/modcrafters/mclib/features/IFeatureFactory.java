// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.features;

import org.jetbrains.annotations.NotNull;
import net.modcrafters.mclib.machines.IFeaturesMachine;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006" }, d2 = { "Lnet/modcrafters/mclib/features/IFeatureFactory;", "", "createFeature", "Lnet/modcrafters/mclib/features/IFeature;", "machine", "Lnet/modcrafters/mclib/machines/IFeaturesMachine;", "tesla-core-lib" })
public interface IFeatureFactory
{
    @NotNull
    IFeature createFeature(@NotNull final IFeaturesMachine p0);
}

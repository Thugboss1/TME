// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.features;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.modcrafters.mclib.machines.IFeaturesMachine;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b" }, d2 = { "Lnet/modcrafters/mclib/features/IProxyFeature;", "Lnet/modcrafters/mclib/features/IFeatureFactory;", "createClientFeature", "Lnet/modcrafters/mclib/features/IFeature;", "machine", "Lnet/modcrafters/mclib/machines/IFeaturesMachine;", "createFeature", "createServerFeature", "tesla-core-lib" })
public interface IProxyFeature extends IFeatureFactory
{
    @NotNull
    IFeature createClientFeature(@NotNull final IFeaturesMachine p0);
    
    @NotNull
    IFeature createServerFeature(@NotNull final IFeaturesMachine p0);
    
    @NotNull
    IFeature createFeature(@NotNull final IFeaturesMachine p0);
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        @NotNull
        public static IFeature createFeature(final IProxyFeature $this, @NotNull final IFeaturesMachine machine) {
            Intrinsics.checkParameterIsNotNull((Object)machine, "machine");
            return machine.getMachineWorld().field_72995_K ? $this.createClientFeature(machine) : $this.createServerFeature(machine);
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.features;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.nbt.NBTTagCompound;
import org.jetbrains.annotations.NotNull;
import net.modcrafters.mclib.machines.IFeaturesMachine;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007" }, d2 = { "Lnet/modcrafters/mclib/features/IWorkFeature;", "Lnet/modcrafters/mclib/features/IFeature;", "canStart", "", "machine", "Lnet/modcrafters/mclib/machines/IFeaturesMachine;", "start", "tesla-core-lib" })
public interface IWorkFeature extends IFeature
{
    void canStart(@NotNull final IFeaturesMachine p0);
    
    void start(@NotNull final IFeaturesMachine p0);
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static NBTTagCompound writeSyncNBT(final IWorkFeature $this) {
            return IFeature.DefaultImpls.writeSyncNBT($this);
        }
        
        public static void readSyncNBT(final IWorkFeature $this, @NotNull final NBTTagCompound compound) {
            Intrinsics.checkParameterIsNotNull((Object)compound, "compound");
            IFeature.DefaultImpls.readSyncNBT($this, compound);
        }
    }
}

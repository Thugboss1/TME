// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.features;

import net.minecraft.nbt.NBTBase;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH&J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u0011\u001a\n \u0012*\u0004\u0018\u00010\u00020\u0002H\u0016R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013" }, d2 = { "Lnet/modcrafters/mclib/features/IFeature;", "Lnet/minecraftforge/common/util/INBTSerializable;", "Lnet/minecraft/nbt/NBTTagCompound;", "key", "", "getKey", "()Ljava/lang/String;", "added", "", "holder", "Lnet/modcrafters/mclib/features/IFeaturesHolder;", "canBeAddedTo", "", "machine", "readSyncNBT", "compound", "removed", "writeSyncNBT", "kotlin.jvm.PlatformType", "tesla-core-lib" })
public interface IFeature extends INBTSerializable<NBTTagCompound>
{
    @NotNull
    String getKey();
    
    boolean canBeAddedTo(@NotNull final IFeaturesHolder p0);
    
    void added(@NotNull final IFeaturesHolder p0);
    
    void removed(@NotNull final IFeaturesHolder p0);
    
    NBTTagCompound writeSyncNBT();
    
    void readSyncNBT(@NotNull final NBTTagCompound p0);
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static NBTTagCompound writeSyncNBT(final IFeature $this) {
            return (NBTTagCompound)$this.serializeNBT();
        }
        
        public static void readSyncNBT(final IFeature $this, @NotNull final NBTTagCompound compound) {
            Intrinsics.checkParameterIsNotNull((Object)compound, "compound");
            $this.deserializeNBT((NBTBase)compound);
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.features.implementations;

import org.jetbrains.annotations.Nullable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.features.IFeaturesHolder;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.modcrafters.mclib.features.IFeature;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014" }, d2 = { "Lnet/modcrafters/mclib/features/implementations/DummyFeature;", "Lnet/modcrafters/mclib/features/IFeature;", "()V", "key", "", "getKey", "()Ljava/lang/String;", "added", "", "holder", "Lnet/modcrafters/mclib/features/IFeaturesHolder;", "canBeAddedTo", "", "machine", "deserializeNBT", "nbt", "Lnet/minecraft/nbt/NBTTagCompound;", "removed", "serializeNBT", "", "tesla-core-lib" })
public final class DummyFeature implements IFeature
{
    public static final DummyFeature INSTANCE;
    
    @NotNull
    @Override
    public String getKey() {
        return "DUMMY";
    }
    
    @Override
    public boolean canBeAddedTo(@NotNull final IFeaturesHolder machine) {
        Intrinsics.checkParameterIsNotNull((Object)machine, "machine");
        return true;
    }
    
    @Override
    public void added(@NotNull final IFeaturesHolder holder) {
        Intrinsics.checkParameterIsNotNull((Object)holder, "holder");
    }
    
    @Override
    public void removed(@NotNull final IFeaturesHolder holder) {
        Intrinsics.checkParameterIsNotNull((Object)holder, "holder");
    }
    
    public void deserializeNBT(@NotNull final NBTTagCompound nbt) {
        Intrinsics.checkParameterIsNotNull((Object)nbt, "nbt");
    }
    
    @Nullable
    public Void serializeNBT() {
        return null;
    }
    
    private DummyFeature() {
    }
    
    static {
        INSTANCE = new DummyFeature();
    }
    
    @Override
    public NBTTagCompound writeSyncNBT() {
        return DefaultImpls.writeSyncNBT(this);
    }
    
    @Override
    public void readSyncNBT(@NotNull final NBTTagCompound compound) {
        Intrinsics.checkParameterIsNotNull((Object)compound, "compound");
        DefaultImpls.readSyncNBT(this, compound);
    }
}

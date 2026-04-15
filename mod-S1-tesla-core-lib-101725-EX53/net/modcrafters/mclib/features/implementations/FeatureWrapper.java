// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.features.implementations;

import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.features.IFeaturesHolder;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import net.modcrafters.mclib.machines.IFeaturesMachine;
import kotlin.Lazy;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KProperty;
import kotlin.Metadata;
import net.modcrafters.mclib.features.IFeature;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u0014H\u0016J\u0012\u0010\u0017\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u001b\u001a\u00020\u0019H\u0016R\u001b\u0010\u0006\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\b¨\u0006\u001c" }, d2 = { "Lnet/modcrafters/mclib/features/implementations/FeatureWrapper;", "Lnet/modcrafters/mclib/features/IFeature;", "machine", "Lnet/modcrafters/mclib/machines/IFeaturesMachine;", "inner", "(Lnet/modcrafters/mclib/machines/IFeaturesMachine;Lnet/modcrafters/mclib/features/IFeature;)V", "feature", "getFeature", "()Lnet/modcrafters/mclib/features/IFeature;", "feature$delegate", "Lkotlin/Lazy;", "key", "", "getKey", "()Ljava/lang/String;", "originalFeature", "getOriginalFeature", "added", "", "holder", "Lnet/modcrafters/mclib/features/IFeaturesHolder;", "canBeAddedTo", "", "deserializeNBT", "nbt", "Lnet/minecraft/nbt/NBTTagCompound;", "removed", "serializeNBT", "tesla-core-lib" })
public final class FeatureWrapper implements IFeature
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    @NotNull
    private final IFeature originalFeature;
    @NotNull
    private final Lazy feature$delegate;
    private final IFeaturesMachine machine;
    
    static {
        $$delegatedProperties = new KProperty[] { (KProperty)Reflection.property1((PropertyReference1)new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass((Class)FeatureWrapper.class), "feature", "getFeature()Lnet/modcrafters/mclib/features/IFeature;")) };
    }
    
    @NotNull
    public final IFeature getOriginalFeature() {
        return this.originalFeature;
    }
    
    @NotNull
    public final IFeature getFeature() {
        final Lazy feature$delegate = this.feature$delegate;
        final KProperty kProperty = FeatureWrapper.$$delegatedProperties[0];
        return (IFeature)feature$delegate.getValue();
    }
    
    @NotNull
    @Override
    public String getKey() {
        return this.getFeature().getKey();
    }
    
    @Override
    public boolean canBeAddedTo(@NotNull final IFeaturesHolder machine) {
        Intrinsics.checkParameterIsNotNull((Object)machine, "machine");
        return this.getFeature().canBeAddedTo(machine);
    }
    
    @Override
    public void added(@NotNull final IFeaturesHolder holder) {
        Intrinsics.checkParameterIsNotNull((Object)holder, "holder");
        this.getFeature().added(holder);
    }
    
    @Override
    public void removed(@NotNull final IFeaturesHolder holder) {
        Intrinsics.checkParameterIsNotNull((Object)holder, "holder");
        this.getFeature().removed(holder);
    }
    
    @NotNull
    public NBTTagCompound serializeNBT() {
        final NBTBase serializeNBT = this.getFeature().serializeNBT();
        Intrinsics.checkExpressionValueIsNotNull((Object)serializeNBT, "this.feature.serializeNBT()");
        return (NBTTagCompound)serializeNBT;
    }
    
    public void deserializeNBT(@Nullable final NBTTagCompound nbt) {
        this.getFeature().deserializeNBT((NBTBase)nbt);
    }
    
    public FeatureWrapper(@NotNull final IFeaturesMachine machine, @NotNull final IFeature inner) {
        Intrinsics.checkParameterIsNotNull((Object)machine, "machine");
        Intrinsics.checkParameterIsNotNull((Object)inner, "inner");
        this.machine = machine;
        this.originalFeature = inner;
        this.feature$delegate = LazyKt.lazy((Function0)new FeatureWrapper$feature.FeatureWrapper$feature$2(this));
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

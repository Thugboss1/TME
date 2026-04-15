// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.recipes.implementations;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import net.minecraft.util.ResourceLocation;
import kotlin.Metadata;
import net.modcrafters.mclib.recipes.IMachineRecipe;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001f\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u0004\u0018\u00010\u0006J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004J\u0015\u0010\n\u001a\u00028\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\fR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lnet/modcrafters/mclib/recipes/implementations/BaseRecipeEntry;", "T", "Lnet/modcrafters/mclib/recipes/IMachineRecipe;", "type", "Ljava/lang/Class;", "registryName", "Lnet/minecraft/util/ResourceLocation;", "(Ljava/lang/Class;Lnet/minecraft/util/ResourceLocation;)V", "getRegistryName", "getRegistryType", "setRegistryName", "name", "(Lnet/minecraft/util/ResourceLocation;)Lnet/modcrafters/mclib/recipes/implementations/BaseRecipeEntry;", "tesla-core-lib" })
public abstract class BaseRecipeEntry<T extends BaseRecipeEntry<T>> implements IMachineRecipe<T>
{
    private final Class<T> type;
    private ResourceLocation registryName;
    
    @NotNull
    public final Class<T> getRegistryType() {
        return this.type;
    }
    
    @Nullable
    public final ResourceLocation getRegistryName() {
        return this.registryName;
    }
    
    @NotNull
    public final T setRegistryName(@Nullable final ResourceLocation name) {
        final BaseRecipeEntry<T> cast = this.type.cast(this);
        final BaseRecipeEntry it = cast;
        it.registryName = name;
        final BaseRecipeEntry<T> baseRecipeEntry = cast;
        Intrinsics.checkExpressionValueIsNotNull((Object)baseRecipeEntry, "this.type.cast(this).als\u2026 it.registryName = name }");
        return (T)baseRecipeEntry;
    }
    
    public BaseRecipeEntry(@NotNull final Class<T> type, @Nullable final ResourceLocation registryName) {
        Intrinsics.checkParameterIsNotNull((Object)type, "type");
        this.type = type;
        this.registryName = registryName;
    }
}

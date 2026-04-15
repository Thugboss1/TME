// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import net.minecraft.nbt.NBTBase;
import org.jetbrains.annotations.NotNull;
import net.minecraft.nbt.NBTTagCompound;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 2, d1 = { "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0001\u001a\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001c\u0010\u0005\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u001a\u0012\u0010\b\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\t" }, d2 = { "checkEmpty", "Lnet/minecraft/nbt/NBTTagCompound;", "getNullOrCompound", "key", "", "setNonNullTag", "tag", "Lnet/minecraft/nbt/NBTBase;", "wrapInTag", "tesla-core-lib" })
public final class _magic_nbtKt
{
    @NotNull
    public static final NBTTagCompound setNonNullTag(@NotNull final NBTTagCompound $receiver, @NotNull final String key, @Nullable final NBTBase tag) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        final NBTTagCompound it = $receiver;
        if (tag != null) {
            $receiver.func_74782_a(key, tag);
        }
        return $receiver;
    }
    
    @Nullable
    public static final NBTTagCompound checkEmpty(@NotNull final NBTTagCompound $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return ($receiver.func_186856_d() == 0) ? null : $receiver;
    }
    
    @Nullable
    public static final NBTTagCompound getNullOrCompound(@NotNull final NBTTagCompound $receiver, @NotNull final String key) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        return $receiver.func_150297_b(key, 10) ? $receiver.func_74775_l(key) : null;
    }
    
    @NotNull
    public static final NBTTagCompound wrapInTag(@NotNull final NBTBase $receiver, @NotNull final String key) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        final NBTTagCompound it = new NBTTagCompound();
        it.func_74782_a(key, $receiver);
        return it;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.recipes.implementations;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.modcrafters.mclib.recipes.IMachineRecipeInput;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007" }, d2 = { "Lnet/modcrafters/mclib/recipes/implementations/MachineInput;", "Lnet/modcrafters/mclib/recipes/IMachineRecipeInput;", "key", "", "(Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "tesla-core-lib" })
public abstract class MachineInput implements IMachineRecipeInput
{
    @NotNull
    private final String key;
    
    @NotNull
    @Override
    public String getKey() {
        return this.key;
    }
    
    public MachineInput(@NotNull final String key) {
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        this.key = key;
    }
    
    @Override
    public boolean isInputFor(@NotNull final IMachineRecipeInput inventory) {
        Intrinsics.checkParameterIsNotNull((Object)inventory, "inventory");
        return DefaultImpls.isInputFor(this, inventory);
    }
}

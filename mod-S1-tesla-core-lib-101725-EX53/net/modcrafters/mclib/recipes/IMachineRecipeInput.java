// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.recipes;

import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.inventory.IMachineInventory;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0000H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u000bH&J\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000e" }, d2 = { "Lnet/modcrafters/mclib/recipes/IMachineRecipeInput;", "", "key", "", "getKey", "()Ljava/lang/String;", "isInputFor", "", "inventory", "isMatch", "", "Lnet/modcrafters/mclib/inventory/IMachineInventory;", "process", "simulate", "tesla-core-lib" })
public interface IMachineRecipeInput
{
    @NotNull
    String getKey();
    
    void isMatch(@NotNull final IMachineInventory p0);
    
    void process(@NotNull final IMachineInventory p0, final boolean p1);
    
    boolean isInputFor(@NotNull final IMachineRecipeInput p0);
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static boolean isInputFor(final IMachineRecipeInput $this, @NotNull final IMachineRecipeInput inventory) {
            Intrinsics.checkParameterIsNotNull((Object)inventory, "inventory");
            return Intrinsics.areEqual((Object)inventory.getKey(), (Object)$this.getKey());
        }
    }
}

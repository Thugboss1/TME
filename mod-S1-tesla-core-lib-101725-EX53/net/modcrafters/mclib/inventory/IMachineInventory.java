// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.inventory;

import net.modcrafters.mclib.ingredients.IMachineIngredient;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0012" }, d2 = { "Lnet/modcrafters/mclib/inventory/IMachineInventory;", "", "key", "", "getKey", "()Ljava/lang/String;", "slots", "", "getSlots", "()I", "extract", "ingredient", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "fromSlot", "simulate", "", "getIngredient", "slot", "tesla-core-lib" })
public interface IMachineInventory
{
    @NotNull
    String getKey();
    
    int getSlots();
    
    @NotNull
    IMachineIngredient getIngredient(final int p0);
    
    int extract(@NotNull final IMachineIngredient p0, final int p1, final boolean p2);
}

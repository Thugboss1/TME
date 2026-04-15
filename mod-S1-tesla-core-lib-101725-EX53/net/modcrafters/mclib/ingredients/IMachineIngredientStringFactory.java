// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b" }, d2 = { "Lnet/modcrafters/mclib/ingredients/IMachineIngredientStringFactory;", "Lnet/modcrafters/mclib/ingredients/IMachineIngredientFactory;", "getIngredient", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "info", "", "isMatch", "", "tesla-core-lib" })
public interface IMachineIngredientStringFactory extends IMachineIngredientFactory
{
    boolean isMatch(@NotNull final String p0);
    
    @Nullable
    IMachineIngredient getIngredient(@NotNull final String p0);
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients.implementations;

import kotlin.TypeCastException;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.ingredients.IngredientAmountMatch;
import net.modcrafters.mclib.ingredients.IFluidIngredient;
import java.util.List;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0003H\u0014J\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013" }, d2 = { "Lnet/modcrafters/mclib/ingredients/implementations/BaseFilterItemIngredient;", "Lnet/modcrafters/mclib/ingredients/implementations/BaseItemIngredient;", "mask", "", "(Ljava/lang/String;)V", "getMask", "()Ljava/lang/String;", "getStringsFor", "", "stack", "Lnet/minecraft/item/ItemStack;", "isMatch", "", "info", "isMatchFluid", "ingredient", "Lnet/modcrafters/mclib/ingredients/IFluidIngredient;", "amountMatch", "Lnet/modcrafters/mclib/ingredients/IngredientAmountMatch;", "tesla-core-lib" })
public abstract class BaseFilterItemIngredient extends BaseItemIngredient
{
    @NotNull
    private final String mask;
    
    @NotNull
    public abstract List<String> getStringsFor(@NotNull final ItemStack p0);
    
    @Override
    protected boolean isMatchFluid(@NotNull final IFluidIngredient ingredient, @NotNull final IngredientAmountMatch amountMatch) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        Intrinsics.checkParameterIsNotNull((Object)amountMatch, "amountMatch");
        return false;
    }
    
    protected boolean isMatch(@NotNull final String info) {
        Intrinsics.checkParameterIsNotNull((Object)info, "info");
        if (StringsKt.startsWith$default((CharSequence)this.mask, '*', false, 2, (Object)null)) {
            if (StringsKt.endsWith$default((CharSequence)this.mask, '*', false, 2, (Object)null)) {
                return StringsKt.contains((CharSequence)info, (CharSequence)StringsKt.substring(this.mask, new IntRange(1, this.mask.length() - 2)), false);
            }
            final String mask = this.mask;
            final int n = 1;
            final String s = mask;
            if (s == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            final String substring = s.substring(n);
            Intrinsics.checkExpressionValueIsNotNull((Object)substring, "(this as java.lang.String).substring(startIndex)");
            return StringsKt.endsWith$default(info, substring, false, 2, (Object)null);
        }
        else {
            if (StringsKt.endsWith$default((CharSequence)this.mask, '*', false, 2, (Object)null)) {
                return StringsKt.startsWith$default(info, StringsKt.substring(this.mask, new IntRange(0, this.mask.length() - 2)), false, 2, (Object)null);
            }
            return Intrinsics.areEqual((Object)info, (Object)this.mask);
        }
    }
    
    @NotNull
    public final String getMask() {
        return this.mask;
    }
    
    public BaseFilterItemIngredient(@NotNull final String mask) {
        Intrinsics.checkParameterIsNotNull((Object)mask, "mask");
        this.mask = mask;
    }
}

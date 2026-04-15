// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.functions.Function2;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004R \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e" }, d2 = { "Lnet/modcrafters/mclib/ingredients/IngredientAmountMatch;", "", "comparer", "Lkotlin/Function2;", "", "", "(Ljava/lang/String;ILkotlin/jvm/functions/Function2;)V", "compare", "source", "", "target", "EXACT", "IGNORE_SIZE", "BE_ENOUGH", "tesla-core-lib" })
public enum IngredientAmountMatch
{
    EXACT((Function2<? super Long, ? super Long, Boolean>)IngredientAmountMatch$1.INSTANCE), 
    IGNORE_SIZE((Function2<? super Long, ? super Long, Boolean>)IngredientAmountMatch$2.INSTANCE), 
    BE_ENOUGH((Function2<? super Long, ? super Long, Boolean>)IngredientAmountMatch$3.INSTANCE);
    
    private final Function2<Long, Long, Boolean> comparer;
    
    public final boolean compare(final int source, final int target) {
        return (boolean)this.comparer.invoke((Object)(long)source, (Object)(long)target);
    }
    
    public final boolean compare(final long source, final long target) {
        return (boolean)this.comparer.invoke((Object)source, (Object)target);
    }
    
    protected IngredientAmountMatch(final Function2<? super Long, ? super Long, Boolean> comparer) {
        Intrinsics.checkParameterIsNotNull((Object)comparer, "comparer");
        super($enum_name_or_ordinal$0, $enum_name_or_ordinal$1);
        this.comparer = (Function2<Long, Long, Boolean>)comparer;
    }
}

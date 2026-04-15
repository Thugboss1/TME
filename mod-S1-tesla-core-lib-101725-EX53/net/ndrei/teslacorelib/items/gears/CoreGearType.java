// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.items.gears;

import kotlin.jvm.internal.Intrinsics;
import net.ndrei.teslacorelib.MaterialColors;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013" }, d2 = { "Lnet/ndrei/teslacorelib/items/gears/CoreGearType;", "", "material", "", "color", "", "(Ljava/lang/String;ILjava/lang/String;I)V", "getColor", "()I", "getMaterial", "()Ljava/lang/String;", "WOOD", "STONE", "IRON", "LAPIS", "REDSTONE", "GOLD", "EMERALD", "DIAMOND", "tesla-core-lib" })
public enum CoreGearType
{
    WOOD("wood", MaterialColors.WOOD.getColor()), 
    STONE("stone", MaterialColors.STONE.getColor()), 
    IRON("iron", MaterialColors.IRON.getColor()), 
    LAPIS("lapis", MaterialColors.LAPIS.getColor()), 
    REDSTONE("redstone", MaterialColors.REDSTONE.getColor()), 
    GOLD("gold", MaterialColors.GOLD.getColor()), 
    EMERALD("emerald", MaterialColors.EMERALD.getColor()), 
    DIAMOND("diamond", MaterialColors.DIAMOND.getColor());
    
    @NotNull
    private final String material;
    private final int color;
    
    @NotNull
    public final String getMaterial() {
        return this.material;
    }
    
    public final int getColor() {
        return this.color;
    }
    
    protected CoreGearType(final String material, final int color) {
        Intrinsics.checkParameterIsNotNull((Object)material, "material");
        super($enum_name_or_ordinal$0, $enum_name_or_ordinal$1);
        this.material = material;
        this.color = color;
    }
}

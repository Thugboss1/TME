// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.item.EnumDyeColor;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/ColoredItemHandlerInfo;", "", "name", "", "color", "Lnet/minecraft/item/EnumDyeColor;", "highlight", "Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;", "index", "", "(Ljava/lang/String;Lnet/minecraft/item/EnumDyeColor;Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;I)V", "getColor", "()Lnet/minecraft/item/EnumDyeColor;", "getHighlight", "()Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;", "getIndex", "()I", "setIndex", "(I)V", "getName", "()Ljava/lang/String;", "tesla-core-lib" })
public final class ColoredItemHandlerInfo
{
    @NotNull
    private final String name;
    @NotNull
    private final EnumDyeColor color;
    @NotNull
    private final BoundingRectangle highlight;
    private int index;
    
    @NotNull
    public final String getName() {
        return this.name;
    }
    
    @NotNull
    public final EnumDyeColor getColor() {
        return this.color;
    }
    
    @NotNull
    public final BoundingRectangle getHighlight() {
        return this.highlight;
    }
    
    public final int getIndex() {
        return this.index;
    }
    
    public final void setIndex(final int <set-?>) {
        this.index = <set-?>;
    }
    
    public ColoredItemHandlerInfo(@NotNull final String name, @NotNull final EnumDyeColor color, @NotNull final BoundingRectangle highlight, final int index) {
        Intrinsics.checkParameterIsNotNull((Object)name, "name");
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        Intrinsics.checkParameterIsNotNull((Object)highlight, "highlight");
        this.name = name;
        this.color = color;
        this.highlight = highlight;
        this.index = index;
    }
}

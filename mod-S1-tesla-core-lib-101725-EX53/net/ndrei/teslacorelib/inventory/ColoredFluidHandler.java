// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import net.minecraftforge.fluids.Fluid;
import kotlin.jvm.internal.Intrinsics;
import net.minecraftforge.fluids.IFluidTank;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.EnumDyeColor;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB/\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/ColoredFluidHandler;", "Lnet/ndrei/teslacorelib/inventory/FilteredFluidTank;", "tank", "Lnet/minecraftforge/fluids/IFluidTank;", "color", "Lnet/minecraft/item/EnumDyeColor;", "name", "", "boundingBox", "Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;", "(Lnet/minecraftforge/fluids/IFluidTank;Lnet/minecraft/item/EnumDyeColor;Ljava/lang/String;Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;)V", "filter", "Lnet/minecraftforge/fluids/Fluid;", "(Lnet/minecraftforge/fluids/Fluid;Lnet/minecraftforge/fluids/IFluidTank;Lnet/minecraft/item/EnumDyeColor;Ljava/lang/String;Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;)V", "getBoundingBox", "()Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;", "getColor", "()Lnet/minecraft/item/EnumDyeColor;", "getName", "()Ljava/lang/String;", "tesla-core-lib" })
public class ColoredFluidHandler extends FilteredFluidTank
{
    @NotNull
    private final EnumDyeColor color;
    @NotNull
    private final String name;
    @NotNull
    private final BoundingRectangle boundingBox;
    
    @NotNull
    public final EnumDyeColor getColor() {
        return this.color;
    }
    
    @NotNull
    public final String getName() {
        return this.name;
    }
    
    @NotNull
    public final BoundingRectangle getBoundingBox() {
        return this.boundingBox;
    }
    
    public ColoredFluidHandler(@NotNull final IFluidTank tank, @NotNull final EnumDyeColor color, @NotNull final String name, @NotNull final BoundingRectangle boundingBox) {
        Intrinsics.checkParameterIsNotNull((Object)tank, "tank");
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        Intrinsics.checkParameterIsNotNull((Object)name, "name");
        Intrinsics.checkParameterIsNotNull((Object)boundingBox, "boundingBox");
        super(tank);
        this.color = color;
        this.name = name;
        this.boundingBox = boundingBox;
    }
    
    public ColoredFluidHandler(@NotNull final Fluid filter, @NotNull final IFluidTank tank, @NotNull final EnumDyeColor color, @NotNull final String name, @NotNull final BoundingRectangle boundingBox) {
        Intrinsics.checkParameterIsNotNull((Object)filter, "filter");
        Intrinsics.checkParameterIsNotNull((Object)tank, "tank");
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        Intrinsics.checkParameterIsNotNull((Object)name, "name");
        Intrinsics.checkParameterIsNotNull((Object)boundingBox, "boundingBox");
        super(filter, tank);
        this.color = color;
        this.name = name;
        this.boundingBox = boundingBox;
    }
}

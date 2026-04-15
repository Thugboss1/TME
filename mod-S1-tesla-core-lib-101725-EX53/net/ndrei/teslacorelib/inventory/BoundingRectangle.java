// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import net.ndrei.teslacorelib.gui.FluidTankPiece;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\nR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;", "", "left", "", "top", "width", "height", "(IIII)V", "bottom", "getBottom", "()I", "getHeight", "isEmpty", "", "()Z", "getLeft", "right", "getRight", "getTop", "getWidth", "Companion", "tesla-core-lib" })
public final class BoundingRectangle
{
    private final int left;
    private final int top;
    private final int width;
    private final int height;
    @NotNull
    private static final BoundingRectangle EMPTY;
    public static final Companion Companion;
    
    public final int getRight() {
        return this.left + this.width;
    }
    
    public final int getBottom() {
        return this.top + this.height;
    }
    
    public final boolean isEmpty() {
        return this == BoundingRectangle.EMPTY;
    }
    
    public final int getLeft() {
        return this.left;
    }
    
    public final int getTop() {
        return this.top;
    }
    
    public final int getWidth() {
        return this.width;
    }
    
    public final int getHeight() {
        return this.height;
    }
    
    public BoundingRectangle(final int left, final int top, final int width, final int height) {
        this.left = left;
        this.top = top;
        this.width = width;
        this.height = height;
    }
    
    static {
        Companion = new Companion(null);
        EMPTY = new BoundingRectangle(0, 0, 0, 0);
    }
    
    @NotNull
    public static final /* synthetic */ BoundingRectangle access$getEMPTY$cp() {
        return BoundingRectangle.EMPTY;
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ&\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/BoundingRectangle$Companion;", "", "()V", "EMPTY", "Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;", "getEMPTY", "()Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;", "fluid", "left", "", "top", "slots", "columns", "rows", "tesla-core-lib" })
    public static final class Companion
    {
        @NotNull
        public final BoundingRectangle getEMPTY() {
            return BoundingRectangle.access$getEMPTY$cp();
        }
        
        @NotNull
        public final BoundingRectangle slots(final int left, final int top, final int columns, final int rows) {
            return new BoundingRectangle(left, top, columns * 18, rows * 18);
        }
        
        @NotNull
        public final BoundingRectangle fluid(final int left, final int top) {
            return new BoundingRectangle(left, top, FluidTankPiece.Companion.getWIDTH(), FluidTankPiece.Companion.getHEIGHT());
        }
        
        private Companion() {
        }
    }
}

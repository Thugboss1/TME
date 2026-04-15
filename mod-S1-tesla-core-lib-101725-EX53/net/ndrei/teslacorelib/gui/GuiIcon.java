// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B/\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\nR\u0014\u0010\t\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\b\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006\"" }, d2 = { "Lnet/ndrei/teslacorelib/gui/GuiIcon;", "", "Lnet/ndrei/teslacorelib/gui/IGuiIcon;", "texture", "Lnet/ndrei/teslacorelib/gui/GuiTexture;", "left", "", "top", "width", "height", "(Ljava/lang/String;ILnet/ndrei/teslacorelib/gui/GuiTexture;IIII)V", "getHeight", "()I", "getLeft", "getTexture", "()Lnet/ndrei/teslacorelib/gui/GuiTexture;", "getTop", "getWidth", "PAUSE", "PLAY", "LOCK_CLOSE", "LOCK_OPEN", "LOCK_GRAY", "SMALL_BUTTON", "SMALL_BUTTON_HOVER", "ENERGY_EMPTY_TESLA", "ENERGY_EMPTY_RF", "ENERGY_EMPTY_MJ", "ENERGY_FULL_TESLA", "ENERGY_FULL_RF", "ENERGY_FULL_MJ", "ENERGY_WORK_TESLA", "ENERGY_WORK_RF", "ENERGY_WORK_MJ", "tesla-core-lib" })
public enum GuiIcon implements IGuiIcon
{
    PAUSE(GuiTexture.BASIC_MACHINES, 225, 215, 5, 6), 
    PLAY(GuiTexture.BASIC_MACHINES, 225, 200, 5, 8), 
    LOCK_CLOSE(GuiTexture.BASIC_MACHINES, 167, 212, 8, 10), 
    LOCK_OPEN(GuiTexture.BASIC_MACHINES, 203, 230, 8, 10), 
    LOCK_GRAY(GuiTexture.BASIC_MACHINES, 221, 230, 8, 10), 
    SMALL_BUTTON(GuiTexture.BASIC_MACHINES, 110, 210, 14, 14), 
    SMALL_BUTTON_HOVER(GuiTexture.BASIC_MACHINES, 128, 210, 14, 14), 
    ENERGY_EMPTY_TESLA(GuiTexture.BASIC_MACHINES, 21, 192, 12, 48), 
    ENERGY_EMPTY_RF(GuiTexture.BASIC_MACHINES, 199, 134, 12, 48), 
    ENERGY_EMPTY_MJ(GuiTexture.BASIC_MACHINES, 225, 134, 12, 48), 
    ENERGY_FULL_TESLA(GuiTexture.BASIC_MACHINES, 35, 192, 12, 48), 
    ENERGY_FULL_RF(GuiTexture.BASIC_MACHINES, 212, 134, 12, 48), 
    ENERGY_FULL_MJ(GuiTexture.BASIC_MACHINES, 238, 134, 12, 48), 
    ENERGY_WORK_TESLA(GuiTexture.BASIC_MACHINES, 2, 251, 34, 2), 
    ENERGY_WORK_RF(GuiTexture.BASIC_MACHINES, 199, 131, 34, 2), 
    ENERGY_WORK_MJ(GuiTexture.BASIC_MACHINES, 199, 183, 34, 2);
    
    @NotNull
    private final GuiTexture texture;
    private final int left;
    private final int top;
    private final int width;
    private final int height;
    
    @NotNull
    @Override
    public GuiTexture getTexture() {
        return this.texture;
    }
    
    @Override
    public int getLeft() {
        return this.left;
    }
    
    @Override
    public int getTop() {
        return this.top;
    }
    
    @Override
    public int getWidth() {
        return this.width;
    }
    
    @Override
    public int getHeight() {
        return this.height;
    }
    
    protected GuiIcon(final GuiTexture texture, final int left, final int top, final int width, final int height) {
        Intrinsics.checkParameterIsNotNull((Object)texture, "texture");
        super($enum_name_or_ordinal$0, $enum_name_or_ordinal$1);
        this.texture = texture;
        this.left = left;
        this.top = top;
        this.width = width;
        this.height = height;
    }
    
    @Override
    public void drawCentered(@NotNull final BasicTeslaGuiContainer<?> container, @NotNull final BasicContainerGuiPiece piece, final boolean offset) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        Intrinsics.checkParameterIsNotNull((Object)piece, "piece");
        DefaultImpls.drawCentered(this, container, piece, offset);
    }
    
    @Override
    public void drawCentered(@NotNull final BasicTeslaGuiContainer<?> container, @NotNull final BasicContainerGuiPiece piece, final int offsetX, final int offsetY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        Intrinsics.checkParameterIsNotNull((Object)piece, "piece");
        DefaultImpls.drawCentered(this, container, piece, offsetX, offsetY);
    }
    
    @Override
    public void drawCentered(@NotNull final BasicTeslaGuiContainer<?> container, final int left, final int top, final int width, final int height) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        DefaultImpls.drawCentered(this, container, left, top, width, height);
    }
    
    @NotNull
    @Override
    public BasicRenderedGuiPiece getStaticPiece(final int left, final int top) {
        return DefaultImpls.getStaticPiece(this, left, top);
    }
    
    @Override
    public boolean addStaticPiece(@NotNull final List<IGuiContainerPiece> list, final int left, final int top) {
        Intrinsics.checkParameterIsNotNull((Object)list, "list");
        return DefaultImpls.addStaticPiece(this, list, left, top);
    }
}

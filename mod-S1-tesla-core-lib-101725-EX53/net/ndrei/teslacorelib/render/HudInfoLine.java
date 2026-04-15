// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.awt.Color;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0001$B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007B\u001f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\tB+\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\u0016\u0010\"\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0006J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006%" }, d2 = { "Lnet/ndrei/teslacorelib/render/HudInfoLine;", "", "text", "", "(Ljava/lang/String;)V", "color", "Ljava/awt/Color;", "(Ljava/awt/Color;Ljava/lang/String;)V", "background", "(Ljava/awt/Color;Ljava/awt/Color;Ljava/lang/String;)V", "border", "(Ljava/awt/Color;Ljava/awt/Color;Ljava/awt/Color;Ljava/lang/String;)V", "alignment", "Lnet/ndrei/teslacorelib/render/HudInfoLine$TextAlignment;", "getAlignment", "()Lnet/ndrei/teslacorelib/render/HudInfoLine$TextAlignment;", "setAlignment", "(Lnet/ndrei/teslacorelib/render/HudInfoLine$TextAlignment;)V", "getBackground", "()Ljava/awt/Color;", "getBorder", "getColor", "percent", "", "getPercent", "()F", "setPercent", "(F)V", "percentColor", "getPercentColor", "setPercentColor", "(Ljava/awt/Color;)V", "getText", "()Ljava/lang/String;", "setProgress", "setTextAlignment", "TextAlignment", "tesla-core-lib" })
public final class HudInfoLine
{
    private float percent;
    @Nullable
    private Color percentColor;
    @NotNull
    private TextAlignment alignment;
    @Nullable
    private final Color color;
    @Nullable
    private final Color background;
    @Nullable
    private final Color border;
    @NotNull
    private final String text;
    
    public final float getPercent() {
        return this.percent;
    }
    
    public final void setPercent(final float <set-?>) {
        this.percent = <set-?>;
    }
    
    @Nullable
    public final Color getPercentColor() {
        return this.percentColor;
    }
    
    public final void setPercentColor(@Nullable final Color <set-?>) {
        this.percentColor = <set-?>;
    }
    
    @NotNull
    public final TextAlignment getAlignment() {
        return this.alignment;
    }
    
    public final void setAlignment(@NotNull final TextAlignment <set-?>) {
        Intrinsics.checkParameterIsNotNull((Object)<set-?>, "<set-?>");
        this.alignment = <set-?>;
    }
    
    @NotNull
    public final HudInfoLine setTextAlignment(@NotNull final TextAlignment alignment) {
        Intrinsics.checkParameterIsNotNull((Object)alignment, "alignment");
        this.alignment = alignment;
        return this;
    }
    
    @NotNull
    public final HudInfoLine setProgress(final float percent, @NotNull final Color percentColor) {
        Intrinsics.checkParameterIsNotNull((Object)percentColor, "percentColor");
        this.percent = percent;
        this.percentColor = percentColor;
        return this;
    }
    
    @Nullable
    public final Color getColor() {
        return this.color;
    }
    
    @Nullable
    public final Color getBackground() {
        return this.background;
    }
    
    @Nullable
    public final Color getBorder() {
        return this.border;
    }
    
    @NotNull
    public final String getText() {
        return this.text;
    }
    
    public HudInfoLine(@Nullable final Color color, @Nullable final Color background, @Nullable final Color border, @NotNull final String text) {
        Intrinsics.checkParameterIsNotNull((Object)text, "text");
        this.color = color;
        this.background = background;
        this.border = border;
        this.text = text;
        this.alignment = TextAlignment.LEFT;
    }
    
    public HudInfoLine(@NotNull final String text) {
        Intrinsics.checkParameterIsNotNull((Object)text, "text");
        this(null, null, null, text);
    }
    
    public HudInfoLine(@NotNull final Color color, @NotNull final String text) {
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        Intrinsics.checkParameterIsNotNull((Object)text, "text");
        this(color, null, null, text);
    }
    
    public HudInfoLine(@NotNull final Color color, @NotNull final Color background, @NotNull final String text) {
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        Intrinsics.checkParameterIsNotNull((Object)background, "background");
        Intrinsics.checkParameterIsNotNull((Object)text, "text");
        this(color, background, null, text);
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006" }, d2 = { "Lnet/ndrei/teslacorelib/render/HudInfoLine$TextAlignment;", "", "(Ljava/lang/String;I)V", "LEFT", "CENTER", "RIGHT", "tesla-core-lib" })
    public enum TextAlignment
    {
        LEFT, 
        CENTER, 
        RIGHT;
    }
}

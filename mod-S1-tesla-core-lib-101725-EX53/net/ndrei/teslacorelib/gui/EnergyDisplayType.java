// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import kotlin.jvm.internal.Intrinsics;
import java.util.Arrays;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.Unit;
import net.ndrei.teslacorelib.localization.LocalizedModText;
import net.ndrei.teslacorelib.localization.LocalizationKt;
import kotlin.jvm.functions.Function1;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.Nullable;
import net.minecraft.util.text.TextFormatting;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B?\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u000e\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\u001bJ\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u001bJ\u001a\u0010 \u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0005J\u0012\u0010 \u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0005R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011j\u0002\b\"j\u0002\b#¨\u0006$" }, d2 = { "Lnet/ndrei/teslacorelib/gui/EnergyDisplayType;", "", "energySystem", "", "lightColor", "Lnet/minecraft/util/text/TextFormatting;", "darkColor", "emptyIcon", "Lnet/ndrei/teslacorelib/gui/IGuiIcon;", "fullIcon", "workIcon", "tesla", "", "(Ljava/lang/String;ILjava/lang/String;Lnet/minecraft/util/text/TextFormatting;Lnet/minecraft/util/text/TextFormatting;Lnet/ndrei/teslacorelib/gui/IGuiIcon;Lnet/ndrei/teslacorelib/gui/IGuiIcon;Lnet/ndrei/teslacorelib/gui/IGuiIcon;F)V", "getDarkColor", "()Lnet/minecraft/util/text/TextFormatting;", "getEmptyIcon", "()Lnet/ndrei/teslacorelib/gui/IGuiIcon;", "getEnergySystem", "()Ljava/lang/String;", "getFullIcon", "getLightColor", "getTesla", "()F", "getWorkIcon", "formatPower", "power", "", "fromTesla", "makeDarkTextComponent", "Lnet/minecraft/util/text/ITextComponent;", "makeLightTextComponent", "makeTextComponent", "format", "TESLA", "RF", "tesla-core-lib" })
public enum EnergyDisplayType
{
    TESLA("Tesla", TextFormatting.AQUA, TextFormatting.DARK_AQUA, (IGuiIcon)GuiIcon.ENERGY_EMPTY_TESLA, (IGuiIcon)GuiIcon.ENERGY_FULL_TESLA, (IGuiIcon)GuiIcon.ENERGY_WORK_TESLA, 1.0f), 
    RF("Redstone Flux", TextFormatting.RED, TextFormatting.DARK_RED, (IGuiIcon)GuiIcon.ENERGY_EMPTY_RF, (IGuiIcon)GuiIcon.ENERGY_FULL_RF, (IGuiIcon)GuiIcon.ENERGY_WORK_RF, 1.0f);
    
    @NotNull
    private final String energySystem;
    @NotNull
    private final TextFormatting lightColor;
    @NotNull
    private final TextFormatting darkColor;
    @NotNull
    private final IGuiIcon emptyIcon;
    @NotNull
    private final IGuiIcon fullIcon;
    @NotNull
    private final IGuiIcon workIcon;
    private final float tesla;
    
    public final long fromTesla(final long tesla) {
        return (long)(tesla / this.tesla);
    }
    
    @NotNull
    public final ITextComponent makeTextComponent(@Nullable final TextFormatting format) {
        return LocalizationKt.localizeModString("teslacorelib", "energy", this.energySystem, (Function1<? super LocalizedModText, Unit>)new EnergyDisplayType$makeTextComponent.EnergyDisplayType$makeTextComponent$1(format));
    }
    
    @NotNull
    public final String formatPower(final long power) {
        final StringCompanionObject instance = StringCompanionObject.INSTANCE;
        final String s = "%,d";
        final Object[] array = { Math.round(power / (double)this.tesla) };
        final String s2 = s;
        final Object[] array2 = array;
        final String format = String.format(s2, Arrays.copyOf(array2, array2.length));
        Intrinsics.checkExpressionValueIsNotNull((Object)format, "java.lang.String.format(format, *args)");
        return format;
    }
    
    @NotNull
    public final ITextComponent makeTextComponent(final long power, @Nullable final TextFormatting format) {
        return LocalizationKt.localizeModString("teslacorelib", "energy", this.energySystem + "_format", (Function1<? super LocalizedModText, Unit>)new EnergyDisplayType$makeTextComponent.EnergyDisplayType$makeTextComponent$2(this, format, power));
    }
    
    @NotNull
    public final ITextComponent makeLightTextComponent(final long power) {
        return LocalizationKt.localizeModString("teslacorelib", "energy", this.energySystem + "_format", (Function1<? super LocalizedModText, Unit>)new EnergyDisplayType$makeLightTextComponent.EnergyDisplayType$makeLightTextComponent$1(this, power));
    }
    
    @NotNull
    public final ITextComponent makeDarkTextComponent(final long power) {
        return LocalizationKt.localizeModString("teslacorelib", "energy", this.energySystem + "_format", (Function1<? super LocalizedModText, Unit>)new EnergyDisplayType$makeDarkTextComponent.EnergyDisplayType$makeDarkTextComponent$1(this, power));
    }
    
    @NotNull
    public final String getEnergySystem() {
        return this.energySystem;
    }
    
    @NotNull
    public final TextFormatting getLightColor() {
        return this.lightColor;
    }
    
    @NotNull
    public final TextFormatting getDarkColor() {
        return this.darkColor;
    }
    
    @NotNull
    public final IGuiIcon getEmptyIcon() {
        return this.emptyIcon;
    }
    
    @NotNull
    public final IGuiIcon getFullIcon() {
        return this.fullIcon;
    }
    
    @NotNull
    public final IGuiIcon getWorkIcon() {
        return this.workIcon;
    }
    
    public final float getTesla() {
        return this.tesla;
    }
    
    protected EnergyDisplayType(@NotNull final String energySystem, @NotNull final TextFormatting lightColor, @NotNull final TextFormatting darkColor, @NotNull final IGuiIcon emptyIcon, final IGuiIcon fullIcon, final IGuiIcon workIcon, final float tesla) {
        Intrinsics.checkParameterIsNotNull((Object)energySystem, "energySystem");
        Intrinsics.checkParameterIsNotNull((Object)lightColor, "lightColor");
        Intrinsics.checkParameterIsNotNull((Object)darkColor, "darkColor");
        Intrinsics.checkParameterIsNotNull((Object)emptyIcon, "emptyIcon");
        Intrinsics.checkParameterIsNotNull((Object)fullIcon, "fullIcon");
        Intrinsics.checkParameterIsNotNull((Object)workIcon, "workIcon");
        super($enum_name_or_ordinal$0, $enum_name_or_ordinal$1);
        this.energySystem = energySystem;
        this.lightColor = lightColor;
        this.darkColor = darkColor;
        this.emptyIcon = emptyIcon;
        this.fullIcon = fullIcon;
        this.workIcon = workIcon;
        this.tesla = tesla;
    }
}

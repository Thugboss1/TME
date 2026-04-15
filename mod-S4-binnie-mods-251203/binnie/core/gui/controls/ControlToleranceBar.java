// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.controls;

import binnie.core.genetics.Tolerance;
import forestry.api.genetics.EnumTolerance;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.IBorder;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.geometry.Border;
import binnie.core.gui.renderer.RenderUtil;
import java.util.Iterator;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import forestry.api.core.EnumTemperature;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import java.util.EnumSet;
import binnie.core.gui.ITooltip;
import binnie.core.gui.controls.core.Control;

public abstract class ControlToleranceBar<T extends Enum<T>> extends Control implements ITooltip
{
    private final EnumSet<T> tolerated;
    private final EnumSet<T> fullSet;
    private final Class<T> enumClass;
    
    public ControlToleranceBar(final IWidget parent, final int x, final int y, final int width, final int height, final Class<T> clss) {
        super(parent, x, y, width, height);
        this.addAttribute(Attribute.MOUSE_OVER);
        this.enumClass = clss;
        this.tolerated = EnumSet.noneOf(this.enumClass);
        this.fullSet = EnumSet.allOf(this.enumClass);
        if (this.enumClass == EnumTemperature.class) {
            this.fullSet.remove(this.enumClass.cast(EnumTemperature.NONE));
        }
    }
    
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        final int types = this.fullSet.size();
        final int type = this.getRelativeMousePosition().xPos() / (this.getSize().xPos() / types);
        for (final T tol : this.fullSet) {
            if (tol.ordinal() - ((this.enumClass == EnumTemperature.class) ? 1 : 0) == type) {
                tooltip.add((this.tolerated.contains(tol) ? "" : TextFormatting.DARK_GRAY) + this.getName(tol));
            }
        }
    }
    
    protected abstract String getName(final T p0);
    
    protected abstract int getColour(final T p0);
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        RenderUtil.drawGradientRect(this.getArea(), -1431655766, -1431655766);
        final int w = this.getArea().width() / this.fullSet.size();
        int t = 0;
        for (final T value : this.fullSet) {
            final int col = (this.tolerated.contains(value) ? -16777216 : 855638016) + this.getColour(value);
            final Border inset = new Border(this.tolerated.contains(value) ? 1 : 3);
            RenderUtil.drawGradientRect(new Area(w * t, 0, w, this.getHeight()).inset(inset), col, col);
            ++t;
        }
    }
    
    public void setValues(final T value, final EnumTolerance enumTol) {
        this.tolerated.clear();
        final Tolerance tol = Tolerance.get(enumTol);
        for (final T full : this.fullSet) {
            if (full.ordinal() > value.ordinal() + tol.getBounds()[1]) {
                continue;
            }
            if (full.ordinal() < value.ordinal() + tol.getBounds()[0]) {
                continue;
            }
            this.tolerated.add(full);
        }
    }
}

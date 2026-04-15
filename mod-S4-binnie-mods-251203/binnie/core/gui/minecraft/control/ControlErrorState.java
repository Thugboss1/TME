// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.minecraft.control;

import binnie.core.gui.minecraft.MinecraftTooltip;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import java.util.Iterator;
import java.util.Collection;
import binnie.core.gui.minecraft.CustomSlot;
import java.util.List;
import binnie.core.gui.minecraft.Window;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.CraftGUI;
import binnie.core.gui.resource.textures.CraftGUITexture;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import javax.annotation.Nullable;
import binnie.core.machines.errors.ErrorState;
import binnie.core.gui.ITooltip;
import binnie.core.gui.controls.core.Control;

public class ControlErrorState extends Control implements ITooltip
{
    @Nullable
    private ErrorState errorState;
    private int type;
    
    public ControlErrorState(final IWidget parent, final int x, final int y) {
        super(parent, x, y, 16, 16);
        this.type = 0;
        this.addAttribute(Attribute.MOUSE_OVER);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        Object texture = CraftGUITexture.STATE_WARNING;
        if (this.errorState == null) {
            texture = CraftGUITexture.STATE_NONE;
        }
        else if (this.type == 0) {
            texture = CraftGUITexture.STATE_ERROR;
        }
        CraftGUI.RENDER.texture(texture, Point.ZERO);
        super.onRenderBackground(guiWidth, guiHeight);
    }
    
    @Nullable
    public ErrorState getError() {
        return Window.get(this).getContainer().getErrorState();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public final void onUpdateClient() {
        this.errorState = this.getError();
        this.type = Window.get(this).getContainer().getErrorType();
        ControlSlot.highlighting.get(EnumHighlighting.ERROR).clear();
        ControlSlot.highlighting.get(EnumHighlighting.WARNING).clear();
        ControlLiquidTank.tankError.clear();
        ControlEnergyBar.isError = false;
        if (!this.isMouseOver() || this.errorState == null) {
            return;
        }
        ControlEnergyBar.isError = this.errorState.isPowerError();
        if (this.errorState.isItemError()) {
            final Collection<CustomSlot> slots = this.errorState.getCustomSlots(Window.get(this).getContainer());
            for (final CustomSlot slot : slots) {
                if (this.type == 0) {
                    ControlSlot.highlighting.get(EnumHighlighting.ERROR).add(slot.field_75222_d);
                }
                else {
                    ControlSlot.highlighting.get(EnumHighlighting.WARNING).add(slot.field_75222_d);
                }
            }
        }
        if (this.errorState.isTankError()) {
            for (final int slot2 : this.errorState.getData()) {
                ControlLiquidTank.tankError.add(slot2);
            }
        }
    }
    
    @Override
    public void getTooltip(final Tooltip tooltipOrig, final ITooltipFlag tooltipFlag) {
        final MinecraftTooltip tooltip = (MinecraftTooltip)tooltipOrig;
        if (this.errorState != null) {
            if (this.type == 0) {
                tooltip.setType(MinecraftTooltip.Type.ERROR);
            }
            else {
                tooltip.setType(MinecraftTooltip.Type.WARNING);
            }
            tooltip.add(this.errorState.toString());
            String errorStateTooltip;
            if (this.errorState.isItemError()) {
                errorStateTooltip = this.errorState.getTooltip(Window.get(this).getContainer());
            }
            else {
                errorStateTooltip = this.errorState.getTooltip();
            }
            if (errorStateTooltip.length() > 0) {
                tooltip.add(errorStateTooltip);
            }
        }
    }
}

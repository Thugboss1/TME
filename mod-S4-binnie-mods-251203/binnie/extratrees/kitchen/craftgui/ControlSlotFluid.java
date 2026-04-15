// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.kitchen.craftgui;

import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.IArea;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.resource.textures.CraftGUITexture;
import binnie.core.gui.CraftGUI;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.events.EventWidget;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.gui.controls.ControlFluidDisplay;
import binnie.core.gui.ITooltip;
import binnie.core.gui.controls.core.Control;

public class ControlSlotFluid extends Control implements ITooltip
{
    protected final ControlFluidDisplay itemDisplay;
    @Nullable
    protected FluidStack fluidStack;
    
    public ControlSlotFluid(final IWidget parent, final int x, final int y, @Nullable final FluidStack fluid) {
        this(parent, x, y, 18, fluid);
    }
    
    public ControlSlotFluid(final IWidget parent, final int x, final int y, final int size, @Nullable final FluidStack fluid) {
        super(parent, x, y, size, size);
        this.addAttribute(Attribute.MOUSE_OVER);
        this.itemDisplay = new ControlFluidDisplay(this, 1, 1, size - 2);
        this.fluidStack = fluid;
        this.addSelfEventHandler(EventWidget.ChangeSize.class, event -> this.itemDisplay.setSize(this.getSize().sub(new Point(2, 2))));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        final int size = this.getSize().xPos();
        CraftGUI.RENDER.texture(CraftGUITexture.SLOT, this.getArea());
        if (this.getTopParent().getMousedOverWidget() == this) {
            RenderUtil.drawGradientRect(new Area(new Point(1, 1), this.getArea().size().sub(new Point(2, 2))), -2130706433, -2130706433);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onUpdateClient() {
        super.onUpdateClient();
        this.itemDisplay.setFluidStack(this.getFluidStack());
    }
    
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        final FluidStack item = this.getFluidStack();
        if (item == null) {
            return;
        }
        tooltip.add(item.getFluid().getLocalizedName(item));
    }
    
    @Nullable
    public FluidStack getFluidStack() {
        return this.fluidStack;
    }
    
    @Nullable
    @Override
    public Object getIngredient() {
        return this.getFluidStack();
    }
    
    @Override
    public boolean showBasicHelpTooltipsByDefault() {
        return this.getFluidStack() == null;
    }
}

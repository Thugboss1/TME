// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.minecraft.control;

import javax.annotation.Nullable;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import binnie.core.gui.minecraft.Window;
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
import binnie.core.gui.ITooltip;
import binnie.core.gui.controls.core.Control;

public abstract class ControlSlotBase extends Control implements ITooltip
{
    private final ControlItemDisplay itemDisplay;
    
    public ControlSlotBase(final IWidget parent, final int x, final int y) {
        this(parent, x, y, 18);
    }
    
    public ControlSlotBase(final IWidget parent, final int x, final int y, final int size) {
        super(parent, x, y, size, size);
        this.addAttribute(Attribute.MOUSE_OVER);
        this.itemDisplay = new ControlItemDisplay(this, 1, 1, size - 2);
        this.addSelfEventHandler(EventWidget.ChangeSize.class, event -> this.itemDisplay.setSize(this.getSize().sub(new Point(2, 2))));
    }
    
    protected void setRotating() {
        this.itemDisplay.setRotating();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        CraftGUI.RENDER.texture(CraftGUITexture.SLOT, this.getArea());
        if (this.getTopParent().getMousedOverWidget() == this) {
            final Area area = new Area(new Point(1, 1), this.getArea().size().sub(new Point(2, 2)));
            RenderUtil.drawGradientRect(area, -2130706433, -2130706433);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onUpdateClient() {
        super.onUpdateClient();
        this.itemDisplay.setItemStack(this.getItemStack());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        final ItemStack stack = this.getItemStack();
        if (stack.func_190926_b()) {
            return;
        }
        final List<String> list = stack.func_82840_a(((Window)this.getTopParent()).getPlayer(), tooltipFlag);
        for (int i = 0; i < list.size(); ++i) {
            if (i == 0) {
                list.set(i, stack.func_77973_b().getForgeRarity(stack).getColor() + list.get(i));
            }
            else {
                list.set(i, TextFormatting.GRAY + list.get(i));
            }
        }
        tooltip.add(list);
    }
    
    public abstract ItemStack getItemStack();
    
    @Nullable
    @Override
    public Object getIngredient() {
        return this.getItemStack();
    }
    
    @Override
    public boolean showBasicHelpTooltipsByDefault() {
        return this.getItemStack().func_190926_b();
    }
}

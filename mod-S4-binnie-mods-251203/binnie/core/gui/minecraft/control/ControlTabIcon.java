// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.minecraft.control;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.controls.tab.ControlTabBar;
import binnie.core.genetics.IItemStackRepresentitive;
import net.minecraft.item.ItemStack;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.controls.tab.ControlTab;

public class ControlTabIcon<T> extends ControlTab<T>
{
    private final ControlItemDisplay item;
    
    public ControlTabIcon(final int x, final int y, final int w, final int h, final T value) {
        super(x, y, w, h, value);
        (this.item = new ControlItemDisplay(this, -8 + w / 2, -8 + h / 2)).setHasTooltip(false);
    }
    
    public ItemStack getItemStack() {
        if (this.value instanceof IItemStackRepresentitive) {
            return ((IItemStackRepresentitive)this.value).getItemStackRepresentitive();
        }
        return ItemStack.field_190927_a;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onUpdateClient() {
        super.onUpdateClient();
        this.item.setItemStack(this.getItemStack());
        final ControlTabBar parent = (ControlTabBar)this.getParent();
        final int x = parent.getDirection().x();
        final boolean selected = this.isCurrentSelection() || this.isMouseOver();
        final int xOffset = selected ? 0 : (-4 * x);
        final Point offset = new Point(xOffset, 0);
        this.item.setOffset(offset);
    }
    
    public boolean hasOutline() {
        return false;
    }
    
    public int getOutlineColour() {
        return 16777215;
    }
}

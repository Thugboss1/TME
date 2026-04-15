// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

import java.io.IOException;
import java.util.Collection;
import net.minecraft.client.gui.GuiScreen;
import codechicken.lib.gui.GuiDraw;
import codechicken.nei.LayoutManager;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.math.MathHelper;
import java.awt.Rectangle;
import java.util.Iterator;
import java.util.ArrayList;
import codechicken.nei.ItemSorter;
import java.util.List;

public class GuiItemSorter extends GuiOptionPane
{
    public Option opt;
    public List<SortItem> slots;
    public List<ItemSorter.SortEntry> list;
    boolean dragging;
    public SortItem dragged;
    public int mouseclickedy;
    public double dragstarty;
    
    public GuiItemSorter(final Option opt) {
        this.slots = new ArrayList<SortItem>();
        this.opt = opt;
        this.list = ItemSorter.fromSaveString(opt.renderTag().getValue());
        for (final ItemSorter.SortEntry e : this.list) {
            this.slots.add(new SortItem(e));
        }
    }
    
    public int slotY(final int slot) {
        return 2 + slot * 24;
    }
    
    @Override
    public int contentHeight() {
        return this.slots.size() * 24;
    }
    
    @Override
    public void drawContent(final int mx, final int my, final float frame) {
        final Rectangle w = this.drawBounds();
        for (final SortItem item : this.slots) {
            if (item != this.dragged) {
                this.drawItem(w, item, mx, my, frame);
            }
        }
        if (this.dragged != null) {
            this.drawItem(w, this.dragged, mx, my, frame);
        }
    }
    
    public void drawItem(final Rectangle w, final SortItem item, final int mx, final int my, final float frame) {
        final double y = MathHelper.interpolate(item.ya, item.y, (double)frame);
        GlStateManager.func_179137_b(0.0, y, 0.0);
        final Rectangle b = new Rectangle(w.x, w.y, w.width, 20);
        final boolean mouseOver = this.itemAt(w.x + mx, w.y + my) == item;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        LayoutManager.drawButtonBackground(b.x, b.y, b.width, b.height, true, mouseOver ? 2 : 1);
        GuiDraw.drawStringC(item.e.getLocalisedName(), b.x, b.y, b.width, b.height, mouseOver ? -96 : -2039584);
        GlStateManager.func_179137_b(0.0, -y, 0.0);
    }
    
    @Override
    public String getTitle() {
        return this.opt.translateN(this.opt.name, new Object[0]);
    }
    
    @Override
    public GuiScreen getParentScreen() {
        return (GuiScreen)this.opt.slot.getGui();
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        final int my = GuiDraw.getMousePosition().y;
        for (final SortItem item : this.slots) {
            item.update(my);
        }
        if (this.dragging) {
            final int nslot = (int)MathHelper.clip((this.dragged.y + 10.0) / 24.0, 0.0, (double)(this.slots.size() - 1));
            if (nslot != this.list.indexOf(this.dragged.e)) {
                this.list.remove(this.dragged.e);
                this.list.add(nslot, this.dragged.e);
                this.opt.getTag().setValue(ItemSorter.getSaveString(this.list));
                if (this.opt.activeTag() == this.opt.getTag()) {
                    ItemSorter.list = new ArrayList<ItemSorter.SortEntry>(this.list);
                }
            }
        }
    }
    
    public SortItem itemAt(final int mx, final int my) {
        if (!this.pane.windowBounds().contains(mx, my)) {
            return null;
        }
        if (this.dragged != null && this.dragged.contains(my)) {
            return this.dragged;
        }
        for (final SortItem item : this.slots) {
            if (item.contains(my)) {
                return item;
            }
        }
        return null;
    }
    
    protected void func_73864_a(final int x, final int y, final int button) throws IOException {
        super.func_73864_a(x, y, button);
        if (!this.dragging && button == 0) {
            final SortItem item = this.itemAt(x, y);
            if (item != null) {
                this.dragging = true;
                this.dragged = item;
                this.mouseclickedy = y;
                this.dragstarty = item.y;
            }
        }
    }
    
    protected void func_146286_b(final int x, final int y, final int button) {
        if (button == 0) {
            this.dragging = false;
        }
    }
    
    @Override
    public List<String> handleTooltip(final int mx, final int my, final List<String> tooltip) {
        if (!this.dragging) {
            final SortItem item = this.itemAt(mx, my);
            if (item != null && item.e.getTooltip() != null) {
                tooltip.add(item.e.getTooltip());
            }
        }
        return tooltip;
    }
    
    public class SortItem
    {
        public double ya;
        public double y;
        public ItemSorter.SortEntry e;
        
        public SortItem(final ItemSorter.SortEntry e) {
            this.e = e;
            this.y = this.slotY();
        }
        
        public int slotY() {
            return GuiItemSorter.this.slotY(GuiItemSorter.this.list.indexOf(this.e));
        }
        
        public void update(final int my) {
            this.ya = this.y;
            if (GuiItemSorter.this.dragging && this == GuiItemSorter.this.dragged) {
                this.y = GuiItemSorter.this.dragstarty + my - GuiItemSorter.this.mouseclickedy;
            }
            else {
                this.y = MathHelper.approachExp(this.y, (double)this.slotY(), 0.4, 20.0);
            }
        }
        
        public boolean contains(int my) {
            my -= GuiItemSorter.this.drawBounds().y;
            return my >= this.y && my < this.y + 20.0;
        }
    }
}

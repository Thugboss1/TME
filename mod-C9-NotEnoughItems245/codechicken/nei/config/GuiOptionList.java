// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

import java.awt.Dimension;
import codechicken.nei.LayoutManager;
import codechicken.lib.vec.Rectangle4i;
import net.minecraft.client.renderer.GlStateManager;
import java.awt.Rectangle;
import java.util.Iterator;
import java.util.ArrayList;
import codechicken.lib.gui.GuiScrollSlot;
import java.io.IOException;
import java.awt.Point;
import java.util.List;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import java.util.Arrays;
import codechicken.lib.gui.GuiDraw;
import java.util.LinkedList;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.translation.I18n;
import codechicken.lib.gui.GuiWidget;
import codechicken.lib.gui.GuiCCButton;
import net.minecraft.client.gui.GuiScreen;
import codechicken.lib.gui.GuiScreenWidget;

public class GuiOptionList extends GuiScreenWidget
{
    protected final GuiScreen parent;
    protected final OptionList optionList;
    protected boolean world;
    protected OptionScrollSlot slot;
    protected GuiCCButton backButton;
    protected GuiCCButton worldButton;
    
    public GuiOptionList(final GuiScreen parent, final OptionList optionList, final boolean world) {
        this.parent = parent;
        this.optionList = optionList;
        this.world = world;
    }
    
    public void func_73866_w_() {
        this.xSize = this.field_146294_l;
        this.ySize = this.field_146295_m;
        super.func_73866_w_();
    }
    
    public void resize() {
        this.slot.resize();
        this.backButton.width = Math.min(200, this.field_146294_l - 40);
        this.backButton.x = (this.field_146294_l - this.backButton.width) / 2;
        this.backButton.y = this.field_146295_m - 25;
        this.worldButton.width = 60;
        this.worldButton.x = this.field_146294_l - this.worldButton.width - 15;
    }
    
    public void addWidgets() {
        this.add((GuiWidget)(this.slot = new OptionScrollSlot()));
        this.add((GuiWidget)(this.backButton = new GuiCCButton(0, 0, 0, 20, I18n.func_74838_a("nei.options.back")).setActionCommand("back")));
        this.add((GuiWidget)(this.worldButton = new GuiCCButton(0, 2, 0, 16, this.worldButtonName()).setActionCommand("world")));
    }
    
    private String worldButtonName() {
        return I18n.func_74838_a("nei.options." + (this.world ? "world" : "global"));
    }
    
    public void actionPerformed(final String ident, final Object... params) {
        if (ident.equals("back")) {
            if (this.parent instanceof GuiOptionList) {
                ((GuiOptionList)this.parent).world = this.world;
            }
            Minecraft.func_71410_x().func_147108_a(this.parent);
        }
        else if (ident.equals("world")) {
            this.world = !this.world;
            this.worldButton.text = this.worldButtonName();
        }
    }
    
    public void drawBackground() {
        this.func_146276_q_();
    }
    
    public void drawForeground() {
        this.func_73732_a(this.field_146289_q, I18n.func_74838_a(this.optionList.fullName()), this.field_146294_l / 2, 6, -1);
        this.drawTooltip();
    }
    
    private void drawTooltip() {
        List<String> tooltip = new LinkedList<String>();
        final Point mouse = GuiDraw.getMousePosition();
        if (this.worldButton.pointInside(mouse.x, mouse.y)) {
            tooltip.addAll(Arrays.asList(I18n.func_74838_a("nei.options.global.tip." + (this.world ? "1" : "0")).split(":")));
        }
        tooltip = this.slot.handleTooltip(mouse.x, mouse.y, tooltip);
        GuiDraw.drawMultiLineTip(ItemStack.field_190927_a, mouse.x + 12, mouse.y - 12, (List)tooltip);
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    public void func_73869_a(final char c, final int keycode) throws IOException {
        if (keycode == 1) {
            GuiScreen p;
            for (p = this.parent; p instanceof GuiOptionList; p = ((GuiOptionList)p).parent) {}
            Minecraft.func_71410_x().func_147108_a(p);
        }
        else {
            super.func_73869_a(c, keycode);
        }
    }
    
    public boolean worldConfig() {
        return this.world;
    }
    
    public class OptionScrollSlot extends GuiScrollSlot
    {
        public ArrayList<Option> options;
        
        public OptionScrollSlot() {
            super(0, 0, 0, 0);
            this.options = new ArrayList<Option>();
            this.setMargins(0, 4, 20, 4);
        }
        
        public void onAdded(final GuiScreen s) {
            super.onAdded(s);
            for (final Option o : GuiOptionList.this.optionList.optionList) {
                this.options.add(o);
            }
            for (final Option o : this.options) {
                o.onAdded(this);
            }
        }
        
        public int getSlotHeight(final int slot) {
            return this.options.get(slot).getHeight() + 4;
        }
        
        public int slotWidth() {
            return this.windowBounds().width - 24;
        }
        
        private Rectangle slotBounds(final int slot) {
            return new Rectangle(24, 2, this.slotWidth(), this.getSlotHeight(slot) - 4);
        }
        
        protected int getNumSlots() {
            return this.options.size();
        }
        
        protected void drawSlot(final int slot, final int x, final int y, final int mx, final int my, final float frame) {
            final Option o = this.options.get(slot);
            GlStateManager.func_179109_b((float)x, (float)y, 0.0f);
            if (o.showWorldSelector() && GuiOptionList.this.world) {
                this.drawWorldSelector(o, mx, my);
            }
            GlStateManager.func_179109_b(24.0f, 2.0f, 0.0f);
            o.draw(mx - 24, my - 2, frame);
            GlStateManager.func_179109_b((float)(-x - 24), (float)(-y - 2), 0.0f);
        }
        
        public Rectangle4i worldButtonSize() {
            return new Rectangle4i(0, 2, 20, 20);
        }
        
        private void drawWorldSelector(final Option o, final int mousex, final int mousey) {
            final Rectangle4i b = this.worldButtonSize();
            final boolean set = o.hasWorldOverride();
            final boolean mouseover = b.contains(mousex, mousey);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            LayoutManager.drawButtonBackground(b.x, b.y, b.w, b.h, true, set ? (mouseover ? 2 : 1) : 0);
            GuiDraw.drawStringC("W", b.x, b.y, b.w, b.h, -1);
        }
        
        public void drawBackground(final float frame) {
            final Rectangle sbar = this.scrollbarBounds();
            func_73734_a(sbar.x, this.y, sbar.x + sbar.width, this.y + this.height, -16777216);
        }
        
        public void drawOverlay(final float frame) {
            OptionScrollPane.drawOverlay(this.y, this.height, this.parentScreen.field_146294_l, this.field_73735_i);
        }
        
        public int scrollbarGuideAlignment() {
            return 0;
        }
        
        public Dimension scrollbarDim() {
            final Dimension dim = super.scrollbarDim();
            dim.width = 6;
            return dim;
        }
        
        public void update() {
            super.update();
            for (final Option o : this.options) {
                o.update();
            }
        }
        
        protected void slotClicked(final int slot, final int button, final int mx, final int my, final int count) {
            final Option o = this.options.get(slot);
            if (GuiOptionList.this.world && o.showWorldSelector() && this.worldButtonSize().contains(mx, my)) {
                if (button == 1 && o.hasWorldOverride()) {
                    o.useGlobals();
                    Option.playClickSound();
                }
                else if (button == 0 && !o.hasWorldOverride()) {
                    o.copyGlobals();
                    Option.playClickSound();
                }
            }
            else if (this.slotBounds(slot).contains(mx, my)) {
                this.options.get(slot).mouseClicked(mx - 24, my - 2, button);
            }
        }
        
        public void mouseClicked(final int mx, final int my, final int button) {
            for (final Option o : this.options) {
                o.onMouseClicked(mx, my, button);
            }
            super.mouseClicked(mx, my, button);
        }
        
        public void keyTyped(final char c, final int keycode) {
            super.keyTyped(c, keycode);
            for (final Option o : this.options) {
                o.keyTyped(c, keycode);
            }
        }
        
        public void resize() {
            final int width = Math.min(this.parentScreen.field_146294_l - 80, 320);
            this.setSize((this.parentScreen.field_146294_l - width) / 2, 20, width, this.parentScreen.field_146295_m - 50);
        }
        
        public void mouseScrolled(final int x, final int y, final int scroll) {
            this.scroll(-scroll);
        }
        
        public GuiOptionList getGui() {
            return (GuiOptionList)this.parentScreen;
        }
        
        public List<String> handleTooltip(final int mx, final int my, List<String> tooltip) {
            final int sy = my - this.y + this.scrolledPixels();
            final int slot = this.getSlot(sy);
            if (slot >= 0) {
                tooltip = this.handleTooltip(slot, mx - this.x, sy - this.getSlotY(slot), tooltip);
            }
            return tooltip;
        }
        
        private List<String> handleTooltip(final int slot, final int mx, final int my, final List<String> tooltip) {
            final Option o = this.options.get(slot);
            if (GuiOptionList.this.world && o.showWorldSelector() && this.worldButtonSize().contains(mx, my)) {
                tooltip.add(I18n.func_74838_a("nei.options.wbutton.tip." + (o.hasWorldOverride() ? "1" : "0")));
            }
            if (this.slotBounds(slot).contains(mx, my)) {
                return o.handleTooltip(mx - 24, my - 2, tooltip);
            }
            return tooltip;
        }
    }
}

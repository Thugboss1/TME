// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.gui.WrappedIngredient;
import com.feed_the_beast.ftblib.integration.FTBLibJEIIntegration;
import net.minecraftforge.fml.common.Loader;
import com.feed_the_beast.ftblib.lib.icon.ItemIcon;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftbquests.gui.FTBQuestsTheme;
import com.feed_the_beast.ftbquests.net.MessageSubmitTask;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.WidgetType;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import com.feed_the_beast.ftblib.lib.gui.WidgetLayout;
import com.feed_the_beast.ftblib.lib.gui.misc.CompactGridLayout;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftblib.lib.gui.Button;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.feed_the_beast.ftbquests.quest.task.ItemTask;
import com.feed_the_beast.ftblib.lib.gui.GuiBase;

public class GuiValidItems extends GuiBase
{
    public final ItemTask task;
    public final List<ItemStack> validItems;
    public String title;
    public final boolean canClick;
    public final Panel itemPanel;
    public final Button backButton;
    public final Button submitButton;
    
    public GuiValidItems(final ItemTask t, final List<ItemStack> v, final boolean c) {
        this.title = "";
        this.task = t;
        this.validItems = v;
        this.canClick = c;
        (this.itemPanel = new Panel(this) {
            public void addWidgets() {
                for (final ItemStack validItem : GuiValidItems.this.validItems) {
                    this.add((Widget)new ButtonValidItem(this, validItem));
                }
            }
            
            public void alignWidgets() {
                this.align((WidgetLayout)new CompactGridLayout(36));
                this.setHeight(Math.min(160, this.getContentHeight()));
                this.parent.setHeight(this.height + 53);
                final int off = (this.width - this.getContentWidth()) / 2;
                for (final Widget widget : this.widgets) {
                    widget.setX(widget.posX + off);
                }
                GuiValidItems.this.itemPanel.setX((this.parent.width - this.width) / 2);
                GuiValidItems.this.backButton.setPosAndSize(GuiValidItems.this.itemPanel.posX - 1, this.height + 28, 70, 20);
                GuiValidItems.this.submitButton.setPosAndSize(GuiValidItems.this.itemPanel.posX + 75, this.height + 28, 70, 20);
            }
            
            public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
                theme.drawButton(x - 1, y - 1, w + 2, h + 2, WidgetType.NORMAL);
            }
        }).setPosAndSize(0, 22, 144, 0);
        this.backButton = (Button)new SimpleTextButton(this, I18n.func_135052_a("gui.back", new Object[0]), Icon.EMPTY) {
            public void onClicked(final MouseButton button) {
                GuiHelper.playClickSound();
                GuiValidItems.this.onBack();
            }
            
            public boolean renderTitleInCenter() {
                return true;
            }
        };
        this.submitButton = (Button)new SimpleTextButton(this, "Submit", Icon.EMPTY) {
            public void onClicked(final MouseButton button) {
                GuiHelper.playClickSound();
                new MessageSubmitTask(GuiValidItems.this.task.id).sendToServer();
                GuiValidItems.this.onBack();
            }
            
            public void addMouseOverText(final List<String> list) {
                if (GuiValidItems.this.canClick && !GuiValidItems.this.task.consumesResources()) {
                    list.add(I18n.func_135052_a("ftbquests.task.auto_detected", new Object[0]));
                }
            }
            
            public WidgetType getWidgetType() {
                return (GuiValidItems.this.canClick && GuiValidItems.this.task.consumesResources()) ? super.getWidgetType() : WidgetType.DISABLED;
            }
            
            public boolean renderTitleInCenter() {
                return true;
            }
        };
    }
    
    public void addWidgets() {
        this.title = I18n.func_135052_a("ftbquests.task.ftbquests.item.valid_for", new Object[] { this.task.getTitle() });
        this.setWidth(Math.max(156, this.getTheme().getStringWidth(this.title) + 12));
        this.add((Widget)this.itemPanel);
        this.add((Widget)this.backButton);
        this.add((Widget)this.submitButton);
    }
    
    public Theme getTheme() {
        return FTBQuestsTheme.INSTANCE;
    }
    
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
        super.drawBackground(theme, x, y, w, h);
        theme.drawString(this.title, x + w / 2, y + 6, Color4I.WHITE, 4);
    }
    
    public boolean onClosedByKey(final int key) {
        if (super.onClosedByKey(key)) {
            this.onBack();
        }
        return false;
    }
    
    public class ButtonValidItem extends Button
    {
        public final ItemStack stack;
        
        public ButtonValidItem(final Panel panel, final ItemStack is) {
            super(panel, "", ItemIcon.getItemIcon(is));
            this.stack = is;
        }
        
        public void onClicked(final MouseButton button) {
            if (Loader.isModLoaded("jei")) {
                this.showJEIRecipe();
            }
        }
        
        private void showJEIRecipe() {
            FTBLibJEIIntegration.showRecipe((Object)this.stack);
        }
        
        @Nullable
        public Object getIngredientUnderMouse() {
            return new WrappedIngredient((Object)this.stack).tooltip();
        }
        
        public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
            if (this.isMouseOver()) {
                Color4I.WHITE.withAlpha(33).draw(x, y, w, h);
            }
            GuiHelper.drawItem(this.stack, x + 2.0, y + 2.0, 2.0, 2.0, true);
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui;

import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.quest.QuestShape;
import java.util.List;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftbquests.net.MessageGetEmergencyItems;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import com.feed_the_beast.ftblib.lib.gui.WidgetLayout;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import net.minecraft.item.ItemStack;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;
import com.feed_the_beast.ftblib.lib.gui.GuiBase;

public class GuiEmergencyItems extends GuiBase
{
    private final long endTime;
    private boolean done;
    private final SimpleTextButton cancelButton;
    private final Panel itemPanel;
    
    public GuiEmergencyItems() {
        this.endTime = System.currentTimeMillis() + ClientQuestFile.INSTANCE.emergencyItemsCooldown.millis();
        this.done = false;
        this.cancelButton = new SimpleTextButton((Panel)this, I18n.func_135052_a("gui.cancel", new Object[0]), (Icon)Icon.EMPTY) {
            public void onClicked(final MouseButton button) {
                GuiHelper.playClickSound();
                this.getGui().closeGui();
            }
        };
        this.itemPanel = new Panel((Panel)this) {
            public void addWidgets() {
                for (final ItemStack stack : ClientQuestFile.INSTANCE.emergencyItems) {
                    this.add((Widget)new EmergencyItem(this, stack));
                }
            }
            
            public void alignWidgets() {
                this.setWidth(this.align((WidgetLayout)new WidgetLayout.Horizontal(3, 7, 3)));
                this.setHeight(22);
                this.setPos((GuiEmergencyItems.this.width - GuiEmergencyItems.this.itemPanel.width) / 2, GuiEmergencyItems.this.height * 2 / 3 - 10);
            }
        };
    }
    
    public void addWidgets() {
        this.add((Widget)this.itemPanel);
        this.add((Widget)this.cancelButton);
        this.cancelButton.setPos((this.width - this.cancelButton.width) / 2, this.height * 2 / 3 + 16);
    }
    
    public boolean onInit() {
        return this.setFullscreen();
    }
    
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
        long left = this.endTime - System.currentTimeMillis();
        if (left <= 0L) {
            if (!this.done) {
                this.done = true;
                this.cancelButton.setTitle(I18n.func_135052_a("gui.close", new Object[0]));
                new MessageGetEmergencyItems().sendToServer();
            }
            left = 0L;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(int)(w / 2.0f), (float)(int)(h / 5.0f), 0.0f);
        GlStateManager.func_179152_a(2.0f, 2.0f, 1.0f);
        String s = I18n.func_135052_a("ftbquests.file.emergency_items", new Object[0]);
        theme.drawString(s, -theme.getStringWidth(s) / 2, 0, Color4I.WHITE, 0);
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(int)(w / 2.0f), (float)(int)(h / 2.5f), 0.0f);
        GlStateManager.func_179152_a(4.0f, 4.0f, 1.0f);
        s = ((left <= 0L) ? "00:00" : StringUtils.getTimeString(left / 1000L * 1000L + 1000L));
        final int x2 = -theme.getStringWidth(s) / 2;
        theme.drawString(s, x2 - 1, 0, Color4I.BLACK, 0);
        theme.drawString(s, x2 + 1, 0, Color4I.BLACK, 0);
        theme.drawString(s, x2, 1, Color4I.BLACK, 0);
        theme.drawString(s, x2, -1, Color4I.BLACK, 0);
        theme.drawString(s, x2, 0, Color4I.WHITE, 0);
        GlStateManager.func_179121_F();
    }
    
    public Theme getTheme() {
        return FTBQuestsTheme.INSTANCE;
    }
    
    private static class EmergencyItem extends Widget
    {
        private final ItemStack stack;
        
        public EmergencyItem(final Panel p, final ItemStack is) {
            super(p);
            this.setY(3);
            this.stack = is;
            this.setSize(16, 16);
        }
        
        public void addMouseOverText(final List<String> list) {
            GuiHelper.addStackTooltip(this.stack, (List)list);
        }
        
        public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
            QuestShape.get("rsquare").outline.draw(x - 3, y - 3, w + 6, h + 6);
            GuiHelper.drawItem(this.stack, (double)x, (double)y, true);
        }
        
        @Nullable
        public Object getIngredientUnderMouse() {
            return this.stack;
        }
    }
}

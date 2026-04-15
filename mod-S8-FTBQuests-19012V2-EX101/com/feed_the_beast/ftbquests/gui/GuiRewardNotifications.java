// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui;

import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.gui.WrappedIngredient;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import com.feed_the_beast.ftbquests.quest.QuestShape;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import net.minecraft.util.math.MathHelper;
import com.feed_the_beast.ftblib.lib.gui.WidgetLayout;
import java.util.Iterator;
import java.util.List;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import java.util.Collection;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import com.feed_the_beast.ftblib.lib.gui.GuiBase;

public class GuiRewardNotifications extends GuiBase implements IRewardListenerGui
{
    public final Object2IntOpenHashMap<RewardKey> rewards;
    private final SimpleTextButton closeButton;
    private final Panel itemPanel;
    
    public GuiRewardNotifications() {
        this.rewards = (Object2IntOpenHashMap<RewardKey>)new Object2IntOpenHashMap();
        this.closeButton = new SimpleTextButton(this, I18n.func_135052_a("gui.close", new Object[0]), Icon.EMPTY) {
            public void onClicked(final MouseButton button) {
                GuiHelper.playClickSound();
                this.getGui().closeGui();
            }
        };
        (this.itemPanel = new Panel(this) {
            public void addWidgets() {
                final List<RewardKey> keys = new ArrayList<RewardKey>((Collection<? extends RewardKey>)GuiRewardNotifications.this.rewards.keySet());
                keys.sort((o1, o2) -> Integer.compare(GuiRewardNotifications.this.rewards.getInt((Object)o2), GuiRewardNotifications.this.rewards.getInt((Object)o1)));
                for (final RewardKey key : keys) {
                    this.add((Widget)new RewardNotification(this, key));
                }
            }
            
            public void alignWidgets() {
                if (this.widgets.size() < 9) {
                    this.setWidth(this.align((WidgetLayout)new WidgetLayout.Horizontal(0, 1, 0)));
                    this.setHeight(22);
                }
                else {
                    this.setWidth(207);
                    this.setHeight(23 * MathHelper.func_76123_f(this.widgets.size() / 9.0f));
                    for (int i = 0; i < this.widgets.size(); ++i) {
                        this.widgets.get(i).setPos(i % 9 * 23, i / 9 * 23);
                    }
                }
                this.setPos((GuiRewardNotifications.this.width - GuiRewardNotifications.this.itemPanel.width) / 2, (GuiRewardNotifications.this.height - GuiRewardNotifications.this.itemPanel.height) / 2);
            }
        }).setOnlyRenderWidgetsInside(false);
        this.itemPanel.setUnicode(true);
    }
    
    public void addWidgets() {
        this.add((Widget)this.itemPanel);
        this.add((Widget)this.closeButton);
        this.closeButton.setPos((this.width - this.closeButton.width) / 2, this.height * 2 / 3 + 16);
    }
    
    public boolean onInit() {
        return this.setFullscreen();
    }
    
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(int)(w / 2.0f), (float)(int)(h / 5.0f), 0.0f);
        GlStateManager.func_179152_a(2.0f, 2.0f, 1.0f);
        final String s = I18n.func_135052_a("ftbquests.rewards", new Object[0]);
        theme.drawString(s, -theme.getStringWidth(s) / 2, 0, Color4I.WHITE, 0);
        GlStateManager.func_179121_F();
    }
    
    public Theme getTheme() {
        return FTBQuestsTheme.INSTANCE;
    }
    
    public void rewardReceived(final RewardKey key, final int count) {
        this.rewards.put((Object)key, this.rewards.getInt((Object)key) + count);
        this.itemPanel.refreshWidgets();
    }
    
    private class RewardNotification extends Widget
    {
        private final RewardKey key;
        
        public RewardNotification(final Panel p, final RewardKey e) {
            super(p);
            this.setSize(22, 22);
            this.key = e;
        }
        
        public void addMouseOverText(final List<String> list) {
            if (!this.key.title.isEmpty()) {
                list.add(this.key.title);
            }
        }
        
        public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
            QuestShape.get("rsquare").outline.draw(x, y, w, h);
            this.key.icon.draw(x + 3, y + 3, 16, 16);
            final int count = GuiRewardNotifications.this.rewards.getInt((Object)this.key);
            if (count > 1) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(0.0f, 0.0f, 600.0f);
                final String s = StringUtils.formatDouble((double)count, true);
                theme.drawString(TextFormatting.YELLOW + s, x + 22 - theme.getStringWidth(s), y + 12, 2);
                GlStateManager.func_179121_F();
            }
        }
        
        @Nullable
        public Object getIngredientUnderMouse() {
            return new WrappedIngredient(this.key.icon.getIngredient()).tooltip();
        }
    }
}

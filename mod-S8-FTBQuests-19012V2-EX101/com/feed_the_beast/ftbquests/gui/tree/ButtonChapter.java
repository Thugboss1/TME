// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import java.util.List;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftbquests.quest.Chapter;

public class ButtonChapter extends ButtonTab
{
    public Chapter chapter;
    
    public ButtonChapter(final Panel panel, final Chapter c) {
        super(panel, c.getTitle(), c.getIcon());
        this.chapter = c;
    }
    
    public void onClicked(final MouseButton button) {
    }
    
    public void addMouseOverText(final List<String> list) {
    }
    
    public boolean checkMouseOver(final int mouseX, final int mouseY) {
        return !this.treeGui.viewQuestPanel.isMouseOver() && super.checkMouseOver(mouseX, mouseY);
    }
    
    @Override
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        if (this.chapter == this.treeGui.selectedChapter || (this.treeGui.selectedChapter != null && this.chapter == this.treeGui.selectedChapter.group)) {
            final Color4I backgroundColor = ThemeProperties.WIDGET_BACKGROUND.get(this.treeGui.selectedChapter);
            backgroundColor.draw(x + 1, y, w - 2, h);
        }
        if (this.treeGui.chapterHoverPanel.chapter == this) {
            return;
        }
        final int is = (this.width < 18) ? 8 : 16;
        this.icon.draw(x + (w - is) / 2, y + (h - is) / 2, is, is);
        if (this.chapter.quests.isEmpty() && !this.chapter.hasChildren()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, 0.0f, 450.0f);
            ThemeProperties.CLOSE_ICON.get().draw(x + w - 10, y + 2, 8, 8);
            GlStateManager.func_179121_F();
            return;
        }
        if (this.chapter.hasUnclaimedRewards(Minecraft.func_71410_x().field_71439_g.func_110124_au(), this.treeGui.file.self, true)) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, 0.0f, 450.0f);
            ThemeProperties.ALERT_ICON.get().draw(x + w - 7, y + 2, 6, 6);
            GlStateManager.func_179121_F();
        }
        else if (this.chapter.isComplete(this.treeGui.file.self)) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, 0.0f, 450.0f);
            ThemeProperties.CHECK_ICON.get().draw(x + w - 8, y + 1, 8, 8);
            GlStateManager.func_179121_F();
        }
    }
    
    @Nullable
    public Object getIngredientUnderMouse() {
        return this.icon.getIngredient();
    }
}

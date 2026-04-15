// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.feed_the_beast.ftblib.lib.gui.Theme;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;

public class ButtonCloseViewQuest extends SimpleTextButton
{
    public ButtonCloseViewQuest(final PanelViewQuest parent) {
        super((Panel)parent, I18n.func_135052_a("gui.close", new Object[0]), (Icon)ThemeProperties.CLOSE_ICON.get(parent.quest));
    }
    
    public void onClicked(final MouseButton button) {
        GuiHelper.playClickSound();
        ((GuiQuestTree)this.getGui()).closeQuest();
    }
    
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
    }
}
